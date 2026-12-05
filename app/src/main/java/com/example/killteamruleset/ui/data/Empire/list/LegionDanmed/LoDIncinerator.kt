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


val LoDIncinerator = Operative(
    name = "Legionnaire Incinerator",
    imageRes = R.drawable.lod_incinerator,
    stats = OperativeStats(
        apl = 2,
        move = "6\"",
        save = "3+",
        wounds = 12
    ),
    weapons = listOf(
        WeaponProfile(
            name = "Bolt Pistol",
            type = WeaponType.RANGED,
            attacks = 4,
            hit = "3+",
            damage = "3/4",
            keywords = listOf(
                Range(8)
            )
        ),
        WeaponProfile(
            name = "Heavy Flamer (Standard)",
            type = WeaponType.RANGED,
            attacks = 5,
            hit = "2+",
            damage = "3/3",
            keywords = listOf(
                Range(8),
                Heavy("Reposition"),
                Saturate,
                Torrent(2)
            )
        ),
        WeaponProfile(
            name = "Heavy Flamer (Deluge)",
            type = WeaponType.RANGED,
            attacks = 4,
            hit = "2+",
            damage = "3/3",
            keywords = listOf(
                Range(4),
                Heavy("Reposition"),
                Saturate,
                Seek_light,
                Torrent(0)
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
            title = "Burning Vanguard",
            usage = R.string.burning_vanguard_usage,
            description = R.string.burning_vanguard_description
        )
    ),
    keywords = listOf(
        "LEGION OF THE DAMNED",
        "IMPERIUM",
        "ADEPTUS ASTARTES",
        "INCINERATOR",
        "32MM"
    )
)
