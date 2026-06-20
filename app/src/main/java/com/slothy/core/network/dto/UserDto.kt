package com.slothy.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    @SerialName("address")
    val address: AddressDto? = null,
    val phone: String? = null,
    val website: String? = null
)

@Serializable
data class AddressDto(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: GeoDto? = null
)

@Serializable
data class GeoDto(
    val lat: String,
    val lng: String
)
