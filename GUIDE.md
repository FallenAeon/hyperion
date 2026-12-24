<p align="center">
  <img src="img/banner.jpeg" alt="Hyperion Banner" width="100%" />
</p>

<h1 align="center">📖 Guía para empezar — Hyperion v1.1.0</h1>

<p align="center">
  Todo lo que necesitas saber en tus primeros 10 minutos en el servidor, las novedades de Calidad de Vida y los caminos de progresión que puedes seguir (solo o repartiéndoos roles en grupo).
</p>

<p align="center">
  <a href="README.md"><strong>📦 Volver al README y lista de mods</strong></a> ·
  <a href="https://github.com/FallenAeon/hyperion/releases/latest"><strong>📥 Descargar última Release</strong></a>
</p>

---

## 1. 🚀 Primeros 10 minutos: lo nuevo, skins y controles

### 🎨 Cambiar tu skin dentro del juego (**Skin Restorer**)
Si juegas con cuenta no premium o simplemente quieres cambiar de aspecto sin reiniciar, escribe cualquiera de estos comandos en el chat:
- `/skin set mojang <nick_premium>` — Copia la skin de cualquier cuenta oficial de Minecraft.
- `/skin set web classic "<url_png>"` — Carga una skin desde una URL directa `.png` (usa `slim` en lugar de `classic` para brazos finos).
- `/skin clear` — Vuelve a tu skin por defecto.

---

### 🎒 Controles y Calidad de Vida (QoL) que usarás todo el rato

| Qué quieres hacer | Cómo se hace | Mod |
| :--- | :--- | :--- |
| **Talar un árbol entero** | De pie (sin `Shift`) + **hacha** *(las hojas caen en segundos)* | **FallingTree** + **Rapid Leaf Decay** |
| **Minar una mena entera** | **Agachado (`Shift`)** + **pico** | **Ore Excavation** |
| **Ordenar inventario o cofre** | Pon el cursor encima y pulsa **clic central (ruedecita)** | **Inventory Sorter** |
| **Mover cofres llenos o mobs** | `Shift + clic derecho` con las **manos vacías** | **Carry On** |
| **Cosechar y replantar rápido** | **Clic derecho** sobre cualquier cultivo maduro | **Harvest with Ease** |
| **Ver crafteos, alturas `Y` y drops** | En **JEI**, pulsa **`R`** (recetas / pestaña *World Gen*) o **`U`** (usos) | **JEI** + **JER** |
| **Ver qué hace un encantamiento** | Pasa el ratón por encima de un libro o ítem encantado | **Enchantment Descriptions** |
| **Hacer zoom** | Mantén la tecla de zoom *(configurable en Controles)* | **Zume** |
| **Elegir entre recetas repetidas** | Pulsa el icono de flechas sobre la mesa de crafteo | **Polymorph** |
| **Dormir sin perder tu spawn** | Usa un **Saco de dormir** (Sleeping Bag) al viajar | **Comforts** |
| **Tirar basura rápido** | Arrastra el ítem a la papelera de tu inventario | **TrashSlot** |

> [!TIP]
> **Multijugador sin dramas:**
> - **Cofres de estructuras (Lootr):** Cada jugador ve y recoge **su propio botín** individual en mazmorras, minas y barcos. ¡No hace falta pelearse por el loot!
> - **Si mueres (Corail Tombstone):** Tus objetos quedan a salvo dentro de una **tumba** con una llave que te indica la dirección exacta.

---

### 🖼️ Gráficos, Shaders y Audio
- **Elige tu shader en Opciones → Gráficos → Shader Packs:**
  - `ComplementaryReimagined_r5.10.1` — Calidad estándar recomendada.
  - `MakeUp-UltraFast-9.6b` — Opción ligera para PCs con gráfica más modesta.
- **Aviso importante:** **No pulses la tecla `K`** dentro del mundo para apagar/encender shaders en caliente (provoca un fallo visual con *Distant Horizons*). Si cambias de shader, hazlo desde el menú o reinicia el juego.
- **Audio ambiental:** Escucharás viento, pájaros, grillos y eco realista en cuevas gracias a **AmbientSounds 6** y **Sound Physics Remastered**.

---

## 2. 🧭 Caminos a seguir (Elige tu rol o mezcla varios)

**Hyperion** no te obliga a seguir una línea única. Puedes centrarte en un camino o repartirlos entre amigos para que cada uno aporte algo distinto a la base común:

```mermaid
flowchart LR
    Inicio["Inicio: Supervivencia y Mochila"] --> C1["Camino 1: Ingeniero (Create -> Mekanism -> Ad Astra)"]
    Inicio --> C2["Camino 2: Explorador (Compasses -> Caves -> Cataclysm)"]
    Inicio --> C3["Camino 3: Alcalde (MineColonies -> Farmer's Delight -> Macaw's)"]
    C2 -- "Minerales raros y loot" --> C1
    C1 -- "Jetpacks y almacenamiento AE2" --> C2
    C3 -- "Comida con buffs y base segura" --> C1
    C3 -- "Comida con buffs y base segura" --> C2
```

