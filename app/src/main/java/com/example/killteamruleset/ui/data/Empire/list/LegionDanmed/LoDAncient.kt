package com.example.killteamruleset.ui.data.Empire.list.LegionDanmed

import com.example.killteamruleset.ui.model.Heavy
import com.example.killteamruleset.ui.model.Saturate
import com.example.killteamruleset.ui.model.Seek_light
import com.example.killteamruleset.ui.model.Torrent
import com.example.killteamruleset.R
import com.example.killteamruleset.ui.model.Ability
import com.example.killteamruleset.ui.model.Brutal
import com.example.killteamruleset.ui.model.Operative
import com.example.killteamruleset.ui.model.OperativeStats
import com.example.killteamruleset.ui.model.Range
import com.example.killteamruleset.ui.model.WeaponProfile
import com.example.killteamruleset.ui.model.WeaponType


val LoDAncient = Operative(
    name = "Legionnaire Ancient",
    imageRes = R.drawable.lod_banner,
    stats = OperativeStats(
        apl = 2,
        move = "6\"",
        save = "3+",
        wounds = 12
    ),
    weapons = listOf(
        WeaponProfile(
            name = "Boltgun",
            type = WeaponType.RANGED,
            attacks = 4,
            hit = "3+",
            damage = "3/4",
            keywords = listOf(
            )
        ),
        WeaponProfile(
            name = "Blazing Blade",
            type = WeaponType.MELEE,
            attacks = 4,
            hit = "3+",
            damage = "3/4",
            keywords = listOf(
                Brutal
            )
        )
    ),

    abilities = listOf(
        Ability(
            title = "Vexilla Mortis",
            usage = R.string.vexila_mortis_usage,
            description = R.string.vexila_mortis_description
        ),
        Ability(
            title = "Icon Bearer",
            usage = R.string.LoD_iconbearer_usage,
            description = R.string.LoD_iconbearer_description
        ),
    ),
    keywords = listOf(
        "LEGION OF THE DAMNED",
        "IMPERIUM",
        "ADEPTUS ASTARTES",
        "ANCIENT",
        "32MM"
    )
)
