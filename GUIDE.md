<p align="center">
  <img src="img/banner.jpeg" alt="Hyperion Banner" width="100%" />
</p>

<h1 align="center">📖 Guía para empezar — Hyperion v1.2.1</h1>

<p align="center">
  Todo lo que necesitas saber en tus primeros 10 minutos en el servidor, los controles de Calidad de Vida y las guías personalizadas por <strong>Roles</strong> para avanzar en equipo.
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

> [!TIP]
> **Multijugador sin dramas:**
> - **Cofres de estructuras (Lootr):** Cada jugador ve y recoge **su propio botín** individual.
> - **Si mueres (Corail Tombstone):** Tus objetos quedan en una **tumba** con una llave que apunta hacia ella.
> - **Shaders:** Usa `ComplementaryReimagined_r5.10.1` o `MakeUp-UltraFast-9.6b` (ligero). **No pulses `K`** en caliente para apagar/encender shaders.

---

## 2. 🎭 Elige tu Rol (y cómo convergen en equipo)

En **Hyperion** cada jugador puede centrarse en su propia guía y todos los caminos se conectan para potenciar al grupo:

| Rol | Jugadores | Enfoque principal | Guía detallada |
| :--- | :---: | :--- | :--- |
| **⚙️ Ingenieros & Programa Espacial** | 2 | *Create + Trenes → Mekanism + AE2 → Ad Astra (Luna/Marte)* | **[Abrir guía de Ingenieros →](docs/roles/ingenieros-espacio.md)** |
| **🏘️ Alcalde, Logística y Arquitectura** | 1 | *MineColonies + Cocina con buffs + Chipped/Macaw's + Fotos* | **[Abrir guía de Alcalde →](docs/roles/alcalde-arquitecto.md)** |
| **⚔️ Exploración, Estructuras y Jefes** | Todos (en grupo) | *Artifacts + Dungeons Arise + Alex's Caves + Point Blank + Cataclysm* | **[Abrir guía de Exploración →](docs/roles/explorador-jefes.md)** |

### 🔗 Mapa de convergencia entre roles

```mermaid
flowchart LR
    Ing["⚙️ 2 Ingenieros (Create -> Mekanism -> Ad Astra)"]
    Alc["🏘️ 1 Alcalde (MineColonies -> Cocina -> Arquitectura)"]
    Exp["⚔️ Grupo: Exploración y Jefes (Dungeons Arise -> Cataclysm)"]

    Ing -- "Vías de tren, energía FE y Jetpacks" --> Alc
    Ing -- "Armaduras, baterías y AE2 portátil" --> Exp
    Alc -- "Comida con buffs y base protegida" --> Ing
    Alc -- "Banquetes de raid y museo Exposure" --> Exp
    Exp -- "Minerales raros y loot espacial/tech" --> Ing
    Exp -- "Bloques raros, mobs exóticos y fotos" --> Alc
```

---

## 3. 💡 Consejos rápidos de servidor
- **Estructuras nuevas (`v1.2.0`):** Los primeros **3000 bloques** alrededor del spawn ya estaban pregenerados, así que las nuevas mazmorras de *When Dungeons Arise*, *Towns and Towers* y *Structory* aparecerán **a partir de ±3000 bloques**.
- **Waystones compartidas:** Poned nombres claros (`Base`, `Colonia`, `Fábrica`, `Portal End`) al activar obeliscos.
- **Mapa y Waypoints:** Pulsa **`M`** para el mapa completo (*Xaero's World Map*) y **`N`** para crear un nuevo waypoint (`B` abre tu mochila, `P` abre Party/Claims y `Z` hace zoom).
