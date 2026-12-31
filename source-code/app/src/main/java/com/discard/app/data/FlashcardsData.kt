package com.discard.app.data

import com.discard.app.model.FlashcardDifficulty
import com.discard.app.model.SafetyFlashcard

object FlashcardsData {

    val all: List<SafetyFlashcard> = listOf(
        // Floods
        SafetyFlashcard(
            id = "fc_flood_1",
            question = "Should you walk or drive through moving floodwater?",
            answer = "No. Even shallow moving water can knock you down or stall a vehicle.",
            safetyTip = "Move to higher ground and wait for official clearance.",
            category = "Flood",
            difficulty = FlashcardDifficulty.EASY
        ),
        SafetyFlashcard(
            id = "fc_flood_2",
            question = "What should you do if floodwater enters your home?",
            answer = "Turn off electricity and gas at the main switches if it is safe to reach them.",
            safetyTip = "Keep important documents in waterproof bags on high shelves.",
            category = "Flood",
            difficulty = FlashcardDifficulty.MEDIUM
        ),
        // Earthquakes
        SafetyFlashcard(
            id = "fc_eq_1",
            question = "What are the three actions to take during an earthquake indoors?",
            answer = "Drop, Cover, and Hold On under sturdy furniture until shaking stops.",
            safetyTip = "Stay away from windows, glass, and hanging objects.",
            category = "Earthquake",
            difficulty = FlashcardDifficulty.EASY
        ),
        SafetyFlashcard(
            id = "fc_eq_2",
            question = "Should you use an elevator right after an earthquake?",
            answer = "No. Power may fail and shafts may be damaged. Use stairs instead.",
            safetyTip = "Expect aftershocks and stay alert when exiting.",
            category = "Earthquake",
            difficulty = FlashcardDifficulty.EASY
        ),
        // Cyclones
        SafetyFlashcard(
            id = "fc_cyc_1",
            question = "Is it safe to go outside during the calm 'eye' of a cyclone?",
            answer = "No. Strong winds will resume suddenly from the opposite direction.",
            safetyTip = "Wait for official all-clear announcements before leaving shelter.",
            category = "Cyclone",
            difficulty = FlashcardDifficulty.MEDIUM
        ),
        SafetyFlashcard(
            id = "fc_cyc_2",
            question = "How should you prepare outdoor items before a cyclone?",
            answer = "Secure or bring indoors loose items that could blow away and cause injury.",
            safetyTip = "Charge phones and backup batteries before power lines are affected.",
            category = "Cyclone",
            difficulty = FlashcardDifficulty.EASY
        ),
        // Tsunamis
        SafetyFlashcard(
            id = "fc_tsu_1",
            question = "What natural warning sign near a coast signals a possible tsunami?",
            answer = "A strong earthquake, sudden receding of ocean water, or a loud roaring sound.",
            safetyTip = "Move immediately to high ground without waiting for a siren.",
            category = "Tsunami",
            difficulty = FlashcardDifficulty.EASY
        ),
        SafetyFlashcard(
            id = "fc_tsu_2",
            question = "Is the first tsunami wave always the largest?",
            answer = "No. Later waves in a tsunami series can be much larger and arrive hours apart.",
            safetyTip = "Remain on high ground until officials say it is safe.",
            category = "Tsunami",
            difficulty = FlashcardDifficulty.MEDIUM
        ),
        // Landslides
        SafetyFlashcard(
            id = "fc_lan_1",
            question = "What are early warning signs of a landslide?",
            answer = "New cracks in walls or roads, tilting trees or poles, and muddy stream water.",
            safetyTip = "Move away from steep slopes during heavy prolonged rain.",
            category = "Landslide",
            difficulty = FlashcardDifficulty.MEDIUM
        ),
        SafetyFlashcard(
            id = "fc_lan_2",
            question = "Which direction should you move if a landslide starts nearby?",
            answer = "Quickly move out of its path to higher ground, perpendicular to the slide.",
            safetyTip = "Avoid river valleys and drainage channels.",
            category = "Landslide",
            difficulty = FlashcardDifficulty.HARD
        ),
        // Wildfires
        SafetyFlashcard(
            id = "fc_wf_1",
            question = "What helps protect your breathing during heavy wildfire smoke?",
            answer = "Stay indoors with closed windows and wear a properly fitted N95 mask if outside.",
            safetyTip = "Plan two evacuation routes before fire season.",
            category = "Wildfire",
            difficulty = FlashcardDifficulty.EASY
        ),
        SafetyFlashcard(
            id = "fc_wf_2",
            question = "What should you do when an official wildfire evacuation order is issued?",
            answer = "Leave immediately with your go-bag and follow designated evacuation routes.",
            safetyTip = "Avoid driving through dense smoke with low visibility.",
            category = "Wildfire",
            difficulty = FlashcardDifficulty.EASY
        ),
        // Droughts
        SafetyFlashcard(
            id = "fc_dr_1",
            question = "What is the best household habit to reduce drought impact?",
            answer = "Fix leaks promptly, reuse greywater safely, and prioritize drinking and hygiene.",
            safetyTip = "Maintain clean emergency drinking water reserves.",
            category = "Drought",
            difficulty = FlashcardDifficulty.EASY
        ),
        SafetyFlashcard(
            id = "fc_dr_2",
            question = "How does rainwater harvesting help during droughts?",
            answer = "It captures seasonal rain to store water and recharge groundwater.",
            safetyTip = "Follow local water conservation and rationing orders.",
            category = "Drought",
            difficulty = FlashcardDifficulty.MEDIUM
        ),
        // Industrial & Chemical Accidents
        SafetyFlashcard(
            id = "fc_ind_1",
            question = "What should you do if ordered to shelter in place during a chemical leak?",
            answer = "Stay indoors, close all windows and doors, and turn off ventilation systems.",
            safetyTip = "Wait for official clearance before stepping outside.",
            category = "Industrial & Chemical",
            difficulty = FlashcardDifficulty.HARD
        ),
        SafetyFlashcard(
            id = "fc_ind_2",
            question = "What if you smell strong chemical fumes or experience sudden eye irritation?",
            answer = "Move away from the source toward fresh air and contact local emergency services.",
            safetyTip = "Never touch spilled unknown substances.",
            category = "Industrial & Chemical",
            difficulty = FlashcardDifficulty.MEDIUM
        )
    )

    val categories: List<String> = listOf("All") + all.map { it.category }.distinct()
}
