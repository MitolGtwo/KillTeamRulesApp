package com.example.killteamruleset.ui.data

import com.example.killteamruleset.R
import com.example.killteamruleset.ui.model.Ability
import com.example.killteamruleset.ui.model.Archetypes
import com.example.killteamruleset.ui.model.TacOp
import com.example.killteamruleset.ui.model.Team

object TacOpRepository {


    fun getTacOpsForTeam(team: Team?): List<TacOp> {
        if (team == null) return emptyList()

        return allTacOps.filter { tacOp ->
            tacOp.archetype in team.archetypes
        }
    }


    val allTacOps = listOf(
        // RECON
        TacOp(
            id = "recon_01",
            title = "SCAN ENEMY POSITION",
            archetype = Archetypes.RECON,
            reveal = R.string.recon_01_reveal,
            missionAction = Ability(
                title = "SCAN ENEMIES",
                usage = R.string.recon_01_usage,
                description = R.string.recon_01_description
            ),
            additionalRules = null,

            victoryPoints = R.string.recon_01_victory,
        ),
        TacOp(
            id = "recon_02",
            title = "FLARE SIGNAL",
            archetype = Archetypes.RECON,
            reveal = R.string.recon_02_reveal,
            missionAction = Ability(
                title = "FLARE",
                usage = R.string.recon_02_usage,
                description = R.string.recon_02_description
            ),
            additionalRules = R.string.recon_02_additional,

            victoryPoints = R.string.recon_02_victory
        ),
        TacOp(
            id = "recon_03",
            title = "SCOUT AHEAD",
            archetype = Archetypes.RECON,
            reveal = R.string.recon_03_reveal,
            additionalRules = R.string.recon_03_additional,

            victoryPoints = R.string.recon_03_victory,
        ),
        // SECURITY

        TacOp(
            id = "security_01",
            title = "SEEKERS",
            archetype = Archetypes.SECURITY,
            reveal = R.string.security_01_reveal,
            missionAction = null,
            additionalRules = R.string.security_01_additional,

            victoryPoints = R.string.security_01_victory
        ),
        TacOp(
            id = "security_02",
            title = "SECURE PERIMETER",
            archetype = Archetypes.SECURITY,
            reveal = R.string.security_02_reveal,
            additionalRules = null,

            victoryPoints = R.string.security_02_victory
        ),
        TacOp(
            id = "security_03",
            title = "RITUAL",
            archetype = Archetypes.SECURITY,
            reveal = R.string.security_03_reveal,
            additionalRules = R.string.security_03_additional,

            victoryPoints = R.string.security_03_victory
        ),
        TacOp(
            id = "seek_and_destroy_01",
            title = "TROPHIES",
            archetype = Archetypes.SEEK_AND_DESTROY,
            reveal = R.string.seek_and_destroy_01_reveal,
            missionAction = Ability(
                title = "CLAIM TROPHY",
                usage = R.string.seek_and_destroy_01_usage,
                description = R.string.seek_and_destroy_01_description
            ),
            additionalRules = R.string.seek_and_destroy_01_additional,
            victoryPoints = R.string.seek_and_destroy_01_victory
        ),
        TacOp(
            id = "seek_and_destroy_02",
            title = "BLOOD RITES",
            archetype = Archetypes.SEEK_AND_DESTROY,
            reveal = R.string.seek_and_destroy_02_reveal,
            missionAction = Ability(
                title = "BLOOD RITES",
                usage = R.string.seek_and_destroy_02_usage,
                description = R.string.seek_and_destroy_02_description
            ),
            additionalRules = R.string.seek_and_destroy_02_additional,
            victoryPoints = R.string.seek_and_destroy_02_victory
        ),
        TacOp(
            id = "seek_and_destroy_03",
            title = "TARGETED FOR ELIMINATION",
            archetype = Archetypes.SEEK_AND_DESTROY,
            reveal = R.string.seek_and_destroy_03_reveal,
            additionalRules = R.string.seek_and_destroy_03_additional,
            victoryPoints = R.string.seek_and_destroy_03_victory
        ),
        TacOp(
            id = "infiltration_01",
            title = "SABOTAGE",
            archetype = Archetypes.INFILTRATION,
            reveal = R.string.infiltration_01_reveal,
            missionAction = Ability(
                title = "BLOOD RITES",
                usage = R.string.infiltration_01_usage,
                description = R.string.infiltration_01_description
            ),
            additionalRules = R.string.infiltration_01_additional,
            victoryPoints = R.string.infiltration_01_victory
        ),
        TacOp(
            id = "infiltration_02",
            title = "PLACE DEVICES",
            archetype = Archetypes.INFILTRATION,
            reveal = R.string.infiltration_02_reveal,
            missionAction = Ability(
                title = "Place Device",
                usage = R.string.infiltration_02_usage,
                description = R.string.infiltration_02_description
            ),
            additionalRules = R.string.infiltration_02_additional,
            victoryPoints = R.string.infiltration_02_victory,
        ),
        TacOp(
            id = "infiltration_03",
            title = "INTERCEPT ENEMY PLANS",
            archetype = Archetypes.INFILTRATION,
            reveal = R.string.infiltration_03_reveal,
            missionAction = Ability(
                title = "INTERCEPT ENEMY PLANS",
                usage = R.string.infiltration_03_usage,
                description = R.string.infiltration_03_description
            ),
            additionalRules = null,
            victoryPoints = R.string.infiltration_03_victory
        ),
    )

    fun getTacOpTitle(id: String?): String {
        if (id == null) return "None"

        return allTacOps
            .find { it.id == id }
            ?.title
            ?: "Unknown"
    }

    fun getAll(): List<TacOp> = allTacOps

    fun getByArchetype(archetype: Archetypes): List<TacOp> =
        allTacOps.filter { it.archetype == archetype }
}