package db

import java.sql.Connection
import java.sql.DriverManager

object Database {
    private const val URL = "jdbc:sqlite:absensi.db"

    fun getConnection(): Connection {
        return DriverManager.getConnection(URL)
    }
}

