# Guía Rápida de Ejecución

## Pasos para Ejecutar el Proyecto

### Opción 1: Usar Android Studio (Recomendado)

1. **Abrir el proyecto en Android Studio**
   - File → Open
   - Selecciona la carpeta `retrofitExercise`

2. **Sincronizar Gradle**
   - Android Studio sincronizará automáticamente
   - O haz clic en "Sync Now" en la notificación que aparece
   - O usa: File → Sync Project with Gradle Files

3. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶️) o presiona Shift+F10
   - Selecciona el dispositivo/emulador

### Opción 2: Línea de Comandos

Si tienes problemas con JAVA_HOME, configúralo primero:

```powershell
# Encuentra tu instalación de Java
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"

# Construye el proyecto
.\gradlew build

# Instala en un dispositivo conectado
.\gradlew installDebug
```

## Verificación del Entorno

### Requisitos Previos
- ✅ Android Studio Ladybug 2024.2.2 o superior
- ✅ Android SDK instalado
- ✅ Dispositivo Android (real o emulador) con Android 7.0+ (API 24+)
- ✅ Conexión a Internet (para las llamadas a la API)

### Verificar Instalación
1. Abre Android Studio
2. File → Project Structure
3. Verifica:
   - Compile SDK: 36
   - Min SDK: 24
   - Target SDK: 36

## Dependencias Principales

El proyecto usa las siguientes dependencias (ya configuradas en `build.gradle.kts`):

```kotlin
// Retrofit - Cliente HTTP
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")

// OkHttp - Logging
implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

// Coil - Carga de imágenes
implementation("io.coil-kt:coil-compose:2.5.0")

// Jetpack Compose - Ya incluido
// Kotlin Coroutines - Ya incluido con lifecycle-runtime-ktx
```

## Estructura de Archivos Creados

```
✅ gradle/libs.versions.toml          - Versiones de dependencias actualizadas
✅ app/build.gradle.kts               - Dependencias de Retrofit agregadas
✅ AndroidManifest.xml                - Permiso de Internet agregado
✅ data/model/Pokemon.kt              - Modelos de datos
✅ data/api/PokeApiService.kt         - Interfaz de Retrofit
✅ data/api/RetrofitClient.kt         - Configuración de Retrofit
✅ data/repository/PokemonRepository.kt - Repositorio
✅ viewmodel/PokemonViewModel.kt      - ViewModel con StateFlow
✅ MainActivity.kt                    - UI con Jetpack Compose
✅ README.md                          - Documentación completa
```

## Solución de Problemas

### Error: "JAVA_HOME is set to an invalid directory"
**Solución**: Usa Android Studio para ejecutar el proyecto, que tiene su propio JDK incluido.

### Error: "Unable to resolve dependency"
**Solución**: 
1. File → Invalidate Caches → Invalidate and Restart
2. Asegúrate de tener conexión a Internet
3. Verifica que `google()` y `mavenCentral()` estén en los repositorios

### Error: "No Internet Permission"
**Solución**: Ya agregado en `AndroidManifest.xml`. Si persiste, limpia y reconstruye:
```powershell
.\gradlew clean build
```

### La app se cierra al iniciar
**Solución**: Verifica Logcat en Android Studio para ver el error específico. Probablemente sea un problema de red o permisos.

## Probando la Aplicación

### Funcionalidades a Probar:

1. **Carga Inicial**
   - ✅ Debe mostrar un spinner de carga
   - ✅ Luego una cuadrícula con 50 Pokémon

2. **Lista de Pokémon**
   - ✅ Imágenes deben cargarse
   - ✅ Nombres capitalizados correctamente
   - ✅ Números de Pokémon visibles

3. **Detalles de Pokémon**
   - ✅ Click en cualquier Pokémon
   - ✅ Se abre un diálogo
   - ✅ Muestra imagen de alta calidad
   - ✅ Muestra tipos con colores
   - ✅ Muestra altura y peso

4. **Manejo de Errores**
   - ✅ Desconecta Internet y reinicia la app
   - ✅ Debe mostrar mensaje de error
   - ✅ Botón "Reintentar" debe funcionar

## Logs de Retrofit

En Logcat, filtra por "OkHttp" para ver las peticiones HTTP:
- Request URL
- Request Headers
- Response Code
- Response Body (JSON)

Ejemplo de log:
```
D/OkHttp: --> GET https://pokeapi.co/api/v2/pokemon?limit=50&offset=0
D/OkHttp: <-- 200 OK (234ms)
```

## Próximos Pasos Sugeridos

Para extender este proyecto, podrías:
- 🔄 Agregar paginación infinita
- 🔍 Implementar búsqueda de Pokémon
- 💾 Agregar caché con Room Database
- 🎨 Mejorar la UI con animaciones
- 📊 Mostrar estadísticas (HP, Attack, Defense, etc.)
- 🎮 Agregar más información (habilidades, evoluciones)
- 🌙 Implementar tema oscuro

## Enlaces Útiles

- [PokeAPI](https://pokeapi.co/)
- [Retrofit Docs](https://square.github.io/retrofit/)
- [Compose Docs](https://developer.android.com/jetpack/compose)
- [Coil Docs](https://coil-kt.github.io/coil/)

---

**¡Disfruta explorando el mundo Pokémon con Retrofit!** 🎮✨
