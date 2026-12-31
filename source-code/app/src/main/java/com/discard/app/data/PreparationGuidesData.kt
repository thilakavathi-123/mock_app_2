package com.discard.app.data

import com.discard.app.model.PreparationGuide

object PreparationGuidesData {

    val all: List<PreparationGuide> = listOf(
        PreparationGuide(
            id = "family_plan",
            title = "Family Emergency Planning",
            explanation = "A simple plan helps every household member know where to go and how to reconnect during an emergency.",
            requiredMaterials = listOf("Notebook or printed sheet", "Pen", "Local area map"),
            steps = listOf(
                "Choose two meeting spots: one near home and one outside your neighborhood.",
                "Pick an out-of-area relative or friend as a shared check-in contact.",
                "Practice your plan twice a year with everyone in the household."
            ),
            warnings = listOf("Do not rely only on mobile networks; agree on backup meeting points."),
            relevantDisasters = listOf("Earthquake", "Flood", "Cyclone", "Wildfire")
        ),
        PreparationGuide(
            id = "emergency_contacts",
            title = "Emergency Contact Preparation",
            explanation = "Keeping verified emergency numbers written down ensures help is reachable even if phone batteries die.",
            requiredMaterials = listOf("Printed contact card", "Waterproof pouch"),
            steps = listOf(
                "List local emergency services (police, fire, ambulance).",
                "Add family contacts, nearby relatives, and workplace/school numbers.",
                "Keep a copy in your wallet, emergency bag, and near the home entrance."
            ),
            warnings = listOf("Update phone numbers whenever someone changes carriers or addresses."),
            relevantDisasters = listOf("All Disasters")
        ),
        PreparationGuide(
            id = "first_aid_kit",
            title = "First-Aid Kit Preparation",
            explanation = "A basic first-aid kit lets you treat minor cuts, burns, and injuries while waiting for professional care.",
            requiredMaterials = listOf("Bandages and sterile gauze", "Antiseptic wipes", "Medical tape and scissors", "Disposable gloves", "Personal prescriptions"),
            steps = listOf(
                "Pack all items inside a clean, waterproof, clearly labeled box.",
                "Include a list of allergies and essential medications for each family member.",
                "Check expiration dates every six months and replace used items."
            ),
            warnings = listOf("Seek professional medical help for severe bleeding, burns, or head injuries."),
            relevantDisasters = listOf("Earthquake", "Flood", "Cyclone", "Wildfire")
        ),
        PreparationGuide(
            id = "food_water",
            title = "Emergency Food & Water Storage",
            explanation = "Storing safe drinking water and non-perishable food supports your household for at least 72 hours.",
            requiredMaterials = listOf("Clean sealed water containers", "Canned or dry food", "Manual can opener"),
            steps = listOf(
                "Store clean drinking water in a cool, dark place.",
                "Choose ready-to-eat foods that do not need refrigeration.",
                "Rotate stored food and water every 6–12 months."
            ),
            warnings = listOf("Never drink floodwater or water with an unusual odor or color."),
            relevantDisasters = listOf("Flood", "Cyclone", "Drought", "Earthquake")
        ),
        PreparationGuide(
            id = "documents",
            title = "Important Document Protection",
            explanation = "Protecting key records speeds up medical care, insurance claims, and recovery after a disaster.",
            requiredMaterials = listOf("Waterproof zip folder", "USB drive or secure cloud backup"),
            steps = listOf(
                "Collect copies of IDs, medical records, insurance policies, and property papers.",
                "Store physical copies in a sealed waterproof bag inside your emergency bag.",
                "Keep encrypted digital copies in a secure backup location."
            ),
            warnings = listOf("Avoid sharing sensitive personal document copies over unverified channels."),
            relevantDisasters = listOf("Flood", "Wildfire", "Cyclone", "Earthquake")
        ),
        PreparationGuide(
            id = "evacuation_plan",
            title = "Safe Evacuation Planning",
            explanation = "Knowing your exit routes in advance saves critical time when authorities order an evacuation.",
            requiredMaterials = listOf("Neighborhood map", "Flashlight", "Sturdy shoes"),
            steps = listOf(
                "Identify at least two exit routes from your home and neighborhood.",
                "Locate the nearest designated public shelter or high ground.",
                "Keep vehicle fuel topped up during severe weather seasons."
            ),
            warnings = listOf("Never ignore official evacuation orders or drive through barricaded roads."),
            relevantDisasters = listOf("Flood", "Tsunami", "Cyclone", "Wildfire", "Landslide")
        ),
        PreparationGuide(
            id = "emergency_bag",
            title = "Emergency Bag (Go-Bag) Preparation",
            explanation = "A pre-packed go-bag lets you leave quickly with essentials for 24–72 hours.",
            requiredMaterials = listOf("Sturdy backpack", "Water and snacks", "Flashlight and extra batteries", "First-aid kit", "Warm clothing and whistle", "Phone power bank"),
            steps = listOf(
                "Pack items in sealed plastic bags inside the backpack to keep them dry.",
                "Add special items for infants, elderly family members, or pets.",
                "Keep the bag near an exit where everyone knows where to find it."
            ),
            warnings = listOf("Keep the bag light enough to carry comfortably if roads are blocked."),
            relevantDisasters = listOf("All Disasters")
        ),
        PreparationGuide(
            id = "electrical_safety",
            title = "Electrical Safety",
            explanation = "Safe electrical habits prevent fires, shocks, and surges during storms and outages.",
            requiredMaterials = listOf("Flashlights", "Surge protectors", "Clear labels on breaker box"),
            steps = listOf(
                "Label main circuit breakers so anyone can turn off power quickly.",
                "Unplug sensitive electronics during severe lightning storms.",
                "Keep flashlights ready instead of relying on open flames."
            ),
            warnings = listOf("Never touch downed power lines or wet electrical switches."),
            relevantDisasters = listOf("Flood", "Cyclone", "Earthquake")
        ),
        PreparationGuide(
            id = "fire_safety",
            title = "Fire Safety",
            explanation = "Early detection and safe exit habits protect lives during home fires and smoke events.",
            requiredMaterials = listOf("Smoke alarms", "Fire extinguisher", "Escape plan"),
            steps = listOf(
                "Test smoke alarms monthly and replace batteries yearly.",
                "Keep exits and hallways completely clear of clutter.",
                "If smoke fills a room, stay low to the floor where air is cleaner."
            ),
            warnings = listOf("Never use water on grease or electrical fires."),
            relevantDisasters = listOf("Wildfire", "Earthquake", "Industrial & Chemical")
        ),
        PreparationGuide(
            id = "personal_safety",
            title = "Basic Personal Safety",
            explanation = "Simple everyday awareness helps you stay calm and respond safely in unexpected situations.",
            requiredMaterials = listOf("Whistle", "Comfortable closed-toe shoes", "Small pocket flashlight"),
            steps = listOf(
                "Pay attention to exits whenever you enter a new building or public venue.",
                "Stay informed through official local weather and emergency channels.",
                "Carry basic essentials when traveling in severe weather."
            ),
            warnings = listOf("Avoid spreading unverified rumors during emergencies."),
            relevantDisasters = listOf("All Disasters")
        )
    )
}
