package dao

import db.Database
import model.Absensi

class AbsensiDao {

    init {
        Database.getConnection().createStatement().execute("""
            CREATE TABLE IF NOT EXISTS absensi (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                kelas TEXT,
                tanggal TEXT,
                status TEXT
            )
        """)
    }

    fun insert(a: Absensi) {
        val sql = "INSERT INTO absensi (nama, kelas, tanggal, status) VALUES (?, ?, ?, ?)"
        Database.getConnection().prepareStatement(sql).use {
            it.setString(1, a.nama)
            it.setString(2, a.kelas)
            it.setString(3, a.tanggal)
            it.setString(4, a.status)
            it.executeUpdate()
        }
    }

    fun update(a: Absensi) {
        val sql = "UPDATE absensi SET nama=?, kelas=?, tanggal=?, status=? WHERE id=?"
        Database.getConnection().prepareStatement(sql).use {
            it.setString(1, a.nama)
            it.setString(2, a.kelas)
            it.setString(3, a.tanggal)
            it.setString(4, a.status)
            it.setInt(5, a.id)
            it.executeUpdate()
        }
    }

    fun delete(id: Int) {
        Database.getConnection()
            .prepareStatement("DELETE FROM absensi WHERE id=?").use {
                it.setInt(1, id)
                it.executeUpdate()
            }
    }

    fun getFiltered(kelas: String, tanggal: String): List<Absensi> {
        val list = mutableListOf<Absensi>()
        val sql = """
            SELECT * FROM absensi
            WHERE (?='' OR kelas=?)
            AND (?='' OR tanggal=?)
        """
        val ps = Database.getConnection().prepareStatement(sql)
        ps.setString(1, kelas)
        ps.setString(2, kelas)
        ps.setString(3, tanggal)
        ps.setString(4, tanggal)

        val rs = ps.executeQuery()
        while (rs.next()) {
            list.add(
                Absensi(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("kelas"),
                    rs.getString("tanggal"),
                    rs.getString("status")
                )
            )
        }
        return list
    }
}



