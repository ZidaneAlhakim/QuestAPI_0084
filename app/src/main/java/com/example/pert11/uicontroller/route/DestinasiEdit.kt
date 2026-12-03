package com.example.pert11.uicontroller.route

import com.example.pert11.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes =     R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
