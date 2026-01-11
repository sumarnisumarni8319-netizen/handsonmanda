import ui.MainForm
import javax.swing.SwingUtilities

fun main() {
    SwingUtilities.invokeLater {
        MainForm().isVisible = true
    }
}
