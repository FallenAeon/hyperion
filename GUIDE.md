<p align="center">
  <img src="img/banner.jpeg" alt="Hyperion Banner" width="100%" />
</p>

<h1 align="center">📖 Guía para empezar — Hyperion v1.2.2</h1>

<p align="center">
  Todo lo que necesitas saber en tus primeros minutos en el servidor, los controles de Calidad de Vida y los **5 Roadmaps de progresión** con checklists paso a paso.
</p>

<p align="center">
  <a href="README.md"><strong>📦 Volver al README y lista de mods</strong></a> ·
  <a href="https://github.com/FallenAeon/hyperion/releases/latest"><strong>📥 Descargar última Release</strong></a>
</p>

---

## 1. 🚀 Primeros 10 minutos: skins, controles y mundo

### 🎨 Cambiar tu skin dentro del juego (**Skin Restorer**)
Si juegas con cuenta no premium o quieres cambiar de aspecto, escribe en el chat:
- `/skin set mojang <nick_premium>` — Copia la skin de cualquier cuenta oficial de Minecraft.
- `/skin set web classic "<url_png>"` — Carga una skin desde una URL directa `.png` (usa `slim` para brazos finos).
- `/skin clear` — Vuelve a tu skin por defecto.

---

### 🎒 Controles y Calidad de Vida (QoL) que usarás todo el rato

| Qué quieres hacer | Cómo se hace | Mod |
| :--- | :--- | :--- |
| **Talar un árbol entero** | De pie (sin `Shift`) + **hacha** *(las hojas caen solas)* | **FallingTree** + **Rapid Leaf Decay** |
| **Minar una mena entera** | **Agachado (`Shift`)** + **pico** | **Ore Excavation** |
| **Ordenar inventario o cofre** | Pon el cursor encima y pulsa **clic central (ruedecita)** | **Inventory Sorter** |
| **Mover cofres llenos o mobs** | `Shift + clic derecho` con las **manos vacías** | **Carry On** |
| **Cosechar y replantar rápido** | **Clic derecho** sobre cualquier cultivo maduro | **Harvest with Ease** |
| **Ver crafteos, alturas `Y`, drops, efectos y cría** | En **JEI**, pulsa **`R`** (recetas / *World Gen*) o **`U`** (usos) | **JEI** + **JER** + **JEED** + **JEB** |
| **Ver qué hace un encantamiento** | Pasa el ratón por encima de un libro o ítem encantado | **Enchantment Descriptions** |
| **Hacer zoom** | Mantén la tecla de zoom *(configurable en Controles)* | **Zume** |
| **Elegir entre recetas repetidas** | Pulsa el icono de flechas sobre la mesa de crafteo | **Polymorph** |
| **Dormir sin perder tu spawn** | Usa un **Saco de dormir** al viajar | **Comforts** |
| **Proteger chunks y crear equipo** | Abre el mapa (`M`) → botones de **Party / Claims** | **Open Parties and Claims** |
| **Fotos y música en grupo** | Cámara + rollos de película / instrumentos `.mid` | **Exposure** + **Immersive Melodies** |
| **Emotes y bailes** | Pulsa **`V`** para abrir la rueda de emotes | **Emotecraft** |
| **Hacer ping a bloques o enemigos** | Pulsa **Botón lateral del ratón (`Mouse 4`)** | **Ping Wheel** |
| **Caballos con razas y vínculo** | Inspecciona con montura mejorada y consulta el *Stable Handbook* | **Icy's Better Horses** |
| **Revivir compañeros caídos** | Mantén clic derecho sobre un compañero desangrándose | **PlayerRevive** |

> [!TIP]
> **Multijugador sin dramas:**
> - **Cofres de estructuras (Lootr):** Cada jugador ve y recoge **su propio botín** individual.
> - **Si mueres (Corail Tombstone):** Tus objetos quedan en una **tumba** con una llave que apunta hacia ella.
> - **Shaders:** Usa `ComplementaryReimagined_r5.10.1` o `MakeUp-UltraFast-9.6b` (ligero). **No pulses `K`** en caliente para apagar/encender shaders.

