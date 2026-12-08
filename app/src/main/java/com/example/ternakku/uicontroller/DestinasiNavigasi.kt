package com.example.ternakku.uicontroller

interface DestinasiNavigasi {
    val route: String
}

object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
}

object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
}

object DestinasiProfil : DestinasiNavigasi {
    override val route = "profil"
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry"
}

object DestinasiDetail : DestinasiNavigasi {

    override val route = "detail"

    const val itemIdArg = "itemId"

    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEdit : DestinasiNavigasi {

    override val route = "edit"

    const val itemIdArg = "itemId"

    val routeWithArgs = "$route/{$itemIdArg}"
}