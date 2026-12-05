package com.example.killteamruleset.ui.data

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.example.killteamruleset.ui.model.GameMap
import com.example.killteamruleset.ui.model.MapCategory
import com.example.killteamruleset.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp


object MapsRepository {

    fun byCategory(category: MapCategory): List<GameMap> {
        return allMaps.filter { it.category == category }
    }
}

    val allMaps = listOf(

        // ─── VOLKUS ───
        GameMap(
            id = "components",
            category = MapCategory.VOLKUS,
            number = 0,
            title = "Volkus component",
            image = R.drawable.vk_comp,
            randomizable = false

        ),
        GameMap(
            id = "volkus_1",
            category = MapCategory.VOLKUS,
            number = 1,
            title = "Volkus Map 1",
            image = R.drawable.map_vk_13
        ),
        GameMap(
            id = "volkus_2",
            category = MapCategory.VOLKUS,
            number = 2,
            title = "Volkus Map 2",
            image = R.drawable.map_vk_14
        ),
        GameMap(
            id = "volkus_3",
            category = MapCategory.VOLKUS,
            number = 3,
            title = "Volkus Map 3",
            image = R.drawable.map_vk_15
        ),
        GameMap(
            id = "volkus_4",
            category = MapCategory.VOLKUS,
            number = 4,
            title = "Volkus Map 4",
            image = R.drawable.map_vk_16
        ),
        GameMap(
            id = "volkus_5",
            category = MapCategory.VOLKUS,
            number = 5,
            title = "Volkus Map 5",
            image = R.drawable.map_vk_17
        ),
        GameMap(
            id = "volkus_6",
            category = MapCategory.VOLKUS,
            number = 6,
            title = "Volkus Map 6",
            image = R.drawable.map_vk_18
        ),



        /*GameMap(
            id = "volkus_1",
            category = MapCategory.VOLKUS,
            number = 1,
            title = "Volkus Map 1",
            image = R.drawable.map_vk_1
        ),
        GameMap(
            id = "volkus_2",
            category = MapCategory.VOLKUS,
            number = 2,
            title = "Volkus Map 2",
            image = R.drawable.map_vk_2,
        ),
        GameMap(
            id = "volkus_3",
            category = MapCategory.VOLKUS,
            number = 3,
            title = "Volkus Map 3",
            image = R.drawable.map_vk_3
        ),
        GameMap(
            id = "volkus_4",
            category = MapCategory.VOLKUS,
            number = 4,
            title = "Volkus Map 4",
            image = R.drawable.map_vk_4
        ),
        GameMap(
            id = "volkus_5",
            category = MapCategory.VOLKUS,
            number = 5,
            title = "Volkus Map 5",
            image = R.drawable.map_vk_5
        ),
        GameMap(
            id = "volkus_6",
            category = MapCategory.VOLKUS,
            number = 6,
            title = "Volkus Map 6",
            image = R.drawable.map_vk_6
        ),
        GameMap(
            id = "volkus_7",
            category = MapCategory.VOLKUS,
            number = 7,
            title = "Volkus Map 7",
            image = R.drawable.map_vk_7
        ),
        GameMap(
            id = "volkus_8",
            category = MapCategory.VOLKUS,
            number = 8,
            title = "Volkus Map 8",
            image = R.drawable.map_vk_8
        ),
        GameMap(
            id = "volkus_9",
            category = MapCategory.VOLKUS,
            number = 9,
            title = "Volkus Map 9",
            image = R.drawable.map_vk_9
        ),
        GameMap(
            id = "volkus_10",
            category = MapCategory.VOLKUS,
            number = 10,
            title = "Volkus Map 10",
            image = R.drawable.map_vk_10
        ),
        GameMap(
            id = "volkus_11",
            category = MapCategory.VOLKUS,
            number = 11,
            title = "Volkus Map 11",
            image = R.drawable.map_vk_11
        ),
        GameMap(
            id = "volkus_12",
            category = MapCategory.VOLKUS,
            number = 12,
            title = "Volkus Map 12",
            image = R.drawable.map_vk_12
        ),*/
        GameMap(
            id = "itd_0",
            category = MapCategory.INTO_THE_DARK,
            number = 1,
            title = "Into the Oscurito Map 1",
            image = R.drawable.itd_comp1,
                    randomizable = false
        ),
        GameMap(
            id = "itd_00",
            category = MapCategory.INTO_THE_DARK,
            number = 1,
            title = "Into the Oscurito Map 1",
            image = R.drawable.itd_comp2,
            randomizable = false
        ),
        GameMap(
            id = "itd_1",
            category = MapCategory.INTO_THE_DARK,
            number = 1,
            title = "Into the Oscurito Map 1",
            image = R.drawable.map_itd_1
        ),
        GameMap(
            id = "itd_2",
            category = MapCategory.INTO_THE_DARK,
            number = 2,
            title = "Into the Oscurito Map 2",
            image = R.drawable.map_itd_2
        ),
        GameMap(
            id = "itd_3",
            category = MapCategory.INTO_THE_DARK,
            number = 3,
            title = "Into the Oscurito Map 3",
            image = R.drawable.map_itd_3
        ),
        GameMap(
            id = "itd_4",
            category = MapCategory.INTO_THE_DARK,
            number = 4,
            title = "Into the Oscurito Map 4",
            image = R.drawable.map_itd_4
        ),
        GameMap(
            id = "itd_5",
            category = MapCategory.INTO_THE_DARK,
            number = 5,
            title = "Into the Oscurito Map 5",
            image = R.drawable.map_itd_5
        ),
        GameMap(
            id = "itd_6",
            category = MapCategory.INTO_THE_DARK,
            number = 6,
            title = "Into the Oscurito Map 6",
            image = R.drawable.map_itd_6
        ),

        GameMap(
            id = "tw_0",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.tw_comp1,
            randomizable = false
        ),
        GameMap(
            id = "tw_00",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.tw_comp2,
            randomizable = false
        ),

        GameMap(
            id = "tw_7",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.map_tw_7
        ),
        GameMap(
            id = "tw_8",
            category = MapCategory.TOMB_WORLD,
            number = 2,
            title = "Tombo World Map 2",
            image = R.drawable.map_tw_8
        ),
        GameMap(
            id = "tw_9",
            category = MapCategory.TOMB_WORLD,
            number = 3,
            title = "Tombo World Map 3",
            image = R.drawable.map_tw_9
        ),
        GameMap(
            id = "tw_10",
            category = MapCategory.TOMB_WORLD,
            number = 4,
            title = "Tombo World Map 4",
            image = R.drawable.map_tw_10
        ),
        GameMap(
            id = "tw_11",
            category = MapCategory.TOMB_WORLD,
            number = 5,
            title = "Tombo World Map 5",
            image = R.drawable.map_tw_11
        ),
        GameMap(
            id = "tw_12",
            category = MapCategory.TOMB_WORLD,
            number = 6,
            title = "Tombo World Map 6",
            image = R.drawable.map_tw_12
        ),
       /* GameMap(
            id = "tw_0",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.tw_comp1,
            randomizable = false
        ),
        GameMap(
            id = "tw_00",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.tw_comp2,
            randomizable = false
        ),
        GameMap(
            id = "tw_1",
            category = MapCategory.TOMB_WORLD,
            number = 1,
            title = "Tombo World Map 1",
            image = R.drawable.map_tw_1
        ),
        GameMap(
            id = "tw_2",
            category = MapCategory.TOMB_WORLD,
            number = 2,
            title = "Tombo World Map 2",
            image = R.drawable.map_tw_2
        ),
        GameMap(
            id = "tw_3",
            category = MapCategory.TOMB_WORLD,
            number = 3,
            title = "Tombo World Map 3",
            image = R.drawable.map_tw_3
        ),
        GameMap(
            id = "tw_4",
            category = MapCategory.TOMB_WORLD,
            number = 4,
            title = "Tombo World Map 4",
            image = R.drawable.map_tw_4
        ),
        GameMap(
            id = "tw_5",
            category = MapCategory.TOMB_WORLD,
            number = 5,
            title = "Tombo World Map 5",
            image = R.drawable.map_tw_5
        ),
        GameMap(
            id = "tw_6",
            category = MapCategory.TOMB_WORLD,
            number = 6,
            title = "Tombo World Map 6",
            image = R.drawable.map_tw_6
        )

        */

        /*GameMap(
            id = "armagedon",
            category = MapCategory.ARMAGEDON,
            number = 1,
            title = "Armagedon 0",
            image = R.drawable.comp_arma,
            randomizable = false
        ),*/
        GameMap(
            id = "armagedon_1",
            category = MapCategory.ARMAGEDON,
            number = 1,
            title = "Armagedon 1",
            image = R.drawable.map_arma_1
        ),
        GameMap(
            id = "armagedon_2",
            category = MapCategory.ARMAGEDON,
            number = 2,
            title = "Armagedon 2",
            image = R.drawable.map_arma_2
        ),
        GameMap(
            id = "armagedon_3",
            category = MapCategory.ARMAGEDON,
            number = 3,
            title = "Armagedon 3",
            image = R.drawable.map_arma_3
        ),
        GameMap(
            id = "armagedon_4",
            category = MapCategory.ARMAGEDON,
            number = 4,
            title = "Armagedon 4",
            image = R.drawable.map_arma_4
        ),
        GameMap(
            id = "armagedon_5",
            category = MapCategory.ARMAGEDON,
            number = 5,
            title = "Armagedon 5",
            image = R.drawable.map_arma_5
        ),
        GameMap(
            id = "armagedon_6",
            category = MapCategory.ARMAGEDON,
            number = 6,
            title = "Armagedon 6",
            image = R.drawable.map_arma_6
        ),



    )
@Composable
fun MapCategoryReference(category: MapCategory) {
    when (category) {
        MapCategory.VOLKUS -> {
            Image(
                painter = painterResource(R.drawable.vk_comp),
                contentDescription = null,
                modifier = Modifier
                    .height(320.dp)
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
                    .clip(RoundedCornerShape(12.dp)),

                contentScale = ContentScale.Fit
            )
        }

        MapCategory.INTO_THE_DARK -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Image(
                    painter = painterResource(R.drawable.itd_comp1),
                    contentDescription = null,
                    modifier = Modifier
                        .height(320.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
                Image(
                    painter = painterResource(R.drawable.itd_comp2),
                    contentDescription = null,
                    modifier = Modifier
                        .height(320.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
            }
        }

        MapCategory.TOMB_WORLD -> {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Image(
                    painter = painterResource(R.drawable.tw_comp1),
                    contentDescription = null,
                    modifier = Modifier
                        .height(320.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
                Image(
                    painter = painterResource(R.drawable.tw_comp2),
                    contentDescription = null,
                    modifier = Modifier
                        .height(320.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
            }
        }

        MapCategory.ARMAGEDON -> {
            // Placeholder for Armagedon layout/components reference
        }
    }
}



