# LitNook

Aplicación Android nativa y **local-first** para organizar tu biblioteca personal, medir hábitos de lectura y pasar tiempo con Nook.

## ¿Qué tiene de especial? 
LitNook es una aplicación que nace de una premisa simple: la búsqueda de un espacio tranquilo, personalizable y bien diseñado, sin menús y funcionalidades innecesarias, que permita gestionar tu biblioteca personal. 

Además, nuestra mascota **Nook** estará presente para acompañarte en las sesiones intensivas y celebrar cuando cumplas tus objetivos lectores. 
<p align="center">
  <img width="654" height="578" alt="nook_salute" src="https://github.com/user-attachments/assets/4be1b279-f20d-4003-b990-c2affb7f9aaa" />
</p>

---
<p align="center">
  <img src="https://github.com/user-attachments/assets/208e2213-64bd-4cc4-b200-dec9ba665604" width="250" alt="Pantalla Inicio LitNook" />
  &nbsp;&nbsp;&nbsp;&nbsp;
  <img src="https://github.com/user-attachments/assets/8bc54362-dca4-4901-9ab9-4e588bd3792c" width="250" alt="Pantalla Biblioteca LitNook" />
</p>


---
## Funcionalidades principales: 
LitNook es una aplicación que busca librarse del ruido visual de otras alternativas. Sin embargo, eso no quiere decir que carezca de funcionalidades útiles: 

Búsqueda de libros para agregarlos a tus estanterías personales vía la API de Google Books, tanto por nombre, como autor e ISBN, teniendo la posibilidad de **escanear** físicamente el ISBN de tu libro. 

También cuenta con un Alta Manual por si quieres registrar un libro demasiado de nicho. 

Cuenta con estanterías personalizadas, seguimiento de páginas, sesiones de lectura, retos y racha semanal. 

El enfoque es local y completamente privado. 
## Tecnologías y Arquitectura: 

- `Kotlin`
- `Jetpack Compose`
- `Room`
- `Retrofit`
- `CameraX + ML Kit`
- `JUnit`

Utilizamos un patrón de diseño MVVM con flujo unidireccional de datos mediante `Flow` y  `StateFlow`.


## Estructura del proyecto: 

```
app/src/main/java/com/litnook/
├── data/
│ ├── local/         # Room Database, DAOs, DataStore y BackupManager
│ └── remote/        # Google Books API, RetrofitClient, DTOs y mappers
├── domain/          # Entidades y modelos principales (Libro, Estanteria, etc.)
├── ui/
│ ├── components/    # Componentes reutilizables
│ ├── navigation/    # NavHost y rutas
│ ├── screens/       # Pantallas y ViewModels
│ └── theme/         # Paleta claro/oscuro y tipografías
├── util/            # Escáner ISBN y utilidades
```
## Autores: 
    - José Andrés Cava Torres
    - Rebeca Cerón Camps
