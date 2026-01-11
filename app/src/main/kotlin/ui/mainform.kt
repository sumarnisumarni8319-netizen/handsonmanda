package ui

import dao.AbsensiDao
import model.Absensi
import javax.swing.*
import javax.swing.table.DefaultTableModel
import java.awt.*

class MainForm : JFrame() {

    private val txtNama = JTextField(15)
    private val txtKelas = JTextField(15)
    private val txtTanggal = JTextField("2026-01-08", 15)
    private val cmbStatus = JComboBox(arrayOf("Hadir", "Izin", "Sakit", "Alpa"))

    private val txtFilterKelas = JTextField(10)
    private val txtFilterTanggal = JTextField(10)

    private val tableModel = DefaultTableModel(
        arrayOf("ID", "Nama", "Kelas", "Tanggal", "Status"), 0
    )
    private val table = JTable(tableModel)

    private val dao = AbsensiDao()
    private var selectedId = 0

    init {
        title = "Sistem Absensi Siswa"
        setSize(900, 650)
        setLocationRelativeTo(null)
        defaultCloseOperation = EXIT_ON_CLOSE
        layout = BorderLayout(10, 10)

        // ===== FORM =====
        val form = JPanel(GridBagLayout())
        val gbc = GridBagConstraints()
        gbc.insets = Insets(5,5,5,5)
        gbc.anchor = GridBagConstraints.WEST

        fun row(label: String, field: JComponent, y: Int) {
            gbc.gridx = 0; gbc.gridy = y
            form.add(JLabel(label), gbc)
            gbc.gridx = 1
            form.add(field, gbc)
        }

        row("Nama", txtNama, 0)
        row("Kelas", txtKelas, 1)
        row("Tanggal", txtTanggal, 2)
        row("Status", cmbStatus, 3)

        val btnTambah = JButton("Tambah")
        val btnUbah = JButton("Ubah")
        val btnHapus = JButton("Hapus")

        btnTambah.addActionListener {
            dao.insert(
                Absensi(
                    nama = txtNama.text,
                    kelas = txtKelas.text,
                    tanggal = txtTanggal.text,
                    status = cmbStatus.selectedItem.toString()
                )
            )
            loadTable()
        }

        btnUbah.addActionListener {
            if (selectedId != 0) {
                dao.update(
                    Absensi(
                        id = selectedId,
                        nama = txtNama.text,
                        kelas = txtKelas.text,
                        tanggal = txtTanggal.text,
                        status = cmbStatus.selectedItem.toString()
                    )
                )
                loadTable()
            }
        }

        btnHapus.addActionListener {
            if (selectedId != 0) {
                dao.delete(selectedId)
                loadTable()
            }
        }

        val btnPanel = JPanel()
        btnPanel.add(btnTambah)
        btnPanel.add(btnUbah)
        btnPanel.add(btnHapus)

        val top = JPanel(BorderLayout())
        top.add(form, BorderLayout.CENTER)
        top.add(btnPanel, BorderLayout.SOUTH)
        add(top, BorderLayout.NORTH)

        // ===== FILTER =====
        val filterPanel = JPanel()
        filterPanel.add(JLabel("Filter Kelas"))
        filterPanel.add(txtFilterKelas)
        filterPanel.add(JLabel("Filter Tanggal"))
        filterPanel.add(txtFilterTanggal)

        val btnFilter = JButton("Terapkan Filter")
        btnFilter.addActionListener { loadTable() }
        filterPanel.add(btnFilter)

        add(filterPanel, BorderLayout.CENTER)

        // ===== TABEL =====
        table.selectionModel.addListSelectionListener {
            val row = table.selectedRow
            if (row >= 0) {
                selectedId = tableModel.getValueAt(row, 0) as Int
                txtNama.text = tableModel.getValueAt(row, 1).toString()
                txtKelas.text = tableModel.getValueAt(row, 2).toString()
                txtTanggal.text = tableModel.getValueAt(row, 3).toString()
                cmbStatus.selectedItem = tableModel.getValueAt(row, 4)
            }
        }

        add(JScrollPane(table), BorderLayout.SOUTH)
        loadTable()
    }

    private fun loadTable() {
        tableModel.rowCount = 0
        dao.getFiltered(
            txtFilterKelas.text,
            txtFilterTanggal.text
        ).forEach {
            tableModel.addRow(arrayOf(it.id, it.nama, it.kelas, it.tanggal, it.status))
        }
    }
}

