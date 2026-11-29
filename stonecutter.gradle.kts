plugins {
    id("dev.kikugie.stonecutter")
    // Loom variants picked by loom-back-compat for each version
    id("net.fabricmc.fabric-loom-remap") version "1.19.3" apply false
    id("net.fabricmc.fabric-loom") version "1.19.3" apply false
    // Publishing, see https://plugins.gradle.org for new versions
    id("com.modrinth.minotaur") version "2.10.0" apply false
    id("net.darkhax.curseforgegradle") version "1.3.33" apply false
}

stonecutter active "26.3"

// Publish one node at a time, oldest version first, so the newest uploads end up on top
stonecutter tasks {
    order("modrinth")
    order("curseforge")
}
