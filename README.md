<p align="center">
  <img src="img/banner.jpeg" alt="Hyperion Banner" width="100%" />
</p>

<p align="center">
  <img src="img/logo.png" alt="Hyperion Logo" width="110" />
</p>

<h1 align="center">Hyperion — Modpack</h1>

<p align="center">
  Documentación oficial del modpack <strong>Hyperion</strong> para jugar en servidor con amigos: exploración espacial, automatización tecnológica, construcción de colonias, mazmorras/jefes y calidad de vida.
</p>

<p align="center">
  <a href="https://github.com/FallenAeon/hyperion/releases/latest"><strong>📥 Descargar última Release (Prism Launcher)</strong></a>
</p>

## 📋 Información técnica

- **Minecraft:** `1.20.1`
- **Mod Loader:** NeoForge `47.1.106` (compatible con mods de Forge 1.20.1)
- **Java:** `17`
- **Shaders incluidos:** `ComplementaryReimagined_r5.10.1`

---

## 📥 Instalación rápida (Prism Launcher)

1. Descarga `Hyperion-v1.0.0.zip` desde la sección de [Releases](https://github.com/FallenAeon/hyperion/releases/latest).
2. Abre **Prism Launcher** → **Añadir instancia (Add Instance)** → **Importar (Import)** y selecciona el `.zip`.
3. Recomendado: asigna **6–8 GB de RAM** en los ajustes de la instancia.
4. Inicia el juego y añade la IP del servidor en Multijugador.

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

---

## 📦 Lista de Mods

### 🚀 Tecnología, Espacio y Automatización
- **Ad Astra** (`1.15.21`) + **Ad Astra: Giselle Addon** (`6.20`) — Cohetes, exploración espacial, planetas y estaciones espaciales.
- **Mekanism** (`10.4.16.80`) + **Mekanism Generators** (`10.4.16.80`) + **Mekanism Ad Astra Ores** (`1.1.0`) — Maquinaria avanzada, energía, reactores, jetpacks y procesamiento de minerales.
- **Create** (`6.0.8`) — Ingeniería mecánica, engranajes, trenes y fábricas animadas.
- **Applied Energistics 2 (AE2)** (`15.3.6`) — Almacenamiento digital y automatización de crafteos.

### 🌍 Exploración, Biomas y Estructuras
- **Terralith** (`v2.5.4`) — Generación de mundo mejorada con decenas de biomas nuevos.
- **Alex's Caves** (`2.0.2`) — 5 biomas de cuevas gigantes con mecánicas, jefes y mobs únicos.
- **YUNG's Better Dungeons** (`4.0.4`) — Mazmorras vanilla rediseñadas.
- **YUNG's Better Mineshafts** (`4.0.4`) — Minas abandonadas mejoradas.
- **YUNG's Better Strongholds** (`4.0.3`) — Fortalezas del End ampliadas y renovadas.
- **YUNG's Better Nether Fortresses** (`2.0.6`) — Fortalezas del Nether rediseñadas.
- **YUNG's Better End Island** (`2.0.6`) — Isla principal del End mejorada.
- **Waystones** (`14.1.21`) — Obeliscos de teletransporte por el mundo.
- **Fast Travel Waypoints** (`v1.4.1`) — Sistema adicional de puntos de viaje rápido.

### ⚔️ Mobs, Jefes y Combate
- **Alex's Mobs** (`1.22.9`) — Más de 80 criaturas nuevas (reales y fantásticas).
- **L_Ender's Cataclysm** (`2.58`) — Jefes épicos, mazmorras y equipamiento de endgame.
- **Progressive Bosses** (`4.2.1`) — Escala la dificultad del Wither y del Ender Dragon.
- **Vic's Point Blank** (`2.2.0`) — Armas de fuego modernas y equipamiento táctico.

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
- **Farmer's Delight** (`1.3.4`) — Agricultura ampliada y sistema de cocina.

### 🎒 Utilidad y Calidad de Vida (QoL)
- **Sophisticated Backpacks** (`3.26.27.2293`) & **Sophisticated Storage** (`1.5.31.2279`) — Mochilas y cofres mejorables con módulos.
- **Corail Tombstone** (`9.0.10`) — Tumbas al morir (para no perder tus cosas) y sistema de magia/pergaminos.
- **Comforts** (`6.4.0`) — Sacos de dormir (sin cambiar punto de spawn) y hamacas.
- **Xaero's Minimap** (`26.6.0`) & **Xaero's World Map** (`1.47.0`) — Minimapa y mapa completo del mundo.
- **Just Enough Items (JEI)** (`15.75.0.244`) — Buscador de recetas e ítems.
- **Jade** (`11.13.4`) — Información del bloque o entidad a la que estás mirando.
- **AppleSkin** (`2.5.1`) — Muestra saturación y valores nutricionales de la comida.
- **Inventory Profiles Next** (`1.10.9`) — Ordenación y gestión avanzada de inventario.
- **Mouse Tweaks** (`2.25.1`) — Arrastrar y mover ítems cómodamente con el ratón.
- **TrashSlot** (`15.1.5`) — Papelera integrada en el inventario.
- **Polymorph** (`0.49.2`) — Permite elegir entre recetas cuando dos mods comparten el mismo crafteo.

### 🖼️ Gráficos y Rendimiento (Cliente)
- **Distant Horizons** (`3.4.1`) — Renderizado de terreno lejano (LODs) sin sacrificar FPS.
- **Embeddium** (`0.3.31`) — Optimización de rendimiento y FPS.
- **Oculus** (`1.8.0`) — Soporte para shaders (compatible con Distant Horizons y Complementary Reimagined).

---

## 🔧 Librerías y dependencias

<details>
<summary>Ver librerías y dependencias (18)</summary>

- Architectury (`9.2.14`)
- Balm (`7.3.44`)
- BlockUI (`1.0.194`)
- Botarium (`2.3.4`)
- Citadel (`2.6.3`)
- Cloth Config (`11.1.165`)
- Curios (`5.14.1`)
- GeckoLib (`4.4.9`)
- InsaneLib (`1.15.1`)
- Kotlin for Forge (`4.13.0`)
- libIPN (`4.0.2`)
- LionfishAPI (`3.0`)
- Mezz Config (`0.7.6`)
- Moonlight (`2.16.39`)
- Resourceful Config (`2.1.2`)
- Resourceful Lib (`2.1.29`)
- Sophisticated Core (`1.5.50.2543`)
- YUNG's API (`4.0.6`)

</details>

---

## 📝 Historial de versiones (Changelog)

### `v1.0.0` — 2026-12-20
- Versión inicial documentada del modpack **Hyperion** (`1.20.1` Forge `47.1.106`).
- Configuración aplicada para compatibilidad entre **Distant Horizons**, **Alex's Caves** y **Oculus / Complementary Reimagined**.
