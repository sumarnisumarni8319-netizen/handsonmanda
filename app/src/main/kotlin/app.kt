import ui.MainForm
import javax.swing.SwingUtilities

object App {
    @JvmStatic
    fun main(args: Array<String>) {
        SwingUtilities.invokeLater {
            val app = MainForm()
            app.isVisible = true
        }
    }
}
