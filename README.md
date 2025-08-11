# 🚀 SpaceDefender

**SpaceDefender** es un proyecto personal hecho en **Java + NetBeans** donde defiendes la galaxia de hordas de alienígenas en un juego arcade 2D.
Minimalista, rápido y con potencial para futuras mejoras.

---

## ⚙️ Compilación y ejecución

### Desde NetBeans

1. **Click derecho** en el proyecto → *Clean and Build*
2. **Click derecho** en el proyecto → *Run*

### Desde línea de comandos

1. Abrir terminal en el directorio del proyecto
2. Ejecutar:

   ```bash
   ant clean compile jar
   java -jar build/jar/SpaceDefender.jar
   ```

### Alternativa rápida

```bash
ant run
```

*(Compila y ejecuta automáticamente)*

---

## 📂 Estructura del proyecto

```
SpaceDefender/
├── src/
│   └── spacedefender/
│       ├── Main.java              # Punto de entrada
│       ├── GameFrame.java         # Ventana principal
│       ├── MenuPanel.java         # Menú principal
│       ├── GamePanel.java         # Panel de juego
│       ├── GameOverPanel.java     # Pantalla game over
│       ├── Player.java            # Jugador
│       ├── Enemy.java             # Enemigos
│       ├── Bullet.java            # Proyectiles
│       ├── Explosion.java         # Efectos de explosión
│       ├── PowerUp.java           # Potenciadores
│       └── Star.java              # Estrellas del fondo
├── nbproject/
│   ├── project.xml
│   └── project.properties
├── build.xml
└── manifest.mf
```

---

## 🔧 Características técnicas

* **Lenguaje:** Java 11+ (retrocompatible)
* **Framework:** Swing + AWT
* **Patrón de diseño:** MVC + Observer
* **Arquitectura:** Modular, separación de responsabilidades
* **Renderizado:** 60 FPS con optimización de gráficos
* **Física:** Colisiones rectangulares
* **Audio:** Preparado para integración de sonidos
* **Compilación:** Ant build system

**Clases principales:**

* `GamePanel`: motor principal (loop de 60 FPS)
* `Player`: control y power-ups
* `Enemy`: IA con comportamientos distintos
* `Explosion`: sistema de partículas

---

## 🛠️ Solución de problemas

**Error:** `Could not find or load main class`
→ Revisar que `Main.java` esté en `src/spacedefender/`
→ Confirmar que tenga un método `main` válido

**Error:** `Build failed`
→ Revisar errores de sintaxis
→ Limpiar y recompilar: *Clean and Build*

**Error:** `Project cannot be opened`
→ Confirmar que los archivos de configuración estén completos
→ Revisar estructura de carpetas

**Rendimiento bajo:**
→ Ejecutar con Java 11+
→ Cerrar procesos que consuman CPU/GPU

---

## 🌌 Próximas expansiones

* Sistema de sonido
* Nuevos enemigos y patrones
* Jefes de nivel
* Guardado de partidas y récords
* Multijugador local
* Más armas y power-ups
* Scroll horizontal

---

**💬 Nota:** El código está comentado y sigue buenas prácticas de programación Java.
Disfruta el juego, y que los alienígenas no te pillen desprevenido. 👾
