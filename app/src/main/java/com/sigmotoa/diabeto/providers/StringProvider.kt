package com.sigmotoa.diabeto.providers

import android.content.Context
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings

class StringProvider(private val context: Context) {
    fun getString(key: String): String {
        return when (key) {
            AppStrings.MENU_TITULO -> context.getString(R.string.BotonMiniJuegos)
            AppStrings.MENU_HOSPITAL -> context.getString(R.string.BotonHospital)
            AppStrings.MENU_PARQUE -> context.getString(R.string.BotonParque)
            AppStrings.MENU_RESTAURANTE -> context.getString(R.string.BotonRestaurante)

            AppStrings.INFO_CONTENIDO -> context.getString(R.string.TextoIntroduccion)
            AppStrings.INFO_BOTON_CONTINUAR -> context.getString(R.string.BotonMiniJuegos)
            AppStrings.INFO_BOTON_CREDITOS -> context.getString(R.string.BotonCreditos)

            AppStrings.CREDITOS_TITULO -> context.getString(R.string.TituloCreditos)
            AppStrings.CREDITOS_DESARROLLADORES -> context.getString(R.string.TituloDesarrolladores)
            AppStrings.CREDITOS_ASOCIADOS -> context.getString(R.string.TituloAsociados)
            AppStrings.CREDITOS_CONSULTORES -> context.getString(R.string.TituloConsultores)
            AppStrings.CREDITOS_TUTORES -> context.getString(R.string.TituloTutores)

            AppStrings.TENSION_TITULO -> context.getString(R.string.TituloControlPresion)
            AppStrings.TENSION_INFO -> context.getString(R.string.TextoControlaPresion)
            AppStrings.TENSION_BOTON_INFLAR -> context.getString(R.string.BotonInflar)
            AppStrings.TENSION_BOTON_CONTROL -> context.getString(R.string.BotonControlPresion)
            AppStrings.TENSION_RESULTADOS_ALTO -> context.getString(R.string.TextoPresionMuyAlta)
            AppStrings.TENSION_RESULTADOS_MUYALTA -> context.getString(R.string.TextoPresionMuyAlta)
            AppStrings.TENSION_RESULTADOS_PERFECTO -> context.getString(R.string.TextoPresionBuena)

            AppStrings.GLUCOSA_TITULO -> context.getString(R.string.TituloChequeoGlucosa)
            AppStrings.GLUCOSA_INFO -> context.getString(R.string.TextoChequeoGlucosa)
            AppStrings.GLUCOSA_DESCRIPCION -> context.getString(R.string.TextoChequeoGlucosa)
            AppStrings.GLUCOSA_RECUERDA -> context.getString(R.string.TextoRecuerdaGlucosa)
            AppStrings.GLUCOSA_BOTON -> context.getString(R.string.BotonGlucosa)
            AppStrings.GLUCOSA_RESULTADO_NORMAL -> context.getString(R.string.TextoGlucosaBuena)
            AppStrings.GLUCOSA_RESULTADO_ELEVADA -> context.getString(R.string.TextoGlucosaAlta)
            AppStrings.GLUCOSA_RESULTADO_ALTA -> context.getString(R.string.TextoGlucosaMuyAlta)

            AppStrings.PLATO_TITULO -> context.getString(R.string.TituloPlatoSaludable)
            AppStrings.PLATO_INFO -> context.getString(R.string.TextoPlatoSaludable)
            AppStrings.PLATO_SUBTITULO -> context.getString(R.string.SubTituloSeleccionaAlimentos)
            AppStrings.PLATO_REVISAR -> context.getString(R.string.BotonVerResultados)
            AppStrings.PLATO_MAL -> context.getString(R.string.TextoMalAlimentado)
            AppStrings.PLATO_CASI -> context.getString(R.string.TextoAlimentoRegular)
            AppStrings.PLATO_BIEN -> context.getString(R.string.TextoBienAlimentado)

            AppStrings.MOVIMIENTO_TITULO -> context.getString(R.string.TituloDeporte)
            AppStrings.MOVIMIENTO_INFO -> context.getString(R.string.TextoDeporte)
            AppStrings.MOVIMIENTO_INSTRUCCION -> context.getString(R.string.TextoMarcaGol)
            AppStrings.MOVIMIENTO_NO_ALCANZADO -> context.getString(R.string.TextoMuyPocosGoles)
            AppStrings.MOVIMIENTO_BUEN_TRABAJO -> context.getString(R.string.TextoBuenosGoles)
            AppStrings.MOVIMIENTO_INCREIBLE -> context.getString(R.string.TextoMuyBuenosGoles)

            AppStrings.BOTON_INICIO -> context.getString(R.string.BotonInicio)
            AppStrings.BOTON_INTENTAR -> context.getString(R.string.BotonIntentaloNuevamente)

            else -> ""
        }
    }
}