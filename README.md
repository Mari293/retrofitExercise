# Pokédex con Retrofit

Este es un proyecto de demostración en Kotlin para Android que utiliza Retrofit para consumir la API pública de Pokémon ([PokeAPI](https://pokeapi.co/)).

## Características

- ✅ Consume la API REST de PokeAPI usando Retrofit
- ✅ Muestra una lista de Pokémon en una cuadrícula
- ✅ Carga imágenes de Pokémon con Coil
- ✅ Muestra detalles de cada Pokémon en un diálogo
- ✅ Arquitectura MVVM con ViewModel
- ✅ Kotlin Coroutines para operaciones asíncronas
- ✅ Jetpack Compose para la UI
- ✅ StateFlow para el manejo de estado

## Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal
- **Jetpack Compose**: Framework moderno para UI
- **Retrofit 2.9.0**: Cliente HTTP para Android
- **Gson**: Conversión JSON
- **OkHttp**: Logging de peticiones HTTP
- **Coil**: Carga de imágenes
- **Coroutines**: Programación asíncrona
- **StateFlow**: Manejo reactivo de estado

## Estructura del Proyecto

```
app/src/main/java/com/example/retrofitexercise/
├── data/
│   ├── api/
│   │   ├── PokeApiService.kt      # Interfaz de Retrofit
│   │   └── RetrofitClient.kt       # Configuración de Retrofit
│   ├── model/
│   │   └── Pokemon.kt              # Modelos de datos
│   └── repository/
│       └── PokemonRepository.kt    # Repositorio de datos
├── viewmodel/
│   └── PokemonViewModel.kt         # ViewModel con lógica de negocio
├── ui/
│   └── theme/                      # Tema de la aplicación
└── MainActivity.kt                 # Actividad principal con UI
```

## API Endpoints Utilizados

- `GET /pokemon?limit=50&offset=0` - Lista de Pokémon
- `GET /pokemon/{id}` - Detalles de un Pokémon por ID
- `GET /pokemon/{name}` - Detalles de un Pokémon por nombre

## Modelos de Datos

### PokemonBasic
Representa un Pokémon en la lista principal:
- `name`: Nombre del Pokémon
- `url`: URL del recurso
- `getId()`: Extrae el ID de la URL
- `getImageUrl()`: Genera la URL de la imagen

### PokemonDetail
Representa los detalles completos de un Pokémon:
- `id`: Identificador único
- `name`: Nombre
- `height`: Altura
- `weight`: Peso
- `types`: Lista de tipos
- `sprites`: Imágenes del Pokémon

## Características de Retrofit

### Configuración
```kotlin
private val retrofit = Retrofit.Builder()
    .baseUrl("https://pokeapi.co/api/v2/")
    .client(okHttpClient)
    .addConverterFactory(GsonConverterFactory.create())
    .build()
```

### Interceptor de Logging
Se incluye un interceptor de OkHttp para ver las peticiones y respuestas HTTP en Logcat:
```kotlin
private val loggingInterceptor = HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}
```

### Funciones Suspendidas
Todas las llamadas a la API son funciones suspendidas para usar con Coroutines:
```kotlin
suspend fun getPokemonList(
    @Query("limit") limit: Int = 20,
    @Query("offset") offset: Int = 0
): PokemonListResponse
```

## Funcionalidades de la UI

1. **Pantalla Principal**: Muestra una cuadrícula de Pokémon con sus imágenes y nombres
2. **Carga de Imágenes**: Usa Coil para cargar imágenes de forma eficiente
3. **Detalles**: Al hacer clic en un Pokémon, se muestra un diálogo con:
   - Imagen en alta calidad
   - Tipos del Pokémon con colores distintivos
   - Altura y peso
4. **Estados de UI**: 
   - Loading: Muestra un indicador de carga
   - Success: Muestra la lista de Pokémon
   - Error: Muestra un mensaje de error con botón de reintento

## Cómo Ejecutar

1. Clona el repositorio
2. Abre el proyecto en Android Studio
3. Espera a que Gradle sincronice las dependencias
4. Ejecuta la aplicación en un emulador o dispositivo físico
5. Asegúrate de tener conexión a Internet

## Permisos Necesarios

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

## Requisitos

- Android Studio Ladybug | 2024.2.2 o superior
- Android SDK 24 o superior
- Conexión a Internet

## Aprendizajes Clave

Este proyecto demuestra:
- Cómo configurar Retrofit en Android
- Cómo hacer llamadas HTTP asíncronas con Coroutines
- Cómo parsear respuestas JSON con Gson
- Cómo estructurar un proyecto Android con arquitectura MVVM
- Cómo manejar estados de UI con StateFlow
- Cómo crear interfaces modernas con Jetpack Compose
- Cómo cargar imágenes desde URLs con Coil

## Recursos

- [PokeAPI Documentation](https://pokeapi.co/docs/v2)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

## Licencia

Este proyecto es solo para fines educativos y de demostración.
