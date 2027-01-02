<p align="center">
  <img src="img/banner.jpeg" alt="Hyperion Banner" width="100%" />
</p>

<h1 align="center">Hyperion — Modpack</h1>

<p align="center">
  Documentación oficial del modpack <strong>Hyperion</strong> para jugar en servidor con amigos: exploración espacial, automatización tecnológica, construcción de colonias, mazmorras/jefes y calidad de vida.
</p>

<p align="center">
  <a href="https://github.com/FallenAeon/hyperion/releases/latest"><strong>📥 Descargar última Release (v1.2.6)</strong></a> ·
  <a href="GUIDE.md"><strong>📖 Guía para empezar (GUIDE.md)</strong></a>
</p>

## 📋 Información técnica

- **Minecraft:** `1.20.1`
- **Mod Loader:** NeoForge `47.1.106` (compatible con mods de Forge 1.20.1)
- **Java:** `17`
- **Shaders incluidos:** `ComplementaryReimagined_r5.10.1` (estándar) y `MakeUp-UltraFast-9.6b` (opción ligera para GPUs modestas)
- **Resource Packs incluidos (opcionales en `resourcepacks/`):** `Mandala's GUI - Dark mode` (`4.5`), `Icons` (`1.14`), `Enhanced Boss Bars` (`1.6`) y `Fusion Connected Glass` (`1.0.1`)

---

## 📥 Instalación rápida

