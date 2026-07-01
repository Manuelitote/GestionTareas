# Gestión de Tareas - Room Database CRUD

### Taller de Desarrollo de Aplicaciones Móviles - UTP

Aplicación Android desarrollada como taller de la asignatura de Desarrollo de
Aplicaciones Móviles de la Universidad Tecnológica de Panamá (UTP).

---

## Integrantes

- Manuel Campos - 8-1022-1118
- Evaristo Álvarez - 8-1005-1928

## Grupo

**1SF241**

---

## Descripción

Aplicación desarrollada en **Jetpack Compose** para gestionar tareas: permite
**agregar, editar, eliminar y marcar como completadas** las tareas, con una
**fecha de entrega opcional**. Toda la información se guarda de forma local en el
dispositivo mediante **Room Database**, por lo que la aplicación funciona sin
necesidad de conexión a internet.

Las tareas se muestran automáticamente separadas en **Pendientes** y
**Completadas**, y se identifican visualmente las tareas vencidas (con fecha de
entrega pasada y aún no completadas) mediante un color de acento distinto.

---

## Arquitectura

La aplicación sigue una **arquitectura en capas** basada en el patrón
recomendado por Android para proyectos con Jetpack Compose y Room. Cada capa
tiene una responsabilidad específica y se comunica únicamente con la capa
adyacente, lo que facilita el mantenimiento y la escalabilidad del proyecto.

| Capa | Responsabilidad |
|------|-----------------|
| **Entity** | Clase `Task` que representa la tabla de la base de datos. |
| **DAO** | Interfaz `TaskDao` con los métodos para insertar, actualizar, eliminar y consultar tareas. |
| **Database** | Clase `AppDatabase`, configuración de Room y punto de acceso único mediante el patrón Singleton. |
| **Repository** | Clase `TaskRepository` que centraliza el acceso a los datos y desacopla el ViewModel de la fuente de datos. |
| **ViewModel** | Clase `TaskViewModel` que expone el estado a la interfaz y comunica la UI con el repositorio. |
| **UI (Compose)** | Pantallas `TaskListScreen` y `TaskFormScreen` construidas con componentes de Jetpack Compose. |

El flujo de datos es **unidireccional**: la interfaz solo observa el estado y
dispara eventos hacia el ViewModel, mientras que ningún componente de la UI
accede directamente a la base de datos.

```
Entity  ->  DAO  ->  Database  ->  Repository  ->  ViewModel  ->  UI
(Task)   (TaskDao) (AppDatabase) (TaskRepository) (TaskViewModel) (Compose)
```

---

## Funcionalidades CRUD

- **Crear** — Agregar una nueva tarea con título y fecha de entrega opcional.
- **Leer** — Listado reactivo de tareas con `Flow` / `StateFlow`, separado
  automáticamente en **pendientes** y **completadas**.
- **Actualizar** — Editar una tarea existente (título, fecha de entrega y estado).
- **Eliminar** — Borrar una tarea de la base de datos.
- **Marcar como completada** — Cambiar el estado de una tarea entre pendiente y
  completada mediante un checkbox.
- **Asignar fecha de entrega** — Seleccionar (o quitar) una fecha de entrega
  opcional mediante un selector de calendario de Material 3.

---

## Tecnologías

- **Kotlin**
- **Jetpack Compose**
- **Material 3**
- **Room Database**
- **ViewModel**
- **StateFlow**
- **Navigation Compose**

---

## Requisitos

- **Android Studio** (versión reciente recomendada).
- **Minimum SDK: API 24** (Android 7.0).

---

## Cómo ejecutar

1. Clona el repositorio:
   ```bash
   git clone <URL-del-repositorio>
   ```
2. Abre **Android Studio** y selecciona **Open** sobre la carpeta del proyecto.
3. Espera a que Gradle sincronice las dependencias automáticamente.
4. Conecta un dispositivo físico con **depuración USB** activada o inicia un
   **emulador** (API 24 o superior).
5. Presiona el botón **Run** (▶) para compilar e instalar la aplicación.

---

## Estructura del proyecto

```
app/src/main/java/com/taller/gestiontareas/
├── data/
│   ├── Task.kt             # Entity: define la tabla "tasks" (incluye dueDate)
│   ├── TaskDao.kt          # DAO: consultas SQL (insert, update, delete, query)
│   ├── AppDatabase.kt      # Database: configuración de Room + patrón Singleton
│   └── TaskRepository.kt   # Repository: intermediario entre el DAO y el ViewModel
├── viewmodel/
│   └── TaskViewModel.kt    # ViewModel: expone el estado (StateFlow) a la UI
├── ui/
│   ├── TaskListScreen.kt   # Pantalla de listado (pendientes / completadas)
│   ├── TaskFormScreen.kt   # Formulario para crear y editar tareas
│   └── theme/
│       ├── Color.kt        # Paleta de colores (tema morado personalizado)
│       ├── Theme.kt        # Definición del tema Material 3 de la aplicación
│       └── Type.kt         # Tipografía del tema
└── MainActivity.kt         # Actividad principal: NavHost y navegación
```
