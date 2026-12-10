# Lectura 1.0 (QA y Release)

1. En Android Studio crea un proyecto **Empty Views Activity** (Kotlin, Groovy DSL, paquete `com.example.lectura`).
2. Copia en él estos archivos respetando las rutas.
3. Pega los fragmentos de `fragmentos-build.gradle.txt` en `app/build.gradle`.
4. Copia `keystore.properties.example` como `keystore.properties`, pon tu contraseña y genera la llave con `keytool` en `app/`.
5. Ejecuta `./gradlew test assembleRelease`.
