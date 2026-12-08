import UIKit
import TeddReaderApp

/// 컨테이너를 덮는 투명 프로브 뷰. 지오메트리가 바뀔 때마다 [onLayout] 로 알린다.
private final class FoldProbeView: UIView {
    var onLayout: (() -> Void)?

    override func layoutSubviews() {
        super.layoutSubviews()
        onLayout?()
    }

    override func didMoveToWindow() {
        super.didMoveToWindow()
        onLayout?()
    }

    override func safeAreaInsetsDidChange() {
        super.safeAreaInsetsDidChange()
        onLayout?()
    }
}

/// Kotlin/Native 플랫폼 klib 에 UIHinge·reservedRegions 가 없어 Swift 에서 구현하는 라이브러리 `HigFoldBridge`.
/// iOS 27.1 미만이거나 힌지 없는 기기는 Unknown + 빈 영역을 보낸다. 좌표는 Compose 루트 뷰 기준 포인트.
final class FoldBridge: NSObject, HigFoldBridge {
    private weak var host: UIView?
    private var probe: FoldProbeView?
    private var sink: HigFoldSink?
    private var interaction: AnyObject?
    private var status = 0
    private var angle = Double.nan

    init(host: UIView) {
        self.host = host
    }

    func attach(sink: HigFoldSink) {
        detach()
        self.sink = sink
        guard let host else { return }
        let probe = FoldProbeView(frame: host.bounds)
        probe.autoresizingMask = [.flexibleWidth, .flexibleHeight]
        probe.isUserInteractionEnabled = false
        probe.onLayout = { [weak self] in self?.publish() }
        host.addSubview(probe)
        self.probe = probe
        if #available(iOS 27.1, *) {
            let hinge = UIHingeInteraction { [weak self] _, update in
                if let h = update.hinge {
                    self?.status = h.status.rawValue
                    self?.angle = Double(h.angle)
                } else {
                    self?.status = 0
                    self?.angle = Double.nan
                }
                self?.publish()
            }
            probe.addInteraction(hinge)
            interaction = hinge
        }
        publish()
    }

    func detach() {
        sink = nil
        probe?.onLayout = nil
        probe?.removeFromSuperview()
        probe = nil
        interaction = nil
    }

    private func flat(_ rects: [CGRect]) -> [KotlinDouble] {
        rects.flatMap { [$0.minX, $0.minY, $0.maxX, $0.maxY] }.map { KotlinDouble(double: Double($0)) }
    }

    private func publish() {
        guard let sink, let probe else { return }
        var occlusions: [CGRect] = []
        var divisions: [CGRect] = []
        if #available(iOS 27.1, *) {
            occlusions = probe.reservedRegions(kind: .occlusion).map { $0.frame }
            divisions = probe.reservedRegions(kind: .division).map { $0.frame }
        }
        sink.update(posture: Int32(status), angle: angle, occlusions: flat(occlusions), divisions: flat(divisions))
    }
}
