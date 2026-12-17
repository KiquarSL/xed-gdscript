package io.kiquar.plugin.gdscript

import androidx.annotation.Keep
import com.rk.extension.ExtensionAPI
import com.rk.extension.ExtensionContext
import com.rk.file.FileTypeManager
import io.github.rosemoe.sora.langs.textmate.registry.FileProviderRegistry
import io.github.rosemoe.sora.langs.textmate.registry.GrammarRegistry
import io.github.rosemoe.sora.langs.textmate.registry.provider.AssetsFileResolver

@Keep
@Suppress("unused")
class Main(context: ExtensionContext) : ExtensionAPI(context) {
    private var fileResolver: AssetsFileResolver? = null
    private var gdscriptLanguage: GDScriptLanguage? = null

    override fun onLoad() {
        val fileProviderRegistry = FileProviderRegistry.getInstance()
        fileResolver = AssetsFileResolver(context.assets).also {
            fileProviderRegistry.addFileProvider(it)
        }

        GrammarRegistry.getInstance().loadGrammars("lang/language.json")

        GDScriptLanguage(context.resources).also {
            gdscriptLanguage = it
            FileTypeManager.register(it)
        }
    }

    override fun onDispose() {
        fileResolver?.let {
            FileProviderRegistry.getInstance().removeFileProvider(it)
        }
        fileResolver = null

        gdscriptLanguage?.let {
            FileTypeManager.unregister(it)
        }
        gdscriptLanguage = null
    }

    override fun onUninstalled() {
        // No external runtime or installed toolchain needs to be removed.
    }
}