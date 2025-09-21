package com.myprojects.client_transactions.entities

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table
data class Costumer(
    @Id
    val id: UUID = UUID.randomUUID(),
    val name: String,
    val cpf: String
)