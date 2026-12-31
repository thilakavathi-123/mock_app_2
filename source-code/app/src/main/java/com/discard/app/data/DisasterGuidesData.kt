package com.discard.app.data

import com.discard.app.model.DisasterGuide

object DisasterGuidesData {

    val all: List<DisasterGuide> = listOf(
        DisasterGuide(
            id = "flood",
            name = "Flood",
            definition = "An overflow of water onto land that is normally dry, often caused by heavy rain, river overflow, or storm surge.",
            causes = listOf(
                "Intense or prolonged rainfall",
                "Overflowing rivers, lakes, or dams",
                "Poor urban drainage systems",
                "Coastal storm surges from cyclones"
            ),
            warningSigns = listOf(
                "Continuous heavy rainfall and rising local water levels",
                "Official flood watches or warnings from meteorological authorities",
                "Water pooling rapidly on roads and low-lying areas"
            ),
            possibleImpacts = listOf(
                "Damage to homes, roads, and electrical systems",
                "Contamination of drinking water supplies",
                "Displacement and risk of waterborne diseases"
            ),
            preventionMethods = listOf(
                "Keep drains and waterways clear of debris",
                "Avoid building in known floodplains when possible",
                "Elevate electrical appliances and valuables in flood-prone homes"
            ),
            beforeInstructions = listOf(
                "Identify higher ground and safe evacuation routes",
                "Prepare an emergency kit with clean water, food, flashlight, and medicines",
                "Store important documents in waterproof bags"
            ),
            duringInstructions = listOf(
                "Move immediately to higher ground if advised",
                "Never walk, swim, or drive through moving floodwater",
                "Turn off electricity and gas at the main switch if water enters the building"
            ),
            afterInstructions = listOf(
                "Wait for official clearance before returning home",
                "Avoid contact with floodwater and boil drinking water if safety is uncertain",
                "Check for structural damage and downed power lines before entering buildings"
            ),
            source = "NDMA (India), WHO, Red Cross"
        ),
        DisasterGuide(
            id = "earthquake",
            name = "Earthquake",
            definition = "Sudden shaking of the ground caused by the release of energy along faults in the Earth's crust.",
            causes = listOf(
                "Movement of tectonic plates along fault lines",
                "Volcanic activity in seismic regions",
                "Subsurface rock fractures"
            ),
            warningSigns = listOf(
                "Most earthquakes occur with little or no advance warning",
                "Early warning systems may give seconds of alert in some regions"
            ),
            possibleImpacts = listOf(
                "Structural collapse of buildings and bridges",
                "Falling glass, furniture, and utility lines",
                "Secondary hazards such as fires, landslides, or tsunamis"
            ),
            preventionMethods = listOf(
                "Follow seismic building codes and retrofit vulnerable structures",
                "Anchor tall furniture, water heaters, and heavy shelves to walls",
                "Practice regular Drop, Cover, and Hold On drills"
            ),
            beforeInstructions = listOf(
                "Identify safe spots in each room under sturdy tables or desks",
                "Keep shoes and a flashlight near your bed",
                "Learn how to shut off gas and water valves"
            ),
            duringInstructions = listOf(
                "Drop to your hands and knees, take Cover under sturdy furniture, and Hold On",
                "Stay away from windows, glass, and heavy objects that could fall",
                "If outdoors, move to an open area away from buildings, trees, and wires"
            ),
            afterInstructions = listOf(
                "Expect aftershocks and stay alert",
                "Evacuate damaged buildings carefully and do not use elevators",
                "Check for gas leaks and avoid using open flames"
            ),
            source = "NDMA (India), NDRF, Red Cross"
        ),
        DisasterGuide(
            id = "cyclone",
            name = "Cyclone",
            definition = "A large, rotating storm system with strong winds, heavy rainfall, and storm surges over warm ocean waters.",
            causes = listOf(
                "Warm sea surface temperatures",
                "Low atmospheric pressure systems over oceans",
                "Converging moist winds"
            ),
            warningSigns = listOf(
                "Official cyclone watches and warnings from meteorological departments",
                "Rapidly falling air pressure, dark skies, and rising wind speeds",
                "Large ocean swells and coastal tide surges"
            ),
            possibleImpacts = listOf(
                "Roof and structural damage from high winds",
                "Coastal flooding and storm surge inundation",
                "Power outages, fallen trees, and disrupted transport"
            ),
            preventionMethods = listOf(
                "Strengthen roofs, doors, and windows in coastal regions",
                "Trim loose tree branches near buildings",
                "Follow coastal evacuation zoning guidelines"
            ),
            beforeInstructions = listOf(
                "Monitor official forecasts and charge phones and backup batteries",
                "Secure loose outdoor objects and board up exposed windows",
                "Know your nearest designated cyclone shelter"
            ),
            duringInstructions = listOf(
                "Stay indoors away from windows and glass doors",
                "Disconnect electrical appliances to prevent surge damage",
                "Do not go outside during the calm 'eye' of the storm; winds will resume"
            ),
            afterInstructions = listOf(
                "Wait for official all-clear announcements before leaving shelter",
                "Stay clear of downed power lines and floodwater",
                "Report damaged utilities and check on neighbors safely"
            ),
            source = "NDMA (India), NDRF, Red Cross"
        ),
        DisasterGuide(
            id = "tsunami",
            name = "Tsunami",
            definition = "A series of powerful ocean waves triggered by underwater disturbances such as earthquakes or landslides.",
            causes = listOf(
                "Large undersea earthquakes",
                "Underwater landslides or volcanic eruptions",
                "Coastal slope collapses into the ocean"
            ),
            warningSigns = listOf(
                "Strong or long earthquake felt near the coast",
                "Sudden, unusual retreat or rapid rise of ocean water",
                "Loud roaring sound coming from the ocean"
            ),
            possibleImpacts = listOf(
                "Severe coastal flooding and high-velocity wave impacts",
                "Destruction of coastal buildings, ports, and roads",
                "Contamination of coastal freshwater sources"
            ),
            preventionMethods = listOf(
                "Maintain tsunami early warning systems and sirens",
                "Keep coastal evacuation routes clearly marked",
                "Educate coastal communities on natural warning signs"
            ),
            beforeInstructions = listOf(
                "Learn the fastest route from the coast to high ground",
                "Identify evacuation zones above recommended sea-level heights",
                "Keep an emergency go-bag ready"
            ),
            duringInstructions = listOf(
                "Move immediately to high ground or far inland—do not wait for a siren",
                "Stay away from beaches, harbors, and rivers connected to the sea",
                "Do not stop to watch incoming waves"
            ),
            afterInstructions = listOf(
                "Remain on high ground until authorities declare it safe to return",
                "Be aware that later waves can be larger than the first",
                "Avoid damaged coastal buildings and contaminated water"
            ),
            source = "NDMA (India), Red Cross"
        ),
        DisasterGuide(
            id = "landslide",
            name = "Landslide",
            definition = "The downward movement of rock, soil, or debris down a slope due to gravity and slope instability.",
            causes = listOf(
                "Heavy or prolonged rainfall saturating slopes",
                "Earthquakes or volcanic activity",
                "Deforestation or unsafe slope excavation"
            ),
            warningSigns = listOf(
                "New cracks in walls, roads, or hillsides",
                "Tilting trees, utility poles, or fences",
                "Sudden trickling or muddying of nearby streams"
            ),
            possibleImpacts = listOf(
                "Burial of homes, vehicles, and roads",
                "Blocked rivers causing sudden downstream flooding",
                "Loss of power, water, and communication lines"
            ),
            preventionMethods = listOf(
                "Maintain vegetation cover and proper slope drainage",
                "Avoid building at the base or edge of steep, unstable slopes",
                "Use retaining walls and engineering assessments in hilly areas"
            ),
            beforeInstructions = listOf(
                "Learn local landslide hazard maps and evacuation paths",
                "Watch for heavy rain advisories in mountainous regions",
                "Report slope cracks or unusual ground movement to local authorities"
            ),
            duringInstructions = listOf(
                "Move quickly out of the path of the landslide or debris flow",
                "Head to higher ground perpendicular to the slide if possible",
                "Stay away from river valleys and drainage channels"
            ),
            afterInstructions = listOf(
                "Stay away from the slide area as additional slides may follow",
                "Check for injured persons without entering unstable zones",
                "Report broken utility lines and blocked roads"
            ),
            source = "NDMA (India), NDRF"
        ),
        DisasterGuide(
            id = "wildfire",
            name = "Wildfire",
            definition = "An uncontrolled fire spreading through vegetation such as forests, grasslands, or brush.",
            causes = listOf(
                "Lightning strikes during dry conditions",
                "Unattended campfires, discarded cigarettes, or burning debris",
                "Equipment sparks and downed power lines"
            ),
            warningSigns = listOf(
                "Smoke plumes, ash fall, or smell of burning vegetation",
                "High temperatures, low humidity, and strong dry winds",
                "Official fire weather alerts or evacuation advisories"
            ),
            possibleImpacts = listOf(
                "Destruction of homes, forests, and wildlife habitats",
                "Hazardous air quality causing respiratory illness",
                "Road closures and power interruptions"
            ),
            preventionMethods = listOf(
                "Never leave campfires or outdoor burning unattended",
                "Clear dry leaves and flammable brush away from buildings",
                "Follow local burn bans during dry seasons"
            ),
            beforeInstructions = listOf(
                "Plan two evacuation routes out of your neighborhood",
                "Prepare masks (such as N95) to reduce smoke inhalation",
                "Keep emergency supplies and key documents ready to go"
            ),
            duringInstructions = listOf(
                "Evacuate immediately when ordered by authorities",
                "Close windows, doors, and vents to keep smoke out if sheltering briefly",
                "Avoid driving through dense smoke with low visibility"
            ),
            afterInstructions = listOf(
                "Do not return until officials declare the area safe",
                "Watch for smoldering debris, hot ash, and weakened trees",
                "Avoid inhaling ash during cleanup and wear protective gear"
            ),
            source = "WHO, Red Cross"
        ),
        DisasterGuide(
            id = "drought",
            name = "Drought",
            definition = "An extended period of abnormally low rainfall leading to water shortages for people, agriculture, and ecosystems.",
            causes = listOf(
                "Prolonged lack of rainfall or snowpack",
                "High temperatures increasing evaporation",
                "Unsustainable water consumption"
            ),
            warningSigns = listOf(
                "Falling reservoir, well, and river levels",
                "Dry, cracked soil and stressed crops or vegetation",
                "Official drought advisories and water restrictions"
            ),
            possibleImpacts = listOf(
                "Reduced drinking water availability",
                "Crop failure and food price increases",
                "Higher risk of wildfires and heat-related illness"
            ),
            preventionMethods = listOf(
                "Practice rainwater harvesting and groundwater recharge",
                "Fix household leaks and use water-efficient fixtures",
                "Adopt drought-resistant crops and drip irrigation"
            ),
            beforeInstructions = listOf(
                "Store safe emergency drinking water reserves",
                "Learn local water conservation guidelines",
                "Maintain clean water storage containers"
            ),
            duringInstructions = listOf(
                "Follow official water rationing and conservation orders",
                "Prioritize water for drinking, cooking, and basic hygiene",
                "Avoid unnecessary outdoor watering and car washing"
            ),
            afterInstructions = listOf(
                "Continue conserving water while reservoirs recover",
                "Check wells and pipes for sediment or damage",
                "Support long-term community water resilience measures"
            ),
            source = "NDMA (India), WHO"
        ),
        DisasterGuide(
            id = "industrial_chemical",
            name = "Industrial & Chemical Accidents",
            definition = "Unplanned releases of hazardous substances, fires, or explosions occurring at industrial plants or during transport.",
            causes = listOf(
                "Equipment failure or poor maintenance",
                "Human error in handling hazardous materials",
                "Transportation accidents involving chemical containers",
                "Natural disasters damaging industrial facilities"
            ),
            warningSigns = listOf(
                "Facility sirens, visible chemical plumes, or unusual odors",
                "Eye, throat, or skin irritation reported nearby",
                "Official shelter-in-place or evacuation alerts"
            ),
            possibleImpacts = listOf(
                "Toxic air, water, or soil contamination",
                "Acute respiratory distress, burns, or poisoning",
                "Long-term environmental and public health risks"
            ),
            preventionMethods = listOf(
                "Follow strict industrial safety protocols and inspections",
                "Store chemicals safely with proper labeling",
                "Keep emergency response plans updated near industrial zones"
            ),
            beforeInstructions = listOf(
                "Know whether your home is near industrial corridors or storage sites",
                "Keep plastic sheeting, tape, and basic protective masks available",
                "Follow local emergency alert channels"
            ),
            duringInstructions = listOf(
                "Follow official orders to either evacuate or shelter in place immediately",
                "If sheltering inside, close all windows, doors, and ventilation systems",
                "Avoid touching spilled substances or breathing visible fumes"
            ),
            afterInstructions = listOf(
                "Do not re-enter affected zones until cleared by hazardous-materials teams",
                "Seek medical attention immediately if exposed or feeling unwell",
                "Wait for official confirmation before drinking tap water or eating local produce"
            ),
            source = "NDMA (India), WHO, Red Cross"
        )
    )

    fun findById(id: String): DisasterGuide? = all.firstOrNull { it.id == id }
}