### ✅ Checklist de tu Primera Hora
- [ ] Ponerse skin con `/skin set mojang <nick>` *(si usas cuenta no premium)*.
- [ ] *(Si ya habías entrado en una versión anterior)* Abrir **Opciones → Controles → Asignación de teclas → Restablecer todas (`Reset Keys`)** una vez para aplicar los controles estándar sin perder tus ajustes gráficos/audio.
- [ ] Abrir el mapa (`M`), crear o unirte a una **Party** y claimear los chunks de tu base.
- [ ] Craftear una mochila (**Sophisticated Backpacks**, tecla `B`) y añadirle mejoras iniciales.
- [ ] Colocar y nombrar una **Waystone** en tu base principal.
- [ ] Craftear **Nature's Compass** / **Explorer's Compass** cuando quieras buscar biomas o estructuras.

---

## 2. 🗺️ Roadmaps de Progresión (elige o combina rutas)

No hay límites de jugadores por ruta: cada persona puede centrarse en un roadmap o mezclar varios a su ritmo. Todos incluyen **checkboxes paso a paso** y se conectan entre sí:

| Roadmap | Enfoque principal | Guía con checklist |
| :--- | :--- | :--- |
| **⚙️ Ingeniería Mecánica y Trenes** | *Create + Crafts & Additions + Steam 'n' Rails + Functional Storage* | **[Abrir Roadmap →](docs/roadmaps/create-trenes.md)** |
| **⚡ Alta Tecnología, Energía y Espacio** | *Mekanism + AE2 + Applied Mekanistics + Ad Astra (planetas)* | **[Abrir Roadmap →](docs/roadmaps/energia-espacio.md)** |
| **🏘️ Colonia, Cocina y Arquitectura** | *MineColonies + Delight + Chipped + Macaw's + Exposure/Música* | **[Abrir Roadmap →](docs/roadmaps/colonia-arquitectura.md)** |
| **🧭 Exploración, Biomas y Cuevas** | *Terralith + Waystones + Artifacts + 6 Cuevas de Alex's + Mobs* | **[Abrir Roadmap →](docs/roadmaps/exploracion-cuevas.md)** |
| **⚔️ Mazmorras, Arsenal y Jefes** | *Point Blank + Dungeons Arise + YUNG's + 7 Jefes de Cataclysm* | **[Abrir Roadmap →](docs/roadmaps/mazmorras-jefes.md)** |

### 🔗 Mapa de convergencia entre rutas

```mermaid
flowchart LR
    Cre["⚙️ Create y Trenes"]
    Ene["⚡ Energía, AE2 y Espacio"]
    Col["🏘️ Colonia y Arquitectura"]
    Exp["🧭 Exploración y Cuevas"]
    Jef["⚔️ Mazmorras y Jefes"]

    Cre -- "Cajones y motores FE/SU" --> Ene
    Cre -- "Vías de tren y suministros" --> Col
    Ene -- "Jetpacks y MekaSuit" --> Jef
    Col -- "Comida con buffs" --> Exp
    Col -- "Banquetes y museo Exposure" --> Jef
    Exp -- "Minerales raros y uranio" --> Ene
    Exp -- "Waystones y reliquias" --> Jef
```

---

## 3. 💡 Consejos rápidos de servidor
- **Estructuras nuevas (`v1.2.0`):** Los primeros **3000 bloques** alrededor del spawn ya estaban pregenerados, así que las nuevas mazmorras de *When Dungeons Arise*, *Towns and Towers* y *Structory* aparecerán **a partir de ±3000 bloques**.
- **Waystones compartidas:** Poned nombres claros (`Base`, `Colonia`, `Fábrica`, `Portal End`) al activar obeliscos.
- **Mapa y Waypoints:** Pulsa **`M`** para el mapa completo (*Xaero's World Map*) y **`N`** para crear un nuevo waypoint (`B` abre tu mochila, `P` abre Party/Claims y `Z` hace zoom).
