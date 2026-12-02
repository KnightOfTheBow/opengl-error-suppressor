package extension

import org.gradle.api.file.Directory
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.provider.Provider

interface RunConfigurationExtension {
    val runsDirectory: DirectoryProperty

    fun runsDir(name: String): Provider<Directory> = runsDirectory.dir(name)
}
