# 🧪 Guía de Pruebas - Retrofit API Testing

Este proyecto incluye un conjunto completo de pruebas para validar el consumo de la PokeAPI usando Retrofit.

## 📋 Tipos de Pruebas Incluidas

### 1. **Unit Tests** (Pruebas Unitarias)
Ubicación: `app/src/test/java/`

#### 🔧 `PokeApiServiceTest.kt`
- **Propósito**: Prueba la interfaz de Retrofit usando MockWebServer
- **Tecnologías**: MockWebServer, Coroutines, Truth
- **Pruebas incluidas**:
  - ✅ `getPokemonList` retorna respuesta exitosa
  - ✅ `getPokemonDetail` retorna datos correctos
  - ✅ `getPokemonDetailByName` funciona correctamente
  - ✅ Parámetros de consulta se envían correctamente

#### 📦 `PokemonRepositoryTest.kt`
- **Propósito**: Prueba la capa de repositorio con mocks
- **Tecnologías**: MockK, Coroutines Test, Truth
- **Pruebas incluidas**:
  - ✅ Repositorio retorna éxito cuando API funciona
  - ✅ Repositorio retorna fallo cuando hay error de red
  - ✅ Validación de datos de respuesta

#### 🎯 `PokemonModelTest.kt`
- **Propósito**: Prueba los modelos de datos y sus funciones
- **Tecnologías**: JUnit, Truth
- **Pruebas incluidas**:
  - ✅ Extracción de ID desde URL
  - ✅ Generación de URL de imagen
  - ✅ Manejo de valores nulos en sprites
  - ✅ Validación de estructura de datos

#### 🔄 `PokemonViewModelTest.kt`
- **Propósito**: Prueba el ViewModel y estados de UI
- **Tecnologías**: Coroutines Test, Truth
- **Pruebas incluidas**:
  - ✅ Estados iniciales correctos
  - ✅ Transiciones de estado
  - ✅ Sealed classes funcionan correctamente

### 2. **Integration Tests** (Pruebas de Integración)
Ubicación: `app/src/test/java/integration/`

#### 🌐 `PokeApiIntegrationTest.kt`
- **Propósito**: Prueba la API real de PokeAPI
- **⚠️ Requiere**: Conexión a Internet
- **Pruebas incluidas**:
  - ✅ Obtener lista de Pokémon desde API real
  - ✅ Obtener detalles de Pikachu
  - ✅ Buscar Pokémon por nombre
  - ✅ Paginación funciona correctamente
  - ✅ Sprites son accesibles
  - ✅ IDs únicos para cada Pokémon

### 3. **Instrumented Tests** (Pruebas Instrumentadas)
Ubicación: `app/src/androidTest/java/`

#### 📱 `PokemonRepositoryInstrumentedTest.kt`
- **Propósito**: Prueba el repositorio en un dispositivo Android real
- **⚠️ Requiere**: Dispositivo/Emulador Android + Internet
- **Pruebas incluidas**:
  - ✅ Repositorio funciona en Android
  - ✅ Manejo de IDs inválidos
  - ✅ Manejo de nombres inválidos
  - ✅ Paginación en dispositivo real

## 🚀 Ejecutar las Pruebas

### Opción 1: Desde Android Studio

#### Unit Tests
1. Abre Android Studio
2. Click derecho en `app/src/test/`
3. Selecciona **"Run 'Tests in 'test''"**

#### Integration Tests (Requiere Internet)
1. Click derecho en `PokeApiIntegrationTest.kt`
2. Selecciona **"Run 'PokeApiIntegrationTest'"**

#### Instrumented Tests (Requiere dispositivo)
1. Conecta un dispositivo o inicia un emulador
2. Click derecho en `app/src/androidTest/`
3. Selecciona **"Run 'Tests in 'androidTest''"**

### Opción 2: Desde Terminal

```powershell
# Configurar JAVA_HOME primero
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"

# Ejecutar TODAS las pruebas unitarias
.\gradlew test

# Ejecutar pruebas de un módulo específico
.\gradlew app:test

# Ejecutar con reporte detallado
.\gradlew test --info

# Ejecutar pruebas instrumentadas (requiere dispositivo conectado)
.\gradlew connectedAndroidTest

# Ver reporte de cobertura
.\gradlew jacocoTestReport
```

### Opción 3: Ejecutar pruebas específicas

```powershell
# Solo PokeApiServiceTest
.\gradlew test --tests PokeApiServiceTest

# Solo PokemonModelTest
.\gradlew test --tests PokemonModelTest

# Pruebas de integración
.\gradlew test --tests PokeApiIntegrationTest

# Test específico
.\gradlew test --tests "PokeApiServiceTest.getPokemonList returns successful response"
```

## 📊 Ver Reportes de Pruebas

Después de ejecutar las pruebas, los reportes HTML se generan en:

```
app/build/reports/tests/testDebugUnitTest/index.html
app/build/reports/androidTests/connected/index.html
```

Abre estos archivos en un navegador para ver:
- ✅ Tests exitosos
- ❌ Tests fallidos
- ⏱️ Tiempo de ejecución
- 📈 Estadísticas generales

## 🛠️ Dependencias de Testing

```kotlin
// Testing básico
testImplementation("junit:junit:4.13.2")

// MockWebServer - Para simular API
testImplementation("com.squareup.okhttp3:mockwebserver:4.12.0")

// Coroutines Test - Para testing asíncrono
testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")

// MockK - Para crear mocks
testImplementation("io.mockk:mockk:1.13.8")

// Truth - Para assertions más legibles
testImplementation("com.google.truth:truth:1.1.5")

// Tests instrumentados
androidTestImplementation("androidx.test.ext:junit:1.1.5")
androidTestImplementation("io.mockk:mockk-android:1.13.8")
androidTestImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.7.3")
```

## 📝 Estructura de un Test Típico

### Unit Test con MockWebServer
```kotlin
@Test
fun `test description`() = runBlocking {
    // Given (Preparación)
    val mockResponse = """{"data": "value"}"""
    mockWebServer.enqueue(MockResponse().setBody(mockResponse))
    
    // When (Ejecución)
    val response = apiService.getData()
    
    // Then (Verificación)
    assertThat(response.data).isEqualTo("value")
}
```

### Test con MockK
```kotlin
@Test
fun `test with mock`() = runTest {
    // Given
    coEvery { apiService.getData() } returns mockData
    
    // When
    val result = repository.getData()
    
    // Then
    assertThat(result.isSuccess).isTrue()
    coVerify { apiService.getData() }
}
```

## 🎯 Cobertura de Código

### Ver cobertura con JaCoCo

1. Agregar al `build.gradle.kts`:
```kotlin
plugins {
    id("jacoco")
}

jacoco {
    toolVersion = "0.8.10"
}

tasks.register<JacocoReport>("jacocoTestReport") {
    dependsOn("testDebugUnitTest")
    
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
}
```

2. Ejecutar:
```powershell
.\gradlew jacocoTestReport
```

3. Ver reporte en:
```
app/build/reports/jacoco/jacocoTestReport/html/index.html
```

## ✅ Checklist de Pruebas

- [x] **API Service Tests** - MockWebServer
- [x] **Repository Tests** - MockK
- [x] **Model Tests** - Data validation
- [x] **ViewModel Tests** - State management
- [x] **Integration Tests** - Real API calls
- [x] **Instrumented Tests** - Android device

## 🔍 Debugging Tests

### Ver logs durante tests
```kotlin
@Test
fun `test with logs`() {
    println("Debug message")
    Log.d("TAG", "Android log")
}
```

### Ejecutar con logs visibles
```powershell
.\gradlew test --info
.\gradlew test --debug
```

## 🚨 Solución de Problemas

### Error: "No tests found"
**Solución**: Sync Gradle files y rebuild
```powershell
.\gradlew clean test
```

### Error: "Connection refused" en tests de integración
**Solución**: Verifica tu conexión a Internet

### Error: "No connected devices" en tests instrumentados
**Solución**: Conecta un dispositivo o inicia un emulador

### Tests lentos
**Solución**: 
- Usa MockWebServer en lugar de API real
- Ejecuta solo los tests necesarios con `--tests`

## 📚 Recursos Adicionales

- [Retrofit Testing Guide](https://square.github.io/retrofit/)
- [MockWebServer Documentation](https://github.com/square/okhttp/tree/master/mockwebserver)
- [Coroutines Testing](https://kotlinlang.org/docs/coroutines-testing.html)
- [Android Testing Documentation](https://developer.android.com/training/testing)
- [Truth Assertions](https://truth.dev/)

## 🎓 Buenas Prácticas

1. ✅ **Nombra tests descriptivamente** - Usa backticks para nombres legibles
2. ✅ **Usa Given-When-Then** - Estructura clara en cada test
3. ✅ **Test unitario primero** - Son rápidos y no requieren Internet
4. ✅ **Mock dependencias externas** - Evita llamadas reales en unit tests
5. ✅ **Tests pequeños y enfocados** - Un concepto por test
6. ✅ **Mantén tests independientes** - No dependen unos de otros
7. ✅ **Usa Truth para assertions** - Más legible que assertEquals

## 🏆 Métricas de Calidad

### Objetivo de Cobertura
- **Modelos**: 100%
- **Repository**: >90%
- **API Service**: >85%
- **ViewModel**: >80%

---

**¡Ejecuta las pruebas regularmente para mantener la calidad del código!** 🚀
