package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton

class ProfilKAPSpeksiActivity : AppCompatActivity() {

    private lateinit var tvNik: TextView
    private lateinit var tvNama: TextView
    private lateinit var tvRegional: TextView
    private lateinit var tvKebun: TextView
    private lateinit var tvAfdeling: TextView
    private lateinit var tvBlok: TextView
    private lateinit var btnGantiMenu: MaterialButton
    private lateinit var btnEditProfil: MaterialButton
    private lateinit var topAppBar: MaterialToolbar
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil_kapspeksi)

        tvNik = findViewById(R.id.tvNik)
        tvNama = findViewById(R.id.tvNama)
        tvRegional = findViewById(R.id.tvRegional)
        tvKebun = findViewById(R.id.tvKebun)
        tvAfdeling = findViewById(R.id.tvAfdeling)
        tvBlok = findViewById(R.id.tvBlok)
        btnGantiMenu = findViewById(R.id.btnGantiMenu)
        btnEditProfil = findViewById(R.id.btnEditProfil)
        topAppBar = findViewById(R.id.topAppBar)
        bottomNav = findViewById(R.id.bottomNav)

        setSupportActionBar(topAppBar)

        // tombol ganti menu
        btnGantiMenu.setOnClickListener {
            gantiMenu()
        }

        // tombol edit → buka edit profile
        btnEditProfil.setOnClickListener {
            val intent = Intent(this, EditProfilKAPSpeksiActivity::class.java)
            startActivity(intent)
        }

        // tombol back
        topAppBar.setNavigationOnClickListener {
            val intent = Intent(this, MenuKAPSpeksiActivity::class.java)
            startActivity(intent)
            finish()
        }

        // tandai tab Profile sebagai aktif
        bottomNav.selectedItemId = R.id.nav_profile

        // bottom navigation
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    val intent = Intent(this, MenuKAPSpeksiActivity::class.java)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_profile -> true
                else -> false
            }
        }

        // load data profil
        loadDataKAP()
    }

    override fun onResume() {
        super.onResume()
        // refresh data setelah balik dari edit
        loadDataKAP()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_profil, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_setting -> {
                val intent = Intent(this, PengaturanKAPSpeksiActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun loadDataKAP() {
        val sharedPref = getSharedPreferences("KAP_PREF", MODE_PRIVATE)

        tvNik.text = sharedPref.getString("NIK", "-")
        tvNama.text = sharedPref.getString("NAMA", "-")
        tvRegional.text = sharedPref.getString("REGIONAL", "-")
        tvKebun.text = sharedPref.getString("KEBUN", "-")
        tvAfdeling.text = sharedPref.getString("AFDELING", "-")
        tvBlok.text = sharedPref.getString("BLOK", "-")
    }

    private fun gantiMenu() {
        val sharedPref = getSharedPreferences("KAP_PREF", MODE_PRIVATE)
        sharedPref.edit().clear().apply()

        val intent = Intent(this, RegisterActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}
