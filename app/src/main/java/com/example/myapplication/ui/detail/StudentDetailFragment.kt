package com.example.myapplication.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.data.StudentRepository

class StudentDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_student_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val studentId = arguments?.getInt("studentId") ?: return
        val student = StudentRepository.getById(studentId) ?: return

        view.findViewById<TextView>(R.id.tvDetailName).text = student.fullName
        view.findViewById<TextView>(R.id.tvInstitute).text = student.institute
        view.findViewById<TextView>(R.id.tvAge).text = "${student.age} лет"
        view.findViewById<TextView>(R.id.tvMilitary).text =
            if (student.isMilitary) "Да" else "Нет"
        view.findViewById<TextView>(R.id.tvDebtsCount).text = "${student.debtsCount} шт."

        Glide.with(requireContext())
            .load(student.photoUrl)
            .into(view.findViewById(R.id.ivDetailPhoto))
    }
}