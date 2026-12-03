package com.example.drivematch.model

data class User(
    /**
     * Идентификатор пользователя
     */
    val id: Int,

    /**
     * Полное имя пользователя
     */
    val fullName: String,

    /**
     * Дата рождения пользователя
     */
    val birthDate: String,

    /**
     * Город проживания пользователя
     */
    val city: String,

    /**
     * Категории прав
     */
    val licenseCategories: List<String>,

    /**
     * Номер ВУ
     */
    val licenseNumber: String,

    /**
     * Срок действия ВУ
     */
    val licenseValidUntil: String,

    /**
     * Баланс пользователя
     */
    val balance: Int
)

fun User.hasBlankFields(): Boolean {
    val hasBlankStrings = listOf(
        fullName, birthDate, city, licenseNumber, licenseValidUntil
    ).any { it.isBlank() }

    return hasBlankStrings || licenseCategories.isEmpty()
}