> **Requisito previo:** Necesitas **Java 17** ([Eclipse Adoptium Temurin 17 LTS](https://adoptium.net/temurin/releases/?version=17)). No uses Java 21 ni Java 25 con Minecraft 1.20.1.
> **Actualizaciones automáticas:** Desde `v1.1.0`, el paquete incluye **AutoModpack**: al conectarte al servidor se descargan y actualizan los mods automáticamente, así que los jugadores nuevos solo necesitan importar el `.zip` una vez.

### En Prism Launcher *(Recomendado)*
1. Descarga `Hyperion-v1.2.6.zip` desde [Releases](https://github.com/FallenAeon/hyperion/releases/latest).
2. Abre **Prism Launcher** → **Añadir instancia** → **Importar** y selecciona el `.zip`.
3. Asigna **6–8 GB de RAM** y asegúrate de tener seleccionado **Java 17** en los ajustes de la instancia.
4. Inicia el juego y añade la IP del servidor en Multijugador (al conectar, AutoModpack mantendrá actualizados los mods automáticamente).

### En PolyMC
1. Descarga `Hyperion-v1.2.6.zip` desde [Releases](https://github.com/FallenAeon/hyperion/releases/latest) e impórtalo en **PolyMC**.
2. Si al abrir aparece una `X` roja en NeoForge: clic derecho en la instancia → **Editar instancia** → **Versión** → **Instalar NeoForge** (`47.1.106`).
3. En **Ajustes → Java**, selecciona **Java 17** (Temurin 17) y asigna **6–8 GB de RAM**.

---

## ⚙️ Notas importantes de configuración (Distant Horizons + Alex's Caves)

Para que **Distant Horizons** renderice correctamente el terreno lejano junto con **Alex's Caves** y shaders (**Oculus + Complementary Reimagined**), asegúrate de tener aplicados estos ajustes en la carpeta `config/`:

1. En `config/alexscaves-client.toml`:
   ```toml
   biome_ambient_light_coloring = false
   biome_sky_overrides = false
   biome_sky_fog_overrides = false
   ```
   *(El ajuste `biome_ambient_light_coloring = true` por defecto impide que Distant Horizons dibuje los LODs correctamente.)*

2. En `config/DistantHorizons.toml` (sección `[client.advanced.graphics.fog]`):
   ```toml
   enableDhFog = false
   ```
   *(Evita que la niebla propia de Distant Horizons se acumule sobre la niebla atmosférica del shader.)*

3. En `config/pointblank-common.toml`:
   ```toml
   pipScopesEnabled = false
   customShadersEnabled = false
   advancedIrisIntegrationEnabled = false
   ```
   *(Evita que las miras telescópicas PIP y los shaders propios de Vic's Point Blank corrompan el renderizado de Distant Horizons con Oculus activo.)*

---

## 📦 Lista de Mods

### 🚀 Tecnología, Espacio y Automatización
- **Ad Astra** (`1.15.21`) + **Ad Astra: Giselle Addon** (`6.20`) — Cohetes, exploración espacial, planetas y estaciones espaciales.
- **Mekanism** (`10.4.16.80`) + **Mekanism Generators** (`10.4.16.80`) + **Mekanism Ad Astra Ores** (`1.1.0`) — Maquinaria avanzada, energía, reactores, jetpacks y procesamiento de minerales.
- **Create** (`6.0.8`) + **Create: Crafts & Additions** (`1.3.3`) + **Create: Steam 'n' Rails** (`1.7.4`) — Ingeniería mecánica, electricidad FE, trenes y fábricas animadas.
- **Applied Energistics 2 (AE2)** (`15.3.6`) + **Applied Mekanistics** (`1.4.3`) — Almacenamiento digital de ítems y gases/químicos de *Mekanism*, y automatización de crafteos.
- **Functional Storage** (`1.2.14`) — Cajones de almacenamiento masivo con contador visual conectables a *AE2* y *Create*.

### 🌍 Exploración, Biomas y Estructuras
- **Terralith** (`v2.5.4`) — Generación de mundo mejorada con decenas de biomas nuevos.
- **Alex's Caves** (`2.0.2`) — 5 biomas de cuevas gigantes con mecánicas, jefes y mobs únicos.
- **YUNG's Better Dungeons** (`4.0.4`) — Mazmorras vanilla rediseñadas.
- **YUNG's Better Mineshafts** (`4.0.4`) — Minas abandonadas mejoradas.
- **YUNG's Better Strongholds** (`4.0.3`) — Fortalezas del End ampliadas y renovadas.
- **YUNG's Better Nether Fortresses** (`2.0.6`) — Fortalezas del Nether rediseñadas.
- **YUNG's Better End Island** (`2.0.6`) — Isla principal del End mejorada.
- **When Dungeons Arise** (`2.1.58`) + **Seven Seas** (`1.0.2`) — Mazmorras monumentales, castillos, barcos voladores y galeones.
- **Towns and Towers** (`1.12`) — Aldeas, torres y puestos integrados en biomas de *Terralith*.
- **Structory** (`1.3.5`) + **Structory: Towers** (`1.0.7`) — Ruinas, torres medievales y cabañas de paisaje.
- **Artifacts** (`9.5.20`) — Reliquias y accesorios con habilidades pasivas para *Curios*.
- **Waystones** (`14.1.21`) — Obeliscos de teletransporte por el mundo.
- **Paragliders** (`20.1.3`) — Paravela estilo Zelda para planear desde montañas y aprovechar corrientes térmicas.
- **Traveler's Titles** (`4.0.2`) *(solo cliente)* — Muestra el nombre del bioma y dimensión al entrar.

### ⚔️ Mobs, Jefes y Combate
- **Alex's Mobs** (`1.22.9`) — Más de 80 criaturas nuevas (reales y fantásticas).
- **Icy's Better Horses** (`2.1.8`) — 15 razas reales de caballos (Árabe, Andaluz, etc.), vínculo, entrenamiento, rueda de comandos, equipamiento y carros.
- **L_Ender's Cataclysm** (`3.31`) — Jefes épicos, mazmorras y equipamiento de endgame.
- **Progressive Bosses** (`4.2.1`) — Escala la dificultad del Wither y del Ender Dragon.
- **Vic's Point Blank** (`2.2.0`) — Armas de fuego modernas y equipamiento táctico.
- **Simply Swords** (`1.70.2`) — Amplio arsenal de armas cuerpo a cuerpo (katanas, lanzas, alabardas, dagas y armas únicas con habilidades) sin alterar las mecánicas base de combate.
- **YDM's Gunblades** (`1.0.1`) — Espadas-pistola (hierro, esmeralda, diamante y netherita) con 6 tipos de munición elemental y explosiva.
- **Dan's Lightsabers (Star Wars)** (`7.5`) — Forja de sables láser con empuñaduras personalizables, colores RGB libres, desvío de proyectiles y poderes de la Fuerza.

### 🏘️ Construcción, Colonias y Decoración
- **MineColonies** (`1.1.842-snapshot`) + **Structurize** (`1.0.766-snapshot`) + **Domum Ornamentum** (`1.0.285-snapshot`) — Crea y gestiona tu propia ciudad con aldeanos trabajadores.
- **Familia Macaw's** — Gran variedad de bloques decorativos y de construcción:
  - Macaw's Bridges (`3.1.2`)
  - Macaw's Doors (`1.1.5`)
  - Macaw's Fences and Walls (`1.2.1`)
  - Macaw's Furniture (`3.4.1`)
  - Macaw's Paths and Pavings (`1.1.1`)
  - Macaw's Roofs (`2.3.2`)
  - Macaw's Trapdoors (`1.1.5`)
  - Macaw's Windows (`2.4.2`)
- **Cozy Home** (`v1.1.1`) — Muebles y decoración acogedora.
- **Supplementaries** (`3.1.45`) — Bloques decorativos y utilidades que encajan con el estilo vanilla.
- **Farmer's Delight** (`1.3.4`) + **Nether's Delight** (`4.0`) + **Ocean's Delight** (`1.0.2`) — Agricultura ampliada y sistema de cocina avanzada.
- **Chipped** (`3.0.7`) — Cientos de variantes decorativas para bloques vanilla.
- **Hyperion Content** (`1.0.0`) — Bloques y recetas propias del modpack (*Bloque de Gunmetal* reversible con *Point Blank*).
- **Exposure** (`1.9.24`) — Cámaras de fotos in-game para revelar y colgar en marcos.
- **Immersive Melodies** (`0.8.6`) — Instrumentos musicales para tocar juntos en el juego.
- **Etched** (`3.0.4`) — Tocadiscos, radios, álbumes y discos personalizables para escuchar música juntos en el servidor.

### 🎒 Utilidad y Calidad de Vida (QoL)
- **Sophisticated Backpacks** (`3.26.27.2293`) & **Sophisticated Storage** (`1.5.31.2279`) — Mochilas y cofres mejorables con módulos.
- **Corail Tombstone** (`9.0.10`) — Tumbas al morir (para no perder tus cosas) y sistema de magia/pergaminos.
- **PlayerRevive** (`2.0.31`) — Permite revivir a compañeros caídos antes de morir (compatible con *Corail Tombstone*).
- **Emotecraft** (`2.2.7-b.build.50`) — Emotes y bailes visibles para todos los jugadores en multijugador (tecla `V`).
- **Ping Wheel** (`1.13.1`) — Marca ubicaciones, bloques o enemigos en pantalla para todo el grupo (botón lateral del ratón `Mouse 4`).
- **Comforts** (`6.4.0`) — Sacos de dormir (sin cambiar punto de spawn) y hamacas.
- **Xaero's Minimap** (`26.6.0`) & **Xaero's World Map** (`1.47.0`) — Minimapa y mapa completo del mundo.
- **Just Enough Items (JEI)** (`15.75.0.244`) — Buscador de recetas e ítems.
- **Jade** (`11.13.4`) — Información del bloque o entidad a la que estás mirando.
- **AppleSkin** (`2.5.1`) — Muestra saturación y valores nutricionales de la comida.
- **Inventory Sorter (Configurable)** (`23.1.9`) — Ordena el inventario o cofre que estás mirando con clic central (ruedecita del ratón).
- **Mouse Tweaks** (`2.25.1`) — Arrastrar y mover ítems cómodamente con el ratón.
- **TrashSlot** (`15.1.5`) — Papelera integrada en el inventario.
- **AutoModpack** (`4.0.7`) — Sincronización automática de mods y configs desde el servidor.
- **Lootr** (`0.7.35.94`) — Cofres de estructuras con loot individual para cada jugador.
- **Controlling** (`12.0.2`) — Buscador de teclas en el menú de controles.
- **Carry On** (`2.1.2.7`) — Mover cofres llenos o mobs con `Shift + clic derecho`.
- **Nature's Compass** (`1.12.0`) & **Explorer's Compass** (`1.4.0`) — Brújulas para localizar biomas y estructuras.
- **Crafting Tweaks** (`18.2.9`) — Botones rápidos para rotar, balancear y vaciar la mesa de crafteo.
- **Polymorph** (`0.49.2`) — Permite elegir entre recetas cuando dos mods comparten el mismo crafteo.
- **FallingTree** (`4.3.6`) — Tala árboles enteros al cortar un tronco.
- **Ore Excavation** (`1.13.170`) — Mina venas enteras de minerales manteniendo una tecla.
- **Rapid Leaf Decay** (`2.0.3`) — Acelera la desaparición de hojas al talar árboles.
- **Harvest with Ease** (`9.4.0`) — Cosecha y replanta cultivos con clic derecho.
- **Easy Anvils** (`8.0.2`) — Elimina el límite de *"Too Expensive!"* en el yunque, evita la penalización exponencial al reparar/renombrar y permite reparar yunques con bloques de hierro.
- **Disenchantment Edit Table** (`1.1.2`) — Mesa para extraer encantamientos individuales de un objeto (p. ej. sacar solo *Reparación* manteniendo el resto intactos).
- **Jade Addons** (`5.5.1`) — Amplía *Jade* con información para *Create*, *Mekanism*, *AE2* y *Lootr*.
- **Just Enough Resources (JER)** (`1.4.0.247`) *(solo cliente)* — Muestra alturas de generación de menas y drops en *JEI*.
- **Just Enough Effect Descriptions (JEED)** (`2.2.6`) *(solo cliente)* — Muestra en *JEI* la descripción y origen de efectos de pociones y comidas.
- **Just Enough Breeding (JEB)** (`2.5.0`) — Muestra en *JEI* con qué se alimenta, cría y domestica cada criatura.
- **Enchantment Descriptions** (`17.1.21`) *(solo cliente)* — Añade la descripción de cada encantamiento en su tooltip.
- **Chat Heads** (`0.15.7`) *(solo cliente)* — Muestra la cabeza de cada jugador junto a sus mensajes en el chat.
- **Pickup Notifier** (`8.0.0`) *(solo cliente)* — Muestra discretamente qué ítems y en qué cantidad acabas de recoger.
- **NetherPortalFix** (`13.0.1`) *(solo servidor)* — Evita que al volver del Nether salgas por el portal de otro jugador.
- **Zume** (`1.2.2`) *(solo cliente)* — Zoom suave estilo OptiFine configurable con tecla.
- **Skin Restorer** (`2.11.1+1.20-forge`) *(solo servidor)* — Permite cambiar la skin dentro del juego con `/skin set mojang <nick>` o `/skin set web ...` (ideal para clientes no premium).
- **Open Parties and Claims** (`0.34.1`) — Equipos, protección de chunks y *chunk loading* integrado con *Xaero's World Map*.
- **Spark** (`1.10.53`) *(solo servidor)* — Perfilador de rendimiento y TPS del servidor.
- **NerveLink** (`1.0.0`) *(solo servidor)* — Avisos automáticos por webhook de Discord al arrancar y detener/reiniciar el servidor.
- **Cosmetic Armor Reworked** (`1.20.1-v1a`) — Botón junto a cada pieza de armadura para ocultarla cosméticamente o equipar otra encima.
- **Hyperion Server Fixes** (`1.0.0`) *(solo servidor)* — Parches de balance solo-servidor (*Force Grab* en monturas/agarre mutuo y guantes de *Artifacts* con *Point Blank*).
- **Torchmaster** (`20.1.9`) — Mega Antorcha para bloquear el spawn de mobs hostiles en un radio grande alrededor de bases y colonias.
- **Open Loader** (`19.0.5`) *(solo cliente)* — Activa automáticamente los packs de recursos de interfaz para todos los jugadores.
- **Default Options** (`18.0.5`) *(solo cliente)* — Aplica controles estándar sin choques de teclas al iniciar.

### 🖼️ Gráficos, Audio y Rendimiento
- **Distant Horizons** (`3.5.0`) — Renderizado de terreno lejano (LODs) sin sacrificar FPS.
- **Embeddium** (`0.3.31`) — Optimización de rendimiento y FPS.
- **Oculus** (`1.8.0`) — Soporte para shaders (compatible con Distant Horizons y Complementary Reimagined).
- **FerriteCore** (`6.0.1`) — Reducción de consumo de RAM.
- **ModernFix** (`5.28.14`) — Arranque más rápido y optimización general de memoria.
- **Entity Culling** (`1.12.3`) *(solo cliente)* — Oculta entidades detrás de paredes para ganar FPS.
- **Clumps** (`12.0.0.4`) — Agrupa orbes de experiencia para evitar lag.
- **FastWorkbench** (`8.0.4`) & **FastFurnace** (`8.0.2`) — Reducen lag al craftear y fundir en masa.
- **Radium Reforged** (`0.12.4`) *(solo servidor)* — Optimiza física, carga de chunks y ticks del servidor (port de *Lithium*).
- **AI Improvements** (`0.5.2`) *(solo servidor)* — Reduce el uso de CPU de la IA de mobs en el servidor.
- **ServerCore** (`1.5.2`) *(solo servidor)* — Ajustes finos de TPS y activación de entidades en el servidor.
- **AmbientSounds 6** (`6.4.1`) *(solo cliente)* — Sonido ambiental dinámico según el bioma, clima y cuevas.
- **Sound Physics Remastered** (`1.5.1`) *(solo cliente)* — Eco y reverberación realista en cuevas y estructuras.
- **Seamless Loading Screen** (`2.0.3+1.20.1`) *(solo cliente)* — Transición suave usando una captura de tu última ubicación al entrar al mundo o servidor.
- **Fusion (Connected Textures)** (`1.3.20`) *(solo cliente)* — Soporte de texturas conectadas para cristales vanilla junto con *Fusion Connected Glass*.

---

## 🔧 Librerías y dependencias

<details>
<summary>Ver librerías y dependencias (30)</summary>

- Architectury (`9.2.14`)
- Athena (`3.1.2`)
- Balm (`7.3.44`)
- BlockUI (`1.0.194`)
- Bookshelf (`20.2.15`) *(solo cliente)*
- Botarium (`2.3.4`)
- Citadel (`2.6.3`)
- Cloth Config (`11.1.165`)
- Cobweb (`1.0.1`)
- CreativeCore (`2.12.44`)
- Cristel Lib (`1.1.6`)
- Curios (`5.14.1`)
- Fzzy Config (`0.7.7`)
- GeckoLib (`4.8.6`)
- InsaneLib (`1.15.1`)
- Kotlin for Forge (`4.13.0`)
- LionfishAPI (`3.0`)
- Mezz Config (`0.7.6`)
- Moonlight (`2.16.39`)
- Patchouli (`1.20.1-85`)
- Placebo (`8.6.3`)
- playerAnimator (`1.0.2-rc1`)
- Puzzles Lib (`8.1.36`)
- Resourceful Config (`2.1.2`)
- Resourceful Lib (`2.1.29`)
- Searchables (`1.0.3`)
- Simply Tooltips (`0.1.5`) *(solo cliente)*
- Sophisticated Core (`1.5.50.2543`)
- Titanium (`3.8.37`)
- YUNG's API (`4.0.6`)

</details>

---

## 📝 Historial de versiones (Changelog)

### `v1.2.6` — 2027-01-02
- **Bases y Construcción:** añadido **Torchmaster** (`20.1.9`, Mega Antorcha anti-spawn) y **Hyperion Content** (`1.0.0`) con el **Bloque de Gunmetal** (`9× gunmetal_ingot ↔ 1× gunmetal_block` con textura metálica oscura).
- **Balance de *Paragliders*:** limitado a un máximo de **+5 corazones extra** (`maxHeartContainers = 5`, máx. 15 corazones en total), desactivados los *Spirit Orbs* en spawners (`spawnerSpiritOrbDrops = 0`) y los *Heart Containers* en raids (`raidGivesVessel = false`).

### `v1.2.5` — 2027-01-02
- **Cosmética y Social:** añadidos **Cosmetic Armor Reworked** (`1.20.1-v1a`) para ocultar piezas de armadura cosméticamente desde el inventario, **Etched** (`3.0.4`) con tocadiscos y discos personalizables, y **Paragliders** (`20.1.3`) para planear desde alturas.
- **Balance y Fixes (`hyperionfixes 1.0.0`, *solo servidor*):**
  - Bloqueado *Force Grab* (*Dan's Lightsabers*) cuando vas montado, sobre entidades con jinete o entre dos jugadores que canalizan a la vez.
  - Evitado que *Fire Gauntlet* y artefactos cuerpo a cuerpo de *Artifacts* se activen con disparos de *Vic's Point Blank*.

### `v1.2.4` — 2026-12-30
- **Encantamientos y QoL:** añadido **Disenchantment Edit Table** (`1.1.2`) para extraer encantamientos individuales sin perder el resto.
- **Fix visual (Sables láser + Complementary):** corregida la interpolación de color por vértice (`glColor` sin `flat` en `shaders/program/gbuffers_textured.glsl` dentro de `ComplementaryReimagined_r5.10.1.zip`), eliminando los cortes triangulares en la luz RGB proyectada por **Dan's Lightsabers** (`7.5`).
- **Servidor y Discord:** añadido **NerveLink** (`1.0.0`, *solo servidor*) para anunciar automáticamente en Discord los arranques y reinicios del servidor, junto con el workflow de Releases (`discord-release.yml`).
- **Incluido en el `.zip` base:** incorpora de serie los ajustes aplicados el `2026-12-29` (**Fusion** `1.3.20` + **Fusion Connected Glass** `1.0.1`, **Ore Excavation** con tecla `Alt` izquierdo y chat global de **PlayerRevive**).

### `v1.2.3` — 2026-12-28
- **Combate y Espacio:** añadidos **Simply Swords** (`1.70.2`, con **Fzzy Config** `0.7.7` y **Simply Tooltips** `0.1.5` solo cliente), **YDM's Gunblades** (`1.0.1`) y **Dan's Lightsabers (Star Wars)** (`7.5`).
- **Calidad de Vida:** añadido **Easy Anvils** (`8.0.2`, moviendo **Puzzles Lib** `8.1.36` a `/mods/` de servidor + cliente) y aplicada la gamerule `playersSleepingPercentage 50`.
- **Servidor:** aplicadas optimizaciones de `server.properties` y `DistantHorizons.toml`.
- **Gráficos y Calidad de Vida (`2026-12-29`):** añadido **Fusion (Connected Textures)** (`1.3.20`, solo cliente) + resource pack **Fusion Connected Glass** (`1.0.1`) auto-activado vía *Open Loader* para cristales conectados; cambiado **Ore Excavation** a `Mode = 0` (tecla configurable en lugar de `Shift`, por defecto `Alt` izquierdo) y activado el chat global de **PlayerRevive** (`bleedingMessageTrackingOnly = false`).

### `v1.2.2` — 2026-12-26
- **Monturas, Supervivencia y Social:** añadidos **Icy's Better Horses** (`2.1.8`, con **Patchouli** `1.20.1-85` y **GeckoLib** actualizado a `4.8.6`), **PlayerRevive** (`2.0.31`), **Emotecraft** (`2.2.7-b.build.50`, con **playerAnimator** `1.0.2-rc1`) y **Ping Wheel** (`1.13.1`).
- **AutoModpack y Controles:** movido **CreativeCore** (`2.12.44`) a `mods/` de servidor + cliente para dar soporte a *PlayerRevive*, preasignada la rueda de emotes de *Emotecraft* a **`V`** (evitando choque con `B` de *Sophisticated Backpacks*) y el ping de *Ping Wheel* a **`Mouse 4`** en `defaultoptions/keybindings.txt`.

### `v1.2.1` — 2026-12-25
- **QoL e Inmersión:** añadidos **Traveler's Titles** (`4.0.2`), **Just Enough Effect Descriptions (JEED)** (`2.2.6`), **Chat Heads** (`0.15.7`) y **Pickup Notifier** (`8.0.0`, con **Puzzles Lib** `8.1.36`) *(solo cliente)*, más **Just Enough Breeding (JEB)** (`2.5.0`).
- **Rendimiento y Estabilidad:** añadidos **FastWorkbench** (`8.0.4`) + **FastFurnace** (`8.0.2`) *(con **Placebo** `8.6.3`)*, y **Radium Reforged** (`0.12.4`), **AI Improvements** (`0.5.2`), **ServerCore** (`1.5.2`) y **NetherPortalFix** (`13.0.1`) *(solo servidor)*. Actualizado **Distant Horizons** a `3.5.0`.
- **Compatibilidad visual:** desactivadas las miras PIP y shaders propios en `pointblank-common.toml` (`pipScopesEnabled = false`, `customShadersEnabled = false`, `advancedIrisIntegrationEnabled = false`) para evitar corrupción visual con *Oculus* + *Distant Horizons*.
- **Limpieza:** eliminado **Fast Travel Waypoints** (`v1.4.1`) para dejar únicamente **Waystones** como sistema de teletransporte.

### `v1.2.0` — 2026-12-24
- **Tecnología e Integración:** añadidos **Create: Crafts & Additions** (`1.3.3`), **Create: Steam 'n' Rails** (`1.7.4` C6), **Applied Mekanistics** (`1.4.3`) y **Functional Storage** (`1.2.14`).
- **Aventura y Estructuras:** añadidos **Artifacts** (`9.5.20`), **When Dungeons Arise** (`2.1.58`) + **Seven Seas** (`1.0.2`), **Towns and Towers** (`1.12`) y **Structory** (`1.3.5`) + **Towers** (`1.0.7`).
- **Construcción, Cocina y Social:** añadidos **Chipped** (`3.0.7`), **Nether's Delight** (`4.0`), **Ocean's Delight** (`1.0.2`), **Exposure** (`1.9.24`) e **Immersive Melodies** (`0.8.6`).
- **Servidor y Administración:** añadidos **Open Parties and Claims** (`0.34.1`) y **Spark** (`1.10.53`, solo servidor).
- **Resource Packs (cliente):** añadidos **Mandala's GUI - Dark mode** (`4.5`), **Icons** (`1.14`) y **Enhanced Boss Bars** (`1.6`), auto-activados mediante **Open Loader** (`19.0.5`) junto con controles limpios vía **Default Options** (`18.0.5`).
- **Guías por Roles:** añadidas guías personalizadas en `docs/roles/` enlazadas desde `GUIDE.md` (*Ingenieros & Programa Espacial*, *Alcalde, Logística y Arquitectura* y *Exploración, Estructuras y Jefes*).

### `v1.1.0` — 2026-12-24
- Añadido **AutoModpack** (`4.0.7`) para actualización automática en clientes.
- Añadidos mods de calidad de vida: **Lootr**, **Controlling**, **Carry On**, **Nature's Compass**, **Explorer's Compass**, **Crafting Tweaks**, **FallingTree**, **Ore Excavation**, **Rapid Leaf Decay**, **Harvest with Ease**, **Jade Addons**, **Just Enough Resources (JER)**, **Enchantment Descriptions**, **Inventory Sorter (Configurable)** (en sustitución de **Inventory Profiles Next**), **Zume** y **Skin Restorer**.
- Añadidos mods de audio ambiental y transición *(solo cliente)*: **AmbientSounds 6**, **Sound Physics Remastered** y **Seamless Loading Screen**.
- Añadidos mods de rendimiento: **FerriteCore**, **ModernFix**, **Entity Culling** (cliente) y **Clumps**.
- Actualizado **L_Ender's Cataclysm** a `3.31` (fix de compatibilidad con `lionfishapi 3.0`).
- Añadido shader ligero **MakeUp - Ultra Fast** (`9.6b`) como alternativa para PCs con gráfica más modesta.

### `v1.0.0` — 2026-12-20
- Versión inicial documentada del modpack **Hyperion** (`1.20.1` Forge `47.1.106`).
- Configuración aplicada para compatibilidad entre **Distant Horizons**, **Alex's Caves** y **Oculus / Complementary Reimagined**.
