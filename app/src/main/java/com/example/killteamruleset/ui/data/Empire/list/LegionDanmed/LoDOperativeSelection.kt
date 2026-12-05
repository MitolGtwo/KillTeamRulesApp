package com.example.killteamruleset.ui.data.Empire.list.LegionDanmed


import com.example.killteamruleset.ui.model.OperativeSelectionRule


val LoDOperativeSelection: List<OperativeSelectionRule> = listOf(

    OperativeSelectionRule(
        text = "1 LEGION OF THE DAMNED SERGEANT Operative selected from the following list"
    ),
    OperativeSelectionRule(
        text = "• Bolt pistol, Blazing Blade",
        indent = 1
    ),
    OperativeSelectionRule(
        text = "• Plasma Pistol, Chainsword",
        indent = 1
    ),

    OperativeSelectionRule(
        text = "7 LEGION OF THE DAMNED Operatives selected from the following list:"
    ),

    OperativeSelectionRule(
        text = "ASSAULT INTERCESSOR GRENADIER",
        indent = 1
    ),

    OperativeSelectionRule(
        text = "GUNNER with one of the following options:",
        indent = 1
    ),
    OperativeSelectionRule(
        text = "Bolt Písto, Meltagun, Spectral Weapons",
        indent = 2
    ),
    OperativeSelectionRule(
        text = "Bolt Písto, Plasma Gun, Spectral Weapons",
        indent = 2
    ),

    OperativeSelectionRule(
        text = "ANCIENT",
        indent = 1
    ),

    OperativeSelectionRule(
        text = "INCINERATOR",
        indent = 1
    ),

    OperativeSelectionRule(
        text = "SPECTRAL",
        indent = 1
    ),


    OperativeSelectionRule(
        text = "Other than SPECTRAL Operatives, your kill team can only include each Operative on this list once.",
        isFooter = true
    )
)
