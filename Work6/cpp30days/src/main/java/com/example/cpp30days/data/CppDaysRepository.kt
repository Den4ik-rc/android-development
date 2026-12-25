package com.example.cpp30days.data

import com.example.cpp30days.R

object CppDaysRepository {
    // Уроки идут в порядке прохождения: с первого по тридцатый день.
    val days = listOf(
        CppDay(1, R.string.day_1_title, R.string.day_1_description, R.drawable.cpp_basics),
        CppDay(2, R.string.day_2_title, R.string.day_2_description, R.drawable.cpp_basics),
        CppDay(3, R.string.day_3_title, R.string.day_3_description, R.drawable.cpp_types),
        CppDay(4, R.string.day_4_title, R.string.day_4_description, R.drawable.cpp_types),
        CppDay(5, R.string.day_5_title, R.string.day_5_description, R.drawable.cpp_basics),
        CppDay(6, R.string.day_6_title, R.string.day_6_description, R.drawable.cpp_flow),
        CppDay(7, R.string.day_7_title, R.string.day_7_description, R.drawable.cpp_flow),
        CppDay(8, R.string.day_8_title, R.string.day_8_description, R.drawable.cpp_flow),
        CppDay(9, R.string.day_9_title, R.string.day_9_description, R.drawable.cpp_functions),
        CppDay(10, R.string.day_10_title, R.string.day_10_description, R.drawable.cpp_functions),
        CppDay(11, R.string.day_11_title, R.string.day_11_description, R.drawable.cpp_containers),
        CppDay(12, R.string.day_12_title, R.string.day_12_description, R.drawable.cpp_types),
        CppDay(13, R.string.day_13_title, R.string.day_13_description, R.drawable.cpp_memory),
        CppDay(14, R.string.day_14_title, R.string.day_14_description, R.drawable.cpp_memory),
        CppDay(15, R.string.day_15_title, R.string.day_15_description, R.drawable.cpp_memory),
        CppDay(16, R.string.day_16_title, R.string.day_16_description, R.drawable.cpp_oop),
        CppDay(17, R.string.day_17_title, R.string.day_17_description, R.drawable.cpp_oop),
        CppDay(18, R.string.day_18_title, R.string.day_18_description, R.drawable.cpp_oop),
        CppDay(19, R.string.day_19_title, R.string.day_19_description, R.drawable.cpp_oop),
        CppDay(20, R.string.day_20_title, R.string.day_20_description, R.drawable.cpp_oop),
        CppDay(21, R.string.day_21_title, R.string.day_21_description, R.drawable.cpp_templates),
        CppDay(22, R.string.day_22_title, R.string.day_22_description, R.drawable.cpp_containers),
        CppDay(23, R.string.day_23_title, R.string.day_23_description, R.drawable.cpp_containers),
        CppDay(24, R.string.day_24_title, R.string.day_24_description, R.drawable.cpp_templates),
        CppDay(25, R.string.day_25_title, R.string.day_25_description, R.drawable.cpp_memory),
        CppDay(26, R.string.day_26_title, R.string.day_26_description, R.drawable.cpp_functions),
        CppDay(27, R.string.day_27_title, R.string.day_27_description, R.drawable.cpp_flow),
        CppDay(28, R.string.day_28_title, R.string.day_28_description, R.drawable.cpp_files),
        CppDay(29, R.string.day_29_title, R.string.day_29_description, R.drawable.cpp_files),
        CppDay(30, R.string.day_30_title, R.string.day_30_description, R.drawable.cpp_basics)
    )
}
