package ru.netology

val likes = 2.toString()
val lastnumber : Char = likes.last()

fun main() {
    if (lastnumber != '1' || likes == "11") {
        println("Понравилось $likes людям")
    } else {
        println("Понравилось $likes человеку")
    }
}