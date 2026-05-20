package org.mitienda.project.ui.aplicacion

import androidx.compose.runtime.Composable
import org.mitienda.project.ui.pantallas.PantallaLogin
import org.mitienda.project.ui.estado.recordarEstadoAplicacionTienda
import org.mitienda.project.ui.pantallas.PantallaTienda
import org.mitienda.project.ui.tema.TemaTienda

@Composable
fun AplicacionTienda() {
    val estadoAplicacion = recordarEstadoAplicacionTienda()

    TemaTienda {
        if (estadoAplicacion.sesionIniciada) {
            PantallaTienda(
                estado = estadoAplicacion,
            )
        } else {
            PantallaLogin(
                datos = estadoAplicacion.datosActuales,
                credenciales = estadoAplicacion.credencialesLogin,
                alCambiarUsuario = estadoAplicacion::actualizarUsuario,
                alCambiarClave = estadoAplicacion::actualizarClave,
                alIniciarSesion = estadoAplicacion::iniciarSesion,
            )
        }
    }
}
