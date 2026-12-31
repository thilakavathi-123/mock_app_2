package com.discard.app.data

import com.discard.app.model.EmergencyContact

/**
 * Standard public emergency helpline numbers (India).
 * Users should always verify local numbers for their region.
 */
object EmergencyContactsData {
    val all: List<EmergencyContact> = listOf(
        EmergencyContact(
            id = "national_112",
            name = "National Emergency Number",
            number = "112",
            description = "Unified emergency response for police, fire, and ambulance.",
            category = "General"
        ),
        EmergencyContact(
            id = "ndma_ndrf",
            name = "NDMA Disaster Helpline",
            number = "1078",
            description = "National Disaster Management Authority helpline.",
            category = "Disaster"
        ),
        EmergencyContact(
            id = "ambulance_108",
            name = "Ambulance / Medical Emergency",
            number = "108",
            description = "Emergency medical transport and ambulance services.",
            category = "Medical"
        ),
        EmergencyContact(
            id = "fire_101",
            name = "Fire & Rescue",
            number = "101",
            description = "Fire emergencies and rescue assistance.",
            category = "Fire"
        ),
        EmergencyContact(
            id = "police_100",
            name = "Police",
            number = "100",
            description = "Law enforcement and immediate safety threats.",
            category = "Safety"
        )
    )
}
