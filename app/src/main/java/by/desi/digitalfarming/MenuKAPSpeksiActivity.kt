package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MenuKAPSpeksiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_kapspeksi)

        // setup toolbar agar bisa handle menu
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // setup bottom navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // tetap di halaman ini
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfilKAPSpeksiActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    // inflate menu toolbar (sudah kamu set di XML toolbar pakai app:menu)
    override fun onCreateOptionsMenu(menu: android.view.Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_profil, menu)
        return true
    }

    // handle klik menu di toolbar
    override fun onOptionsItemSelected(item: android.view.MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_setting -> {
                startActivity(Intent(this, PengaturanKAPSpeksiActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
