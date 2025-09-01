package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.textfield.TextInputEditText

class KAPSpeksiActivity : AppCompatActivity() {

    private lateinit var tvRegional: TextInputEditText
    private lateinit var tvKebun: TextInputEditText
    private lateinit var tvAfdeling: TextInputEditText
    private lateinit var tvBlok: TextInputEditText
    private lateinit var btnSimpan: Button
    private lateinit var etNik: TextInputEditText
    private lateinit var etNama: TextInputEditText
    private lateinit var topAppBar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kapspeksi)

        tvRegional = findViewById(R.id.tvRegional)
        tvKebun = findViewById(R.id.tvKebun)
        tvAfdeling = findViewById(R.id.tvAfdeling)
        tvBlok = findViewById(R.id.tvBlok)
        btnSimpan = findViewById(R.id.btnSimpan)
        etNik = findViewById(R.id.etNik)
        etNama = findViewById(R.id.etNama)
        topAppBar = findViewById(R.id.topAppBar)

        // Set toolbar sebagai ActionBar
        setSupportActionBar(topAppBar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Tombol back → kembali ke RegisterActivity
        topAppBar.setNavigationOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Data dummy untuk bottom sheet
        val regionalList = listOf("Regional I", "Regional II", "Regional III")
        val kebunList = listOf("Kebun A", "Kebun B", "Kebun C")
        val afdelingList = listOf("Afdeling 1", "Afdeling 2", "Afdeling 3")
        val blokList = listOf("Blok 101", "Blok 102", "Blok 103")

        // Bottom sheet klik
        tvRegional.setOnClickListener {
            showBottomSheet("Pilih Regional", regionalList) { selected ->
                tvRegional.setText(selected)
                validateForm()
            }
        }
        tvKebun.setOnClickListener {
            showBottomSheet("Pilih Kebun/Unit", kebunList) { selected ->
                tvKebun.setText(selected)
                validateForm()
            }
        }
        tvAfdeling.setOnClickListener {
            showBottomSheet("Pilih Afdeling", afdelingList) { selected ->
                tvAfdeling.setText(selected)
                validateForm()
            }
        }
        tvBlok.setOnClickListener {
            showBottomSheet("Pilih Blok", blokList) { selected ->
                tvBlok.setText(selected)
                validateForm()
            }
        }

        // Tombol simpan
        btnSimpan.setOnClickListener {
            if (validateForm()) {
                simpanDataKAP()
                startActivity(Intent(this, MenuKAPSpeksiActivity::class.java))
                finish()
            }
        }

        // TextWatcher untuk NIK & Nama
        etNik.addTextChangedListener(textWatcher)
        etNama.addTextChangedListener(textWatcher)
    }

    // Validasi form → tombol simpan aktif kalau lengkap
    private fun validateForm(): Boolean {
        val isValid = etNik.text?.isNotEmpty() == true &&
                etNama.text?.isNotEmpty() == true &&
                tvRegional.text?.isNotEmpty() == true &&
                tvKebun.text?.isNotEmpty() == true &&
                tvAfdeling.text?.isNotEmpty() == true &&
                tvBlok.text?.isNotEmpty() == true

        btnSimpan.isEnabled = isValid
        return isValid
    }

    private val textWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) { validateForm() }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    }

    // Bottom sheet function
    private fun showBottomSheet(title: String, items: List<String>, onItemSelected: (String) -> Unit) {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_list, null)
        dialog.setContentView(view)

        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val etCari = view.findViewById<TextInputEditText>(R.id.etCari)
        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvList)
        val btnClose = view.findViewById<android.widget.ImageButton>(R.id.btnClose)

        tvTitle.text = title
        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = SimpleAdapter(items) { selected ->
            onItemSelected(selected)
            dialog.dismiss()
        }
        recyclerView.adapter = adapter

        btnClose.setOnClickListener { dialog.dismiss() }

        etCari.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = if (s.isNullOrEmpty()) items else items.filter { it.contains(s, ignoreCase = true) }
                adapter.updateList(filtered)
            }
        })

        dialog.show()
    }

    // Simpan data ke SharedPreferences
    private fun simpanDataKAP() {
        val sharedPref = getSharedPreferences("KAP_PREF", MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putString("NIK", etNik.text.toString())
        editor.putString("NAMA", etNama.text.toString())
        editor.putString("REGIONAL", tvRegional.text.toString())
        editor.putString("KEBUN", tvKebun.text.toString())
        editor.putString("AFDELING", tvAfdeling.text.toString())
        editor.putString("BLOK", tvBlok.text.toString())
        editor.apply()
    }

    // Inflate menu → tombol setting muncul
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_profil, menu)
        return true
    }

    // Handle menu item click → setting
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_setting -> {
                startActivity(Intent(this, PengaturanKAPSpeksiActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
