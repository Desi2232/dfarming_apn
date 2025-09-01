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

class KCSActivity : AppCompatActivity() {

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
        setContentView(R.layout.activity_kcsactivity)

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
            startActivity(Intent(this, RegisterActivity::class.java))
            finish()
        }

        // Data dummy untuk bottom sheet
        val regionalList = listOf("Regional I", "Regional II", "Regional III")
        val kebunList = listOf("Kebun A", "Kebun B", "Kebun C")
        val afdelingList = listOf("Afdeling 1", "Afdeling 2", "Afdeling 3")
        val blokList = listOf("Blok 101", "Blok 102", "Blok 103")

        // Bottom sheet klik
        tvRegional.setOnClickListener { showBottomSheet("Pilih Regional", regionalList) { tvRegional.setText(it); validateForm() } }
        tvKebun.setOnClickListener { showBottomSheet("Pilih Kebun/Unit", kebunList) { tvKebun.setText(it); validateForm() } }
        tvAfdeling.setOnClickListener { showBottomSheet("Pilih Afdeling", afdelingList) { tvAfdeling.setText(it); validateForm() } }
        tvBlok.setOnClickListener { showBottomSheet("Pilih Blok", blokList) { tvBlok.setText(it); validateForm() } }

        // Tombol simpan
        btnSimpan.setOnClickListener {
            if (validateForm()) {
                simpanDataKCS()
                startActivity(Intent(this, MenuKCSActivity::class.java))
                finish()
            }
        }

        // TextWatcher untuk NIK & Nama
        etNik.addTextChangedListener(textWatcher)
        etNama.addTextChangedListener(textWatcher)

        // Load data KCS jika sudah tersimpan
        loadDataKCS()
    }

    private val textWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) { validateForm() }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    }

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

    private fun simpanDataKCS() {
        val sharedPref = getSharedPreferences("KCS_PREF", MODE_PRIVATE)
        sharedPref.edit().apply {
            putString("NIK", etNik.text.toString())
            putString("NAMA", etNama.text.toString())
            putString("REGIONAL", tvRegional.text.toString())
            putString("KEBUN", tvKebun.text.toString())
            putString("AFDELING", tvAfdeling.text.toString())
            putString("BLOK", tvBlok.text.toString())
            apply()
        }
    }

    private fun loadDataKCS() {
        val sharedPref = getSharedPreferences("KCS_PREF", MODE_PRIVATE)
        etNik.setText(sharedPref.getString("NIK", ""))
        etNama.setText(sharedPref.getString("NAMA", ""))
        tvRegional.setText(sharedPref.getString("REGIONAL", ""))
        tvKebun.setText(sharedPref.getString("KEBUN", ""))
        tvAfdeling.setText(sharedPref.getString("AFDELING", ""))
        tvBlok.setText(sharedPref.getString("BLOK", ""))
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_profil, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_setting -> {
                startActivity(Intent(this, PengaturanKCSActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
