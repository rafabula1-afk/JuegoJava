# Blue Boy Adventure

**Blue Boy Adventure** es un juego de acción y aventura en 2D con vista cenital (*top-down*) desarrollado en **Java** utilizando **Swing** y **AWT**. El jugador encarna a un joven aventurero que debe explorar el mundo exterior, conseguir una armadura legendaria, adentrarse en una oscura mazmorra, reunir monedas para comprar la llave del jefe y derrotar al **Skeleton Lord**.

---

## 📖 Descripción y Mecánicas del Juego

* **Exploración en Múltiples Mapas:** Recorre 4 zonas conectadas:
  1. **Mundo Exterior (`worldV2`):** Punto de inicio donde un anciano guía tu aventura; incluye una cueva oscura con tesoros y *slimes*.
  2. **Cabaña (`witchHut`):** Ubicada al noreste; resguarda un cofre con la armadura legendaria **FullKnight**, indispensable para poder atacar.
  3. **Mazmorra (`dungeon`):** Ubicada al suroeste; infestada de enemigos y sumida en la oscuridad, donde habita la **Bruja** que vende la llave del jefe por **5 monedas de bronce**.
  4. **Sala del Jefe (`bossRoom`):** Tras la puerta sellada al este de la mazmorra, hogar del **Skeleton Lord** (un jefe con dos fases de combate).
* **Sistema de Combate y Defensa:**
  * **Ataque:** Se desbloquea al obtener y equipar la armadura *FullKnight*. Permite golpear enemigos y destruir proyectiles entrantes (como rocas lanzadas por *slimes*).
  * **Guardia y *Parry*:** Mantener el escudo reduce el daño recibido; bloquear en el instante exacto del impacto (*parry*) anula el daño, desequilibra al enemigo y multiplica el daño de tu siguiente golpe.
* **Inventario y Progresión:**
  * Inventario de 20 ranuras para gestionar objetos consumibles (como pociones rojas apilables) y equipamiento.
  * Recolección de monedas de bronce, corazones de vida y llaves.
* **Inteligencia Artificial:**
  * Enemigos (*Green Slime*, *Red Slime*, *Bat*, *Orc* y *Skeleton Lord*) con persecución mediante búsqueda de caminos (**A\***), patrullaje aleatorio y ataques a distancia o cuerpo a cuerpo.
* **Iluminación Dinámica y Audio:**
  * Filtro radial de oscuridad en cuevas y mazmorras centrado en el jugador, acompañado de música ambiental por zona y efectos de sonido.

---

## 🎮 Controles

| Tecla | Acción |
| :--- | :--- |
| **`W` `A` `S` `D`** | Mover al personaje / Navegar por menús e inventario |
| **`ENTER`** | Hablar con NPCs, abrir cofres/puertas, atacar (con armadura) o seleccionar opción |
| **`SPACE`** | Levantar el escudo (Guardia / *Parry*) |
| **`C`** | Abrir o cerrar la pantalla de Estado e Inventario |
| **`P`** | Pausar o reanudar la partida |
| **`ESC`** | Cerrar el inventario |
| **`G`** | Activar / desactivar modo invencible (*God Mode* - depuración) |
| **`T`** | Mostrar / ocultar tiempo de renderizado por fotograma (depuración) |

---

## 🗂️ Estructura del Proyecto

El código fuente está organizado en los siguientes paquetes:

```text
├── ai/             # Algoritmo de pathfinding A* (Node, PathFinder)
├── entity/         # Entidad base, Jugador, NPCs (OldMan, Witch) y Proyectiles
├── main/           # Bucle principal (GamePanel), colisiones, eventos, iluminación, sonido y UI
├── monster/        # Enemigos (Slimes, Bat, Orc) y jefe final (SkeletonLord)
├── object/         # Objetos interactivos, cofres, puertas, monedas, llaves y pociones
├── projectile/     # Proyectiles específicos (PROJ_Rock)
├── tile/           # Gestor de baldosas y carga de mapas (Tile, TileManager)
└── res/            # Recursos gráficos (sprites, tiles), fuentes, mapas (.txt) y sonidos (.wav)
```

---

## 🛠️ Requisitos

* **Java Development Kit (JDK):** Versión **8** o superior (se recomienda JDK 11 o JDK 17).
* No requiere librerías externas; utiliza exclusivamente la API estándar de Java (`javax.swing`, `java.awt`, `javax.sound.sampled`).

---

## ⚙️ Cómo Compilar y Ejecutar

Asegúrate de que la carpeta `res/` esté incluida dentro del *classpath* al momento de ejecutar, ya que el juego carga imágenes, mapas, fuentes y sonidos desde rutas relativas al *classpath* (`/res/...`).

### Opción 1: Desde la terminal (Linux / macOS / Windows)

Suponiendo que los paquetes (`ai`, `entity`, `main`, etc.) y la carpeta `res` se encuentran dentro de `src/` (o en la raíz del proyecto):

1. **Crear carpeta de salida y compilar todos los archivos `.java`:**
   ```bash
   mkdir -p bin
   javac -d bin ai/*.java entity/*.java main/*.java monster/*.java object/*.java projectile/*.java tile/*.java
   ```
   *(Si tus fuentes están dentro de una carpeta `src/`, ajusta las rutas a `src/ai/*.java`, etc.)*

2. **Copiar los recursos al directorio compilado:**
   * En **Linux / macOS**:
     ```bash
     cp -r res bin/
     ```
   * En **Windows (CMD)**:
     ```cmd
     xcopy /E /I res bin\res
     ```
   * En **Windows (PowerShell)**:
     ```powershell
     Copy-Item -Recurse res bin\res
     ```

3. **Ejecutar el juego:**
   ```bash
   java -cp bin main.Main
   ```

### Opción 2: Desde un IDE (Eclipse, IntelliJ IDEA, NetBeans)

1. Importa el proyecto como un proyecto Java estándar.
2. Verifica que la carpeta `res` esté marcada como **Source Folder / Resources Root** para que las rutas `/res/...` se resuelvan correctamente.
3. Ubica la clase `main.Main` y ejecútala (**Run `Main.main()`**).