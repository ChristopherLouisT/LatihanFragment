package paba.meet2.latihanfragment

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fragmentKaliBagi = fragmentKaliBagi()
        val fragmentHasil = fragmentHasil()

        if (savedInstanceState == null) {
            replaceFragment(fragmentKaliBagi, R.id.fragment_container_kalibagi)
            replaceFragment(fragmentHasil, R.id.fragment_container_hasil)
        }

        val _btnTambah = findViewById<Button>(R.id.tambah)

        _btnTambah.setOnClickListener {
            val _angkaPertama = findViewById<EditText>(R.id.angkaPertama).text.toString()
            val _angkaKedua = findViewById<EditText>(R.id.angkaKedua).text.toString()

            if (_angkaPertama != null && _angkaKedua != null) {
                val hasil = _angkaPertama.toInt() + _angkaKedua.toInt()
                fragmentHasil.updateHasil(hasil.toString())
            }

            val operasi = _angkaPertama + _btnTambah.text.toString() + _angkaKedua
            val fragmentManager = supportFragmentManager
            val fragmentTransaction = fragmentManager.beginTransaction()

            val fragmentOperasi = fragmentOperasi()
            val dataKirim = Bundle().apply {
                putString("operasiMatematika", operasi)
            }
            fragmentOperasi.arguments = dataKirim

            fragmentTransaction.replace(R.id.fragment_container_kalibagi, fragmentOperasi)
            fragmentTransaction.addToBackStack(null)
            fragmentTransaction.commit()
        }
    }

    private fun replaceFragment(fragment: Fragment, fragmentContainer: Int) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()

        fragmentTransaction.replace(fragmentContainer, fragment)
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()
    }
}