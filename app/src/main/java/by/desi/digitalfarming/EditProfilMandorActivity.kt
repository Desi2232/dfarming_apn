package by.desi.digitalfarming

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class EditProfilMandorActivity : AppCompatActivity() {

    private lateinit var etNik: TextInputEditText
    private lateinit var etNama: TextInputEditText
    private lateinit var etRegional: TextInputEditText
    private lateinit var etKebun: TextInputEditText
    private lateinit var etAfdeling: TextInputEditText
    private lateinit var etBlok: TextInputEditText
    private lateinit var btnSimpan: MaterialButton
    private lateinit var topAppBar: MaterialToolbar

    private val regionalList = listOf("Regional I", "Regional II", "Regional III")
    private val kebunList = listOf("Kebun A", "Kebun B", "Kebun C")
    private val afdelingList = listOf("Afdeling 1", "Afdeling 2", "Afdeling 3")
    private val blokList = listOf("Blok 101", "Blok 102", "Blok 103")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profil_mandor)

        etNik = findViewById(R.id.etNik)
        etNama = findViewById(R.id.etNama)
        etRegional = findViewById(R.id.etRegional)
        etKebun = findViewById(R.id.etKebun)
        etAfdeling = findViewById(R.id.etAfdeling)
        etBlok = findViewById(R.id.etBlok)
        btnSimpan = findViewById(R.id.btnSimpan)
        topAppBar = findViewById(R.id.topAppBar)

        setSupportActionBar(topAppBar)

        // tombol back
        topAppBar.setNavigationOnClickListener { finish() }

        // isi field dengan data lama
        loadData()

        // setup pilihan bottom sheet
        etRegional.setOnClickListener { showBottomSheet("Pilih Regional", regionalList, etRegional) }
        etKebun.setOnClickListener { showBottomSheet("Pilih Kebun", kebunList, etKebun) }
        etAfdeling.setOnClickListener { showBottomSheet("Pilih Afdeling", afdelingList, etAfdeling) }
        etBlok.setOnClickListener { showBottomSheet("Pilih Blok", blokList, etBlok) }

        // aktifkan tombol hanya kalau semua field terisi
        setupTextWatcher()

        // simpan data baru
        btnSimpan.setOnClickListener { simpanData() }
    }

    private fun setupTextWatcher() {
        val textWatcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val isFilled = etNik.text!!.isNotEmpty() &&
                        etNama.text!!.isNotEmpty() &&
                        etRegional.text!!.isNotEmpty() &&
                        etKebun.text!!.isNotEmpty() &&
                        etAfdeling.text!!.isNotEmpty() &&
                        etBlok.text!!.isNotEmpty()

                btnSimpan.isEnabled = isFilled
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        etNik.addTextChangedListener(textWatcher)
        etNama.addTextChangedListener(textWatcher)
        etRegional.addTextChangedListener(textWatcher)
        etKebun.addTextChangedListener(textWatcher)
        etAfdeling.addTextChangedListener(textWatcher)
        etBlok.addTextChangedListener(textWatcher)
    }

    private fun showBottomSheet(title: String, items: List<String>, target: TextInputEditText) {
        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_list, null)

        val rvList = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvList)
        val etCari = view.findViewById<TextInputEditText>(R.id.etCari)
        val tvTitle = view.findViewById<android.widget.TextView>(R.id.tvTitle)
        val btnClose = view.findViewById<ImageButton>(R.id.btnClose)

        tvTitle.text = title
        val adapter = SimpleAdapter(items) { selected ->
            target.setText(selected)
            dialog.dismiss()
        }

        rvList.layoutManager = LinearLayoutManager(this)
        rvList.adapter = adapter

        // search filter
        etCari.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val filtered = items.filter { it.contains(s.toString(), ignoreCase = true) }
                adapter.updateList(filtered)
            }
        })

        btnClose.setOnClickListener { dialog.dismiss() }

        dialog.setContentView(view)
        dialog.show()
    }

    private fun loadData() {
        val sharedPref = getSharedPreferences("MANDOR_PREF", MODE_PRIVATE)

        etNik.setText(sharedPref.getString("NIK", ""))
        etNama.setText(sharedPref.getString("NAMA", ""))
        etRegional.setText(sharedPref.getString("REGIONAL", ""))
        etKebun.setText(sharedPref.getString("KEBUN", ""))
        etAfdeling.setText(sharedPref.getString("AFDELING", ""))
        etBlok.setText(sharedPref.getString("BLOK", ""))
    }

    private fun simpanData() {
        val sharedPref = getSharedPreferences("MANDOR_PREF", MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("NIK", etNik.text.toString())
            putString("NAMA", etNama.text.toString())
            putString("REGIONAL", etRegional.text.toString())
            putString("KEBUN", etKebun.text.toString())
            putString("AFDELING", etAfdeling.text.toString())
            putString("BLOK", etBlok.text.toString())
            apply()
        }
        Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
        finish() // cukup balik ke ProfilMandorActivity, data langsung refresh di onResume()
    }
}
