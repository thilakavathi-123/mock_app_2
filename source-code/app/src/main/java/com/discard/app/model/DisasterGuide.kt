package com.discard.app.model

data class DisasterGuide(
    val id: String,
    val name: String,
    val definition: String,
    val causes: List<String>,
    val warningSigns: List<String>,
    val possibleImpacts: List<String>,
    val preventionMethods: List<String>,
    val beforeInstructions: List<String>,
    val duringInstructions: List<String>,
    val afterInstructions: List<String>,
    val source: String
)
