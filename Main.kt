import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {

    val viewModel = MainViewModel()

    Window(onCloseRequest = ::exitApplication) {
        MainScreen(viewModel)
    }
}