package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnMandor = findViewById<Button>(R.id.btnMandor)
        val btnKapSpeksi = findViewById<Button>(R.id.btnKapSpeksi)
        val btnKcs = findViewById<Button>(R.id.btnKcs)
        val btnGantiAkun = findViewById<Button>(R.id.btnGantiAkun)

        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)

        // Mandor
        btnMandor.setOnClickListener {
            prefs.edit().putString("ROLE", "MANDOR").apply()
            startActivity(Intent(this, MandorActivity::class.java))
            finish()
        }

        // KAP
        btnKapSpeksi.setOnClickListener {
            prefs.edit().putString("ROLE", "KAP").apply()
            startActivity(Intent(this, KAPSpeksiActivity::class.java))
            finish()
        }

        // KCS
        btnKcs.setOnClickListener {
            prefs.edit().putString("ROLE", "KCS").apply()
            startActivity(Intent(this, KCSActivity::class.java))
            finish()
        }

        // Ganti Akun
        btnGantiAkun.setOnClickListener {
            prefs.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
