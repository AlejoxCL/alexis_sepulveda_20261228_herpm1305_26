# Mi viaje

Aplicación Android en Kotlin para reconocer a los conductores destacados de una empresa de transporte privado. Integra animación, audio, video, cámara y gráficos estadísticos.

Proyecto académico de la Semana 5 de **Herramientas de Programación Móvil (HERPM1305)**, Instituto Profesional IACC.

## Funcionalidades

| Ventana | Qué hace | Tecnología |
|---|---|---|
| Menú inicial | Da acceso a cada función con un botón | Intents explícitos |
| Animación | Muestra un auto en movimiento y reproduce una bocina | `AnimationDrawable`, `MediaPlayer` |
| Video | Reproduce un video del servicio, con controles | `VideoView`, `MediaController` |
| Conductores destacados | Lista seis conductores con foto, nombre y viajes | `ListView` con adaptador propio |
| Capturar foto | Toma la foto de un conductor y la guarda en el teléfono | `TakePicture`, `MediaStore` |
| Viajes del mes | Compara los viajes de cada conductor en un gráfico de barras | MPAndroidChart |

## Requisitos

- Android Studio
- Dispositivo o emulador con Android 11 (API 30) o superior
- Conexión a internet la primera vez, para descargar las dependencias

## Cómo ejecutarlo

1. Clona el repositorio:

   ```bash
   git clone https://github.com/AlejoxCL/alexis_sepulveda_20261228_herpm1305_26.git
   ```

2. Abre la carpeta en Android Studio y espera a que termine la sincronización de Gradle.
3. Elige un dispositivo y presiona **Run**.

## Estructura principal

```text
app/src/main/
├── java/com/example/alexis_sepulveda_20261228_herpm1305_26/
│   ├── MainActivity.kt          Menú inicial
│   ├── BaseActivity.kt          Barra superior y márgenes comunes
│   ├── AnimacionActivity.kt     Animación y sonido
│   ├── VideoActivity.kt         Reproductor de video
│   ├── ConductoresActivity.kt   Listado de conductores
│   ├── ConductorAdapter.kt      Filas del listado
│   ├── Conductor.kt             Datos de los conductores
│   ├── CapturaActivity.kt       Captura con la cámara
│   ├── FotosMediaStore.kt       Lectura y escritura en MediaStore
│   └── GraficoActivity.kt       Gráfico de viajes
└── res/
    ├── drawable/                Lista de fotogramas e íconos
    ├── drawable-nodpi/          Fotogramas y retratos
    ├── layout/                  Diseño de las ventanas
    └── raw/                     Video y sonido
```

## Permisos y privacidad

La app no solicita permisos. La foto la toma la aplicación de cámara del teléfono y queda en `Pictures/MiViaje`, por lo que también aparece en la galería.

Los conductores y sus cantidades de viajes son ficticios. Las ilustraciones, el video y el sonido se generaron digitalmente para este proyecto.

## Biblioteca externa

- [MPAndroidChart 3.1.0](https://github.com/PhilJay/MPAndroidChart), de Philipp Jahoda (licencia Apache 2.0)

## Autor

**Alexis Sepúlveda**, estudiante de Ingeniería en Informática, IACC
