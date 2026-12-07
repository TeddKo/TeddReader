import UIKit
import SwiftUI
import TeddReaderApp

/// 상단 바 높이로 잡은, 가장자리 뒤로가기 인식기가 터치를 받지 않는 상단 띠.
private let backGestureTopExclusion: CGFloat = 60

/// Compose 뒤로가기 가장자리 인식기의 상단 바 탭 가로채기를 막는 컨테이너 뷰.
/// 인식기가 터치를 쥔 채 이동을 막으면 Compose 가 탭을 취소로 끝내 뒤로가기 버튼 왼쪽 절반이 눌리지 않는 문제의 우회.
/// 히트 테스트는 인식기 전달보다 먼저 일어나므로, 이때 창의 인식기에 위임자를 붙여 상단 띠에서 시작한 터치를 거절한다.
private final class EdgeTapGuardView: UIView, UIGestureRecognizerDelegate {
    private var lastEventTime: TimeInterval = -1

    override func hitTest(_ point: CGPoint, with event: UIEvent?) -> UIView? {
        let hit = super.hitTest(point, with: event)
        if let event, event.type == .touches, event.timestamp != lastEventTime {
            lastEventTime = event.timestamp
            claimBackRecognizers()
        }
        return hit
    }

    private func claimBackRecognizers() {
        guard let window else { return }
        var stack: [UIView] = [window]
        while let view = stack.popLast() {
            for recognizer in view.gestureRecognizers ?? [] where recognizer.delegate == nil && isBackRecognizer(recognizer) {
                recognizer.delegate = self
            }
            stack.append(contentsOf: view.subviews)
        }
    }

    private func isBackRecognizer(_ recognizer: UIGestureRecognizer) -> Bool {
        recognizer is UIScreenEdgePanGestureRecognizer || NSStringFromClass(type(of: recognizer)).contains("BackGesture")
    }

    func gestureRecognizer(_ gestureRecognizer: UIGestureRecognizer, shouldReceive touch: UITouch) -> Bool {
        guard let window else { return true }
        return touch.location(in: window).y >= window.safeAreaInsets.top + backGestureTopExclusion
    }
}

/// Compose 화면을 [EdgeTapGuardView] 안에 담고 상태 바·홈 인디케이터·시스템 제스처 선호를 그대로 넘기는 컨테이너 컨트롤러.
private final class EdgeTapGuardController: UIViewController {
    private let content: UIViewController

    init(content: UIViewController) {
        self.content = content
        super.init(nibName: nil, bundle: nil)
    }

    required init?(coder: NSCoder) { nil }

    override var childForStatusBarStyle: UIViewController? { content }
    override var childForStatusBarHidden: UIViewController? { content }
    override var childForHomeIndicatorAutoHidden: UIViewController? { content }
    override var childForScreenEdgesDeferringSystemGestures: UIViewController? { content }

    override func loadView() {
        view = EdgeTapGuardView()
    }

    override func viewDidLoad() {
        super.viewDidLoad()
        addChild(content)
        content.view.frame = view.bounds
        content.view.autoresizingMask = [.flexibleWidth, .flexibleHeight]
        view.addSubview(content.view)
        content.didMove(toParent: self)
    }
}

struct ComposeView: UIViewControllerRepresentable {
    final class Coordinator {
        var foldBridge: FoldBridge?
    }

    let googleDrivePickerBridge: GoogleDrivePickerBridge?

    func makeCoordinator() -> Coordinator { Coordinator() }

    func makeUIViewController(context: Self.Context) -> UIViewController {
        let controller = MainViewControllerKt.MainViewController(googleDrivePickerBridge: googleDrivePickerBridge)
        let foldBridge = FoldBridge(host: controller.view)
        context.coordinator.foldBridge = foldBridge
        FoldState_iosKt.setHigFoldBridge(bridge: foldBridge)
        return EdgeTapGuardController(content: controller)
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Self.Context) {}
}

struct ContentView: View {
    private let googleDrivePickerBridge = GoogleDrivePickerBridgeImpl.shared

    var body: some View {
        ComposeView(googleDrivePickerBridge: googleDrivePickerBridge)
            .ignoresSafeArea()
    }
}
