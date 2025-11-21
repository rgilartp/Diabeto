package com.sigmotoa.diabeto.data

import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.model.Alimento

object AlimentosData {
    val alimentosPlatoSaludable = listOf(
        Alimento(1, "Pescado", R.drawable.fish_svgrepo_com, true),
        Alimento(2, "Pollo", R.drawable.pollo, true),
        Alimento(3, "Brócoli", R.drawable.brocoli, true),
        Alimento(4, "Olivas", R.drawable.olivas, true),
        Alimento(5, "Manzana", R.drawable.manzana, true),
        Alimento(6, "Huevo", R.drawable.huevo, true),
        Alimento(7, "Hamburguesa", R.drawable.hamburger, false),
        Alimento(8, "Papas Fritas", R.drawable.papas, false),
        Alimento(9, "Refresco", R.drawable.soda, false),
        Alimento(10, "Dulce", R.drawable.chocolate, false),
        Alimento(id = 11, nombre = "Banana", imagenResId = R.drawable.banana,esSaludable = false)
    )
}