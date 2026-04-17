# PokéDex - Android Portfolio Project

Una aplicación de Android moderna que consume la [PokéAPI](https://pokeapi.co/) para mostrar información detallada sobre Pokémon. Este proyecto demuestra el dominio de **Clean Architecture**, **Inyección de Dependencias** y **Gestión de Estados** en un entorno profesional.

---

## 📱 Capturas de Pantalla
| Lista de Pokémon | Detalle del Pokémon |
|---|---|
| ![Lista](screenshots/lista.png) | ![Detalle](screenshots/detalle.png) |

---

## 🛠 Stack Tecnológico & Librerías
* **Lenguaje:** [Kotlin](https://kotlinlang.org/) (Coroutines & Flow).
* **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (UI Declarativa).
* **Arquitectura:** **Clean Architecture** + **MVVM** (Model-View-ViewModel).
* **DI:** **Hilt** (Dagger) para Inyección de Dependencias.
* **Networking:** **Retrofit** + GSON.
* **Local Storage:** **Room Database** (Offline-first approach).
* **Paginación:** **Paging 3** para carga eficiente de grandes volúmenes de datos.
* **Imágenes:** **Coil** (Carga asíncrona optimizada).
* **Navegación:** Jetpack Compose Navigation.

---

## 🏗️ Arquitectura y Decisiones Técnicas
El proyecto ha sido diseñado siguiendo los principios de **SOLID** y Clean Architecture:

* **UI State Management:** Implementación de **Sealed Classes** para representar el estado de la interfaz (`Loading`, `Success`, `Error`), garantizando la consistencia de la UI.
* **Domain Layer (Use Cases):** Lógica de negocio encapsulada en casos de uso independientes (`GetPokemonDetailUseCase`), facilitando la reutilización y el testing.
* **Dependency Injection:** Configuración modular de Hilt para un desacoplamiento total de los componentes.
* **Gestión de Scopes:** Implementación de un **`DispatcherProvider`** inyectado para facilitar las pruebas unitarias de corrutinas, permitiendo el cambio de contextos (`IO`, `Main`) de forma controlada.

---

## 🚀 Características y UX
* **Paginación Infinita:** Gestión eficiente de la memoria mediante la carga bajo demanda.
* **Búsqueda Dinámica:** Filtrado en tiempo real por nombre.
* **Experiencia de Usuario (UX):** Implementación de **Shimmer Effect** (efecto esqueleto animado) durante la carga de datos.
* **Internacionalización:** Traducción automática de tipos, habilidades y descripciones al español mediante consumo dinámico de la API.
* **Offline Support:** Gracias a Room, el usuario puede consultar la lista de Pokémon previamente descargada sin conexión.

---

## 🔧 Instalación
1. Clonar el repositorio:
2. bash git clone https://github.com/TU_USUARIO/portafolio_pokedex.git
3. Abrir en Android Studio (Ladybug o superior).
3. Ejecutar `./gradlew build` para verificar las dependencias.

   