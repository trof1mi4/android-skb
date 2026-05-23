package com.example.myapplication.data

import com.example.myapplication.model.Student

object StudentRepository {

    val students = listOf(
        Student(1, "Иванов Иван Иванович", "https://img.freepik.com/free-photo/school-boy-with-book-park_23-2148199250.jpg?semt=ais_hybrid&w=740&q=80",
            "ИРИТ-РТФ", 19, true, 3),
        Student(2, "Петрова Мария Сергеевна", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTCxzMtIXvyRoGdlYdLAzc9EjCIPYe4iMuARw&s",
            "ИЕНиМ", 20, false, 5),
        Student(3, "Сидоров Алексей Петрович", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTF8UWwbsz8te_HVDkJ5eF_dSVCN33aw-FPMw&s",
            "УГИ", 21, true, 7),
        Student(4, "Козлова Анна Дмитриевна", "https://media.kpfu.ru/sites/default/files/2023-08/photo_5379615975156075614_y.jpg",
            "ХТИ", 22, false, 4),
        Student(5, "Новиков Дмитрий Андреевич", "https://media.istockphoto.com/id/1278973857/ru/%D1%84%D0%BE%D1%82%D0%BE/%D1%83%D0%BB%D1%8B%D0%B1%D0%B0%D1%8E%D1%89%D0%B8%D0%B9%D1%81%D1%8F-%D1%81%D1%82%D1%83%D0%B4%D0%B5%D0%BD%D1%82-%D0%BF%D0%B0%D1%80%D0%B5%D0%BD%D1%8C-%D0%B3%D0%BE%D1%82%D0%BE%D0%B2%D0%B8%D1%82%D1%81%D1%8F-%D0%BA-%D1%8D%D0%BA%D0%B7%D0%B0%D0%BC%D0%B5%D0%BD%D1%83-%D0%B2-%D1%88%D0%BA%D0%BE%D0%BB%D0%B5.jpg?s=612x612&w=0&k=20&c=F3kxmH8dhX6p1ir-oq3fp9Md5M-ipxIib3PEU85mWvE=",
            "ИСА", 20, true, 6),
        Student(6, "Морозова Елена Викторовна", "https://www.mgpu.ru/wp-content/uploads/2022/06/FTEg1dDz6EVilzoblqO1yrVFzN2Aoe-6KWpOuE4LWblEbM3qxQHuRPllL70XH9F4eDMva-hNONjY4vYo84E1_S3J_3-e1654281862282.jpg",
            "ИНМиТ", 19, false, 2)
    )

    fun getById(id: Int): Student? = students.find { it.id == id }
}