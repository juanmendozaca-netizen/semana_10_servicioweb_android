//User


package com.mendoza.semana10.data.model

data class User(
    val id: Int,
    val name: String,
    val username: String,  // ✅ NUEVO: Nombre de usuario
    val email: String,
    val phone: String,
    val address: Address    // ✅ NUEVO: Objeto anidado para dirección
)

// ✅ NUEVA data class para manejar la dirección anidada
data class Address(
    val street: String,     // Calle
    val city: String        // Ciudad
)