
package com.rhuertas.parallaxteest

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import parallaxteest.shared.generated.resources.Res
import parallaxteest.shared.generated.resources.manyflowers

@Composable
fun App() {
    fun Modifier.parallaxLayoutModifier(scrollState: ScrollState, rate: Int) =
    layout { measurable, constraints ->
        val placeable = measurable.measure(constraints)
        val height = if (rate > 0) scrollState.value / rate else scrollState.value
        layout(placeable.width, placeable.height) {
            placeable.place(0, height)
        }
    }

    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState),
    ) {

        Image(
            painterResource(Res.drawable.manyflowers),
            contentDescription = "flowers",
            contentScale = ContentScale.Fit,
            // Reduce scrolling rate by half.
            modifier = Modifier.parallaxLayoutModifier(scrollState, 2)
        )

        Text(
            text = "Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.Jiménez detalló el destino de cada uno de los 17 pedidos ingresados al sistema. Catorce fueron presentados por terceras personas y no llegaron a ser admitidos. Dos más fueron declarados improcedentes porque sus solicitantes no subsanaron el plazo exigido. El último, evaluado este viernes, corrió la misma suerte.\n" +
                    "\n" +
                    "El funcionario fue tajante al referirse al futuro del caso. Aseguró que el Ministerio ya se pronunció sobre el fondo del asunto y que no existe ningún margen para una nueva revisión. \"No hay más que hablar sobre el tema. No hay ninguna gracia, ningún indulto\", remarcó.sjsjsjsjjs djsjds",
            modifier = Modifier
                .background(Color.Transparent)
                .padding(horizontal = 8.dp),

            )
    }
}