---

### ⚙️ Camino 1 — Ingeniero y Carrera Espacial *(Tecnología)*
Ideal si te gusta automatizar granjas, montar fábricas con engranajes, energía nuclear y viajar a otros planetas.

1. **Early Game — Ingeniería mecánica (*Create*):**
   - Empieza con ruedas hidráulicas, molinos, prensas y cintas transportadoras para multiplicar recursos y automatizar cultivos.
   - Fabrica cuanto antes unas **Engineer's Goggles (Gafas de Ingeniero)** para ver las **RPM**, el **Stress (SU)** y los fluidos al mirar máquinas de *Create*.
2. **Mid Game — Energía, procesado y almacenamiento (*Mekanism* + *AE2*):**
   - Da el salto a la electricidad con **Mekanism** (duplicación/triplicación de menas, herramientas atómicas y el **Jetpack**).
   - Monta tu red de **Applied Energistics 2 (AE2)** para guardar miles de ítems en discos digitales y automatizar crafteos con un clic.
3. **Endgame — El espacio (*Ad Astra*):**
   - Construye plataformas de lanzamiento, trajes espaciales y cohetes para viajar a la **Luna**, **Marte** y montar tu propia **estación espacial**, alimentado por reactores de **Mekanism Generators**.

---

### ⚔️ Camino 2 — Explorador y Cazador de Jefes *(Aventura y Combate)*
Ideal si prefieres recorrer el mundo, saquear mazmorras, domesticar criaturas y enfrentarte a jefes épicos.

1. **Early Game — Equiparse y orientarse:**
   - Craftea una mochila de **Sophisticated Backpacks** (mejorable con imán, mesa de crafteo y filtro) y usa **Nature's Compass** (biomas de *Terralith*) y **Explorer's Compass** (estructuras de *YUNG's* y *Cataclysm*).
   - Activa todas las **Waystones** que encuentres en aldeas y zonas clave para volver al instante.
2. **Mid Game — Cuevas abisales y arsenal (*Alex's Caves* + *Vic's Point Blank*):**
   - Explora los **5 biomas de cuevas gigantes** de *Alex's Caves* (cuevas magnéticas, tóxicas, primordiales, abisales y dulces) buscando mapas en cabañas de espeleólogos.
   - Fabrica armas de fuego tácticas de **Vic's Point Blank** o arma equipo encantado de alto nivel.
3. **Endgame — Jefes épicos (*L_Ender's Cataclysm* + *Progressive Bosses*):**
   - Desafía a los jefes y mazmorras de **Cataclysm** (Ignis, Netherite Monstrosity, Leviathan, Ender Guardian...) y prepárate para un **Wither** y un **Ender Dragon** que escalan en dificultad.

---

### 🏘️ Camino 3 — Alcalde y Arquitecto *(Colonias y Decoración)*
Ideal si disfrutas construyendo una ciudad viva, organizando aldeanos y diseñando la base del grupo.

1. **Early Game — Fundar la colonia (*MineColonies*):**
   - Craftea un **Supply Camp** o **Supply Ship** para obtener el bloque de **Town Hall (Ayuntamiento)** y elige un terreno amplio.
   - Empieza construyendo la cabaña del **Builder (Constructor)**, casas y una granja/leñador para que los colonos trabajen por ti.
2. **Mid Game — Cocina y logística (*Farmer's Delight* + *MineColonies*):**
   - Prepara platos completos de **Farmer's Delight** (dan regeneración y saturación extra para todo el grupo en combate) y automatiza el restaurante/almacén de la colonia.
3. **Late Game — Arquitectura y detalles (*Macaw's*, *Cozy Home*, *Supplementaries*):**
   - Decora la ciudad y vuestras bases con tejados, puentes, ventanas, vallas, muebles acogedores, faroles y carteles de *Supplementaries*.

---

## 3. 💡 Consejos rápidos para jugar en servidor

- **Almacenamiento antes de AE2:** Usa cofres y barriles de **Sophisticated Storage** (se mejoran de madera → hierro → oro → diamante → netherita sin romperlos, y aceptan mejoras de imán o compactado).
- **Red de Waystones:** Poned nombres claros a las Waystones compartidas (ej. `Base`, `Granja XP`, `Portal End`) para no perderos al teletransportaros.
- **Minimap y Mapa Mundial:** Pulsa **`M`** para abrir el mapa de **Xaero's World Map** y **`B`** para crear waypoints rápidos (por ejemplo, en tu casa o en una veta enorme).
