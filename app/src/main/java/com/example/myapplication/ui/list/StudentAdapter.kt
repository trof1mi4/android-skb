package com.example.myapplication.ui.list

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.R
import com.example.myapplication.model.Student

class StudentAdapter(
    private val onStudentClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    private var students: List<Student> = emptyList()

    fun submitList(newList: List<Student>) {
        students = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        holder.bind(students[position])
    }

    override fun getItemCount(): Int = students.size

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivPhoto: ImageView = itemView.findViewById(R.id.ivPhoto)
        private val tvFullName: TextView = itemView.findViewById(R.id.tvFullName)
        private val tvDebts: TextView = itemView.findViewById(R.id.tvDebts)

        fun bind(student: Student) {
            tvFullName.text = student.fullName
            tvDebts.text = "Задолженностей: ${student.debtsCount}"

            Glide.with(itemView.context)
                .load(student.photoUrl)
                .circleCrop()
                .into(ivPhoto)

            itemView.setOnClickListener {
                onStudentClick(student)
            }
        }
    }
}