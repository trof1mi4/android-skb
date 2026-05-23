package com.example.myapplication.ui.filter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FilterFragment : Fragment() {

    private val viewModel: FilterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_filter, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cbOnline        = view.findViewById<CheckBox>(R.id.cbOnline)
        val rgExpiry        = view.findViewById<RadioGroup>(R.id.rgExpiry)
        val rbAny           = view.findViewById<RadioButton>(R.id.rbAny)
        val rbDays          = view.findViewById<RadioButton>(R.id.rbDays)
        val rbNoExpiry      = view.findViewById<RadioButton>(R.id.rbNoExpiry)
        val etDays          = view.findViewById<EditText>(R.id.etDays)
        val btnApply        = view.findViewById<Button>(R.id.btnApply)
        val btnReset        = view.findViewById<Button>(R.id.btnReset)

        rgExpiry.setOnCheckedChangeListener { _, checkedId ->
            etDays.visibility = if (checkedId == R.id.rbDays) View.VISIBLE else View.GONE
        }

        viewModel.settings.observe(viewLifecycleOwner) { s ->
            cbOnline.isChecked = s.onlineOnly
            when {
                s.noExpiry              -> rbNoExpiry.isChecked = true
                s.expiresInDays != null -> {
                    rbDays.isChecked = true
                    etDays.setText(s.expiresInDays.toString())
                }
                else -> rbAny.isChecked = true
            }
            etDays.visibility = if (s.expiresInDays != null) View.VISIBLE else View.GONE
        }

        btnApply.setOnClickListener {
            val days = if (rbDays.isChecked) etDays.text.toString().toIntOrNull() else null
            viewModel.save(
                onlineOnly    = cbOnline.isChecked,
                expiresInDays = days,
                noExpiry      = rbNoExpiry.isChecked
            )
            findNavController().popBackStack()
        }

        btnReset.setOnClickListener {
            viewModel.reset()
            findNavController().popBackStack()
        }
    }
}