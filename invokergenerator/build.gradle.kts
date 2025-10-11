plugins {
  id("justjanne.kotlin")
}

kotlin {
  compilerOptions {
    freeCompilerArgs.add("-Xnested-type-aliases")
  }
}

dependencies {
  implementation(libs.ksp)
  implementation(libs.kotlinpoet)
  implementation(project(":invokerannotations"))
}
