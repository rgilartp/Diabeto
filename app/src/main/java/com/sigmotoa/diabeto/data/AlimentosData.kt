

package com.sigmotoa.diabeto.data

import android.content.Context
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.model.Alimento

object AlimentosData {
    // Función que recibe Context como parámetro
    fun getAlimentos(context: Context): List<Alimento> {
        return listOf(
            Alimento(1, context.getString(R.string.Pescado), R.drawable.fish_svgrepo_com, true),
            Alimento(2, context.getString(R.string.Pollo), R.drawable.pollo, true),
            Alimento(3, context.getString(R.string.Brócolo), R.drawable.brocoli, true),
            Alimento(4, context.getString(R.string.Olivas), R.drawable.olivas, true),
            Alimento(5, context.getString(R.string.Manzana), R.drawable.manzana, true),
            Alimento(6, context.getString(R.string.Huevo), R.drawable.huevo, true),
            Alimento(7, context.getString(R.string.Hamburguesa), R.drawable.hamburger, false),
            Alimento(8, context.getString(R.string.PapasFritas), R.drawable.papas, false),
            Alimento(9, context.getString(R.string.Refresco), R.drawable.soda, false),
            Alimento(10, context.getString(R.string.Dulce), R.drawable.chocolate, false),
            Alimento(11, context.getString(R.string.Mantequilla), R.drawable.mantequilla, false)
        )
    }
}