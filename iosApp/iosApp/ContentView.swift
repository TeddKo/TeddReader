import UIKit
import SwiftUI
import TeddReaderApp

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
        return controller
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
