package by.desi.digitalfarming

import android.content.Context

class PrefManager(context: Context) {
    private val prefs = context.getSharedPreferences("user_pref", Context.MODE_PRIVATE)

    fun saveProfil(nik: String, nama: String, regional: String, kebun: String, afd: String, blok: String) {
        prefs.edit().apply {
            putString("nik", nik)
            putString("nama", nama)
            putString("regional", regional)
            putString("kebun", kebun)
            putString("afdeling", afd)
            putString("blok", blok)
            apply()
        }
    }

    fun getProfil(): Map<String, String?> {
        return mapOf(
            "nik" to prefs.getString("nik", ""),
            "nama" to prefs.getString("nama", ""),
            "regional" to prefs.getString("regional", ""),
            "kebun" to prefs.getString("kebun", ""),
            "afdeling" to prefs.getString("afdeling", ""),
            "blok" to prefs.getString("blok", "")
        )
    }
}
