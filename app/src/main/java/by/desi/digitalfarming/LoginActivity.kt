package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var edtNik: TextInputEditText
    private lateinit var edtPassword: TextInputEditText
    private lateinit var btnMasuk: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Hubungkan ke view
        edtNik = findViewById(R.id.edtNik)
        edtPassword = findViewById(R.id.edtPassword)
        btnMasuk = findViewById(R.id.btnMasuk)

        // Aksi tombol login
        btnMasuk.setOnClickListener {
            val nik = edtNik.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            if (nik.isEmpty()) {
                edtNik.error = "NIK SAP wajib diisi"
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                edtPassword.error = "Password wajib diisi"
                return@setOnClickListener
            }

            // Dummy login cek (sementara)
            if (nik == "12345" && password == "admin") {
                Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, RegisterActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "NIK atau Password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
