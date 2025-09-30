package paba.meet2.latihanfragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class fragmentKaliBagi : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_kali_bagi, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnKali = view.findViewById<Button>(R.id.kali)
        val btnBagi = view.findViewById<Button>(R.id.bagi)

        btnKali.setOnClickListener {
            val angkaPertama = requireActivity().findViewById<EditText>(R.id.angkaPertama)
            val angkaKedua = requireActivity().findViewById<EditText>(R.id.angkaKedua)
            val operasi = angkaPertama.text.toString() + btnKali.text.toString() + angkaKedua.text.toString()
            val fragmentManager = parentFragmentManager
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

        btnBagi.setOnClickListener {
            val angkaPertama = requireActivity().findViewById<EditText>(R.id.angkaPertama)
            val angkaKedua = requireActivity().findViewById<EditText>(R.id.angkaKedua)
            val operasi = angkaPertama.text.toString() + btnBagi.text.toString() + angkaKedua.text.toString()
            val fragmentManager = parentFragmentManager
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

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            fragmentKaliBagi().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}