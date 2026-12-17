package io.kiquar.plugin.gdscript

import android.content.res.Resources
import com.rk.file.FileType
import com.rk.icons.Icon

class GDScriptLanguage(resources: Resources) : FileType {
    override val extensions = listOf("gd")
    override val textmateScope = "source.gd"
    override val name = "gdscript"
    override val title = "GDScript"
    override val icon = Icon.ExternalResourceIcon(R.drawable.gdscript, resources)
}
