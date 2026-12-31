# Personal Running · Especificación del producto

**Versión 1.0 de requisitos · 31 de diciembre de 2026 · Uso personal**

El objetivo es salir a correr con el Galaxy Watch 7, dejar el móvil bloqueado en el bolsillo y consultar después todo el entrenamiento en la web. En las sesiones elegidas, familiares y amigos podrán seguir la carrera desde un enlace permanente.

Los diez bloques recogen las decisiones del propietario. Las propuestas técnicas, los objetivos de rendimiento y las pruebas pendientes se identifican como tales. Esta especificación no acredita que el producto esté implementado.

## 1. Alcance y punto de partida

- Un corredor, una cuenta, exclusivamente carrera al aire libre. Los espectadores solo consultan el seguimiento habilitado.
- Samsung Galaxy Watch 7 Bluetooth de 40 mm, modelo SM-L300. El corredor siempre lleva su móvil Android. Auriculares Bluetooth conectados al móvil.
- Reutilizar el repositorio `iCristian7/PersonalRunningWeb`, la [web actual](https://personal-running-web.vercel.app/), la aplicación Android Running Sync y la integración con Samsung Health. Sin OutSystems.
- Mantener la web actual operativa y la importación de Samsung Health mientras se valida el nuevo producto. El propietario decidirá si sustituye Samsung Health tras las pruebas de campo.
- **Presupuesto de infraestructura de 0 € al mes.** Conservar el acceso a los datos originales y evitar depender de formatos cerrados.

**Punto de partida que debe comprobarse en el repositorio local.** La revisión previa identificó Next.js, React, TypeScript, Vercel y Supabase. Hay un histórico manual en JSON y sesiones privadas en `synced_workouts`. La aplicación móvil revisada usa Samsung Health Data SDK para importar resúmenes. La migración inicial limitaba el origen a `samsung_health`. Revisar las migraciones posteriores, las dependencias locales del SDK, la firma y las versiones instaladas antes de definir cambios. No dar por disponibles rutas ni muestras históricas que la fuente no suministre.

## 2. Sesión de carrera en el reloj

| Momento | Comportamiento |
|---|---|
| Menú | Carrera libre, entrenamiento programado desde la web, objetivo de distancia o tiempo y configuración. |
| Preparación | Mostrar estado de GPS y pulso. Elegir pausa automática por sesión y permitir activar el directo. Habilitar el inicio manual cuando haya posición y pulso estables. Indicar qué falta si algún sensor sigue buscando señal. |
| Carrera | Pantalla siempre encendida con métricas legibles. Deslizar verticalmente para cambiar de vista y horizontalmente para abrir controles. Usar botones físicos cuando el sistema lo permita. |
| Pausa | Permitir pausar y reanudar manualmente, además de la pausa automática si está habilitada. Distinguir tiempo transcurrido y tiempo activo. |
| Final | Con la sesión pausada, mantener «Finalizar» pulsado durante tres segundos. Soltar antes cancela la acción. Guardar y sincronizar automáticamente. |
| Resumen | Distancia, duración, ritmo medio, frecuencia cardíaca media y máxima. Permitir seleccionar las zapatillas sin condicionar el guardado. Corregir la selección o eliminar el entrenamiento más tarde desde la web. |

**Validación pendiente.** Definir y documentar criterios medibles de estabilidad de sensores y pausa automática tras las pruebas. Comprobar la legibilidad y la frecuencia de actualización en modo ambiente en el SM-L300.

## 3. Pantallas y navegación

Diseño deportivo centrado en los datos, inspirado en Garmin, con interfaz propia para pantalla circular de 40 mm.

- Vista inicial de carrera libre con **frecuencia cardíaca actual, distancia recorrida y ritmo actual** como datos principales. Cadencia en pequeño.
- Editor en la web con previsualización circular para crear, ordenar, modificar y eliminar pantallas personalizadas. Configurar distribución, métricas y colores. Sincronizar la configuración con el reloj.
- Colores dinámicos para pulso por zona, ritmo frente al objetivo, batería baja, pérdida de GPS y desconexión del móvil. Diferenciar también los estados mediante texto o iconos.
- Al completar cada kilómetro, mostrar brevemente su número, el ritmo de ese kilómetro, la frecuencia cardíaca media y la cadencia media del tramo.

## 4. Registro, precisión y recuperación

### Datos y cálculo

Configurar desde la web perfiles de precisión máxima, equilibrio, autonomía y ajustes personalizados, con los parámetros que admita el dispositivo. Separar el registro de muestras de la transmisión a espectadores.

| Grupo | Datos que conservar cuando estén disponibles |
|---|---|
| Recorrido | Coordenadas y marcas de tiempo, velocidad, distancia, ritmo, altitud, desnivel positivo y negativo. |
| Fisiología | Pulso, zonas cardíacas, calorías y datos para analizar la recuperación cuando sea posible. |
| Técnica | Pasos, cadencia, longitud de zancada y dinámica avanzada compatible, incluida oscilación vertical y contacto con el suelo. |
| Contexto | Meteorología, temperatura, viento, pausas, incidencias, fases, vueltas y procedencia de las observaciones. |

Conservar las observaciones originales disponibles con su unidad, hora, origen y calidad. Distinguir valores medidos, calculados, estimados y ausentes. Evitar convertir una ausencia en cero. Preparar la ampliación a sensores Bluetooth externos sin exigir su integración inicial.

**Propuesta para el ritmo actual.** Comparar la velocidad del reloj y un cálculo adaptativo que suavice aproximadamente 10 segundos a ritmo estable y entre 3 y 5 segundos en aceleraciones. Filtrar saltos anómalos en la visualización sin alterar las muestras originales. Elegir la variante con mejor equilibrio entre error y retardo en pruebas reales.

**Zonas cardíacas.** Elegir en la web entre límites manuales, porcentaje de FC máxima, Karvonen y umbral de lactato. Para reproducir los informes históricos, se propone guardar la configuración usada en cada sesión.

### Incidencias

- **GPS perdido.** Continuar estimando ritmo y distancia mediante pasos y movimiento cuando sea viable. Señal visual hasta recuperar GPS. Marcar los tramos estimados en mapas y estadísticas sin atribuirles coordenadas medidas.
- **Pulso ausente.** Mantener la sesión, mostrar «--» y sugerir recolocar el reloj.
- **Móvil o red desconectados.** Guardar localmente de forma continua. Reanudar las transferencias pendientes al recuperar la conexión, sin duplicar la sesión ni sus muestras.
- **Cierre inesperado.** Recuperar la sesión persistida y señalar los intervalos que no se hayan podido reconstruir.
- **Batería baja o crítica.** Avisar, activar ahorro automático en estado crítico y realizar un guardado preventivo cuando sea posible.

## 5. Planificación, series y ChatGPT

### Autoría y sincronización

ChatGPT crea y modifica los planes a petición expresa del propietario en el chat. La web permite consultarlos en vistas semanal y mensual. Se descarta el editor manual de planificación. El reloj recibe automáticamente los próximos siete días y conserva el último plan sincronizado para consultarlo sin conexión.

La integración deberá permitir que ChatGPT consulte, con autorización, histórico, muestras detalladas, planificación, cumplimiento, sensaciones, molestias, notas, zapatillas, récords, evolución y meteorología. Aplicar los cambios pedidos sin obligar al propietario a editar código o archivos ni pedir una segunda validación rutinaria. Diferenciar claramente una consulta de una solicitud de modificación.

**Pendiente de viabilidad.** Evaluar una conexión autorizada mediante API o MCP compatible con la cuenta y con el presupuesto. Verificar lectura, escritura, conservación de entrenamientos realizados y sincronización del reloj. La conversación por sí sola no acredita acceso a Supabase.

### Entrenamientos estructurados

- Rodaje suave, tirada larga, series, intervalos, fartlek, tempo, umbral, progresivos, zonas cardíacas, simulaciones de competición y combinaciones personalizadas.
- Fases por tiempo o distancia. Repeticiones de conjuntos de fases. Admitir recuperaciones entre esfuerzos sin añadir una recuperación final imprevista.
- Objetivos de ritmo con tolerancia o rango, pulsaciones por rango o zona, cadencia y velocidad. Admitir objetivos simultáneos y fases libres.
- Por objetivo, configurar desde la web canales de aviso y tiempo mínimo fuera del rango. Vibraciones diferentes por exceso o defecto, mensaje visual, indicador de posición en el rango, sonido del reloj y voz por auriculares.
- En las transiciones, cuenta atrás de cinco segundos y aviso de voz. En fases por distancia, evaluar la estimación del tiempo restante y evitar anuncios duplicados.
- Tras la sesión, comparar plan y ejecución, cumplimiento global y por fase, tiempo dentro y fuera de objetivos, gráficas de ritmo previsto y real, diferencias entre series y evolución respecto a sesiones similares. Estados completado, parcial y omitido.

## 6. Móvil y voz

Running Sync conserva la integración actual con Samsung Health. Su interfaz se limita al estado de conexión con el reloj, estado de sincronización, funciones existentes, acceso a la web y permisos necesarios. El corredor no debe manipular el móvil durante la sesión.

- Reproducir voz en español por los auriculares conectados al móvil. Configurar desde la web cada aviso de comienzo y fin de sesión, resumen por kilómetro, inicio y fin de serie, cuenta atrás, objetivos, hidratación y geles.
- Solicitar la pausa de música o pódcast. Reanudar solo si la reproducción estaba activa y se interrumpió por el aviso. Validar con aplicaciones reales y documentar incompatibilidades.
- Sincronización automática por datos móviles o wifi. En ausencia de conexión, conservar la cola local. Borrar las copias temporales únicamente tras verificar la recepción íntegra y persistente en el servidor.
- Notificar fallos de sincronización y evitar avisos rutinarios de éxito. Mantener los indicadores que exija Android para la actividad en curso.

## 7. Seguimiento en directo

Activación manual desde el reloj o la web antes de empezar. Activación automática solo en entrenamientos marcados previamente en la web. El resto de las sesiones permanece privado.

**Acceso.** Un enlace privado permanente para familia y amigos, utilizable desde el navegador sin instalar una aplicación. Cualquier persona que reciba ese enlace podrá ver los datos habilitados. El propietario prefiere mostrar el trayecto sin ocultar zonas. Mostrarle el número de espectadores conectados. Como protección adicional se propone poder invalidar el enlace si se difunde accidentalmente.

| Estado | Qué ve el espectador |
|---|---|
| Inactivo | Mensaje de inactividad sin posición, historial ni métricas anteriores. |
| En directo | Datos elegidos y hora de la última muestra disponible. Objetivo de una actualización por segundo si sensores, cobertura, batería y cuota lo permiten. |
| Pausa | Estado de pausa voluntaria diferenciado del fallo de comunicación. |
| Sin GPS | Aviso de señal perdida y distinción entre mediciones y estimaciones. |
| Sin conexión | Última posición conocida con aviso de desconexión. Recuperar el recorrido faltante al regresar la red. |
| Finalizado | Resumen visible durante una hora a partir del final de la carrera. Tras 60 minutos, regresar a inactivo y dejar de servir los datos al enlace. |

**Métricas seleccionables desde la web.** Posición GPS, trazado recorrido y pendiente, distancia recorrida y restante, tiempo transcurrido, ritmo actual y medio, pulso, zona cardíaca, cadencia, parciales por kilómetro, tiempo previsto de llegada y hora estimada de meta. Omitir predicciones sin información suficiente.

**Mapa.** Marcador con centrado automático, inicio, meta, hitos por kilómetro y estilos distintos para los tramos realizados y pendientes. Al elegir un punto del trayecto previsto, estimar la hora de paso. Si el espectador da permiso, mostrarle su propia posición localmente. En carrera libre mostrar únicamente el trazado registrado.

**Rutas.** Importar GPX desde la web, reutilizar un entrenamiento anterior, guardar favoritos y permitir incorporar desde ChatGPT recorridos de competición disponibles mediante la integración autorizada.

## 8. Plataforma web

Se puede rediseñar por completo, conservando funcionalidad y datos. Favorecer una navegación cómoda en ordenador y móvil. Las diez secciones acordadas son las siguientes.

| Sección | Contenido |
|---|---|
| Resumen | Próximo entrenamiento, kilometraje semanal, mensual y anual, evolución de ritmo y pulso, estado y kilómetros de zapatillas, cuenta atrás para la próxima competición. |
| Histórico | Vista unificada de sesiones manuales, Samsung Health y reloj propio, con origen visible. |
| Calendario y planificación | Mes y semana en modo consulta, detalle del entrenamiento y estado de cumplimiento. |
| Estadísticas y rendimiento | Evolución, comparaciones y récords. |
| Competiciones y objetivos | Calendario futuro, historial, preparación y resultados. |
| Zapatillas y equipamiento | Pares, asignaciones, desgaste y comparaciones. |
| Rutas favoritas | Biblioteca de recorridos del bloque 7. |
| Live Tracking | Enlace, activación, sesiones marcadas, campos visibles y espectadores. |
| Configuración del reloj | Pantallas, colores, perfiles de registro y alertas. |
| Perfil e integraciones | Acceso personal, zonas de pulso, conexiones, respaldo y uso de recursos. |

### Histórico y detalle de sesión

Conservar los registros originales antes de transformarlos. Detectar coincidencias entre fuentes sin sumar duplicados en los totales. Permitir al propietario elegir qué registro conservar y completar datos antiguos con información compatible de Samsung cuando esté disponible. Respetar notas, sensaciones y zapatillas al repetir una importación.

- Mapa coloreado por ritmo o pulso. Sincronizar la selección temporal entre gráficas, posición y métricas. Reproducir el recorrido con las lecturas de cada instante.
- Tabla de parciales y series, zonas cardíacas, meteorología, comparación con el plan y con otra sesión. Exportar GPX, FIT, TCX, CSV y JSON según los datos y las capacidades del formato.
- Registro manual de sensaciones, esfuerzo percibido de 1 a 10, molestias y localización corporal, zapatillas, geles, alimentación, hidratación, calidad del sueño previo, notas y fotografías o capturas.

### Rendimiento y competiciones

- Volumen semanal, mensual y anual. Ritmo por tipo de entrenamiento, pulso a igualdad de ritmo y ritmo a igualdad de pulso. Evolución de cadencia, zancada, resistencia y eficiencia aeróbica. Comparar periodos y explorar influencia de temperatura, viento y desnivel.
- FC media, mínima, máxima y evolución, tiempo y porcentaje por zona, comparación con ritmo, deriva cardíaca, recuperación tras el esfuerzo y sesiones similares. Carga, fatiga, recuperación y VO₂ máx. como estimaciones identificadas y solo con datos suficientes.
- Detectar los mejores tramos de **5, 10, 15, 21,0975 y 42,195 km**, también dentro de carreras más largas. Distinguir resultados estimados por GPS de tiempos oficiales. No atribuir parciales inexistentes a sesiones que solo contengan resúmenes.
- Competiciones futuras y realizadas, cuenta atrás, objetivos de tiempo y ritmo, predicción de marca, calculadora de paso, estrategia por kilómetros, geles e hidratación. Registrar tiempo oficial, dorsal, clasificación y fotos.

### Zapatillas

Cada par tiene marca, modelo, color, fecha de compra y primer uso, kilometraje inicial, máximo orientativo configurable, tipo de uso y estado (activas, en descanso o retiradas). Selección al finalizar desde el reloj y corrección en la web. Evitar contar dos veces kilómetros previos y sesiones importadas.

Calcular kilómetros totales, semanales y mensuales, número de sesiones, horas de uso, porcentaje orientativo de vida útil, avisos por kilometraje y previsión de renovación según volumen. Comparar rendimiento y molestias por par. El coste por kilómetro requiere un precio opcional y el seguimiento visual admite fotos de desgaste opcionales.

### Imágenes para Instagram

Exportar historias de 1080 × 1920 y publicaciones verticales de 1080 × 1350. Permitir silueta GPS o mapa completo, fotografía de fondo, distancia, duración, ritmo, récords, fecha, ubicación y métricas a elección. Plantillas prediseñadas y propias, estilos claro, oscuro, deportivo y minimalista, colores, tipografías, posición, tamaño, grosor del recorrido, logotipo y ocultación opcional de zonas antes de exportar. El corredor decide cuándo compartir la imagen.

## 9. Acceso, arquitectura y conservación

### Decisiones del propietario

- Acceso privado a toda la plataforma excepto la vista limitada del enlace de seguimiento. Inicio con Google restringido al propietario, sin altas de terceros. Sesiones persistentes en equipos de confianza y protección biométrica al abrir la app móvil, compatible con sincronización en segundo plano.
- Preservar el acceso a la cuenta actual y a sus registros al vincular Google. Verificar que se mantienen los mismos datos antes de cambiar el método de acceso.
- Conservación indefinida de las mediciones originales con compresión sin pérdida. Copia automática semanal en el Google Drive personal mediante autorización específica.
- Avisar antes de consumir la capacidad gratuita. Priorizar compresión, archivo adicional en Drive y otros servicios gratuitos compatibles. Evitar el borrado automático del histórico o activar facturación. La capacidad futura depende de las cuotas disponibles.

### Propuestas que Codex debe evaluar en el entorno real

1. Ampliar el proyecto Android actual con un módulo Wear OS en Kotlin y Compose. Evaluar Health Services para registro y Wearable Data Layer para comunicación con el móvil. Verificar identificadores de aplicación y firma antes de probar en dispositivos.
2. Mantener el backend existente cuando sea viable. Separar resúmenes consultables, muestras originales comprimidas, archivos adjuntos y estado efímero del directo. Medir almacenamiento, transferencia y mensajes por espectador antes de decidir el transporte del directo.
3. Identificar sesiones y lotes de forma estable. Verificar integridad al reintentar y garantizar que repetir una operación no duplique muestras. Registrar procedencia y unidades. Conservar hora absoluta y zona local del entrenamiento.
4. Restringir los datos en el servidor, incluidos ficheros, consultas, rutas antiguas y recursos estáticos. Comprobar que los JSON históricos dejan de ser públicos en la nueva versión. El enlace de espectadores solo ofrece los campos autorizados de la sesión compartida. Evitar incluir secretos o datos personales en pruebas, repositorio o registros de diagnóstico.
5. Versionar el formato de copia, comprobar integridad y ensayar la restauración en un entorno aislado. Distinguir copia de seguridad, transferencia pendiente y archivo principal. Informar de fallos de respaldo y de cualquier riesgo para los datos.
6. Verificar las condiciones y límites vigentes de mapas, meteorología, autenticación, Drive, alojamiento, servicios en directo y conexión con ChatGPT. Si una función no es viable a 0 €, conservar los datos, documentar el límite y buscar una alternativa gratuita sin habilitar cobros.

## 10. Identidad, entregas y validación

**Personal Running** es un nombre provisional. Centralizar nombre, logotipo y paleta para poder cambiarlos. Estilo deportivo en negro y verde lima. Toda la interfaz y la voz en español. Distancias en metros o kilómetros, ritmos en min/km y temperatura en °C.

**Forma de trabajo acordada.** Codex decide el orden de desarrollo según dependencias y trabaja de forma autónoma hasta obtener una versión funcional. Mantener la web actual operativa hasta validar la nueva. Ejecutar pruebas automáticas antes de cerrar cada fase y actualizar la documentación técnica en cada entrega. El cambio de producción y la sustitución de Samsung Health son decisiones separadas de la implementación.

**Primer recorrido funcional sugerido, sin imponer el orden de trabajo.** Iniciar en el reloj una carrera libre, registrar datos con el móvil bloqueado, interrumpir y recuperar la conexión, terminar, seleccionar zapatillas y ver en la web una única sesión privada con ruta y métricas. Comprobar también el acceso limitado de un espectador en una sesión marcada. Este recorrido no reduce el alcance de los diez bloques.

### Criterios de aceptación y evidencia

| Prueba | Verificación esperada |
|---|---|
| Regresión e importación | La web actual sigue operativa. Una segunda sincronización mantiene el histórico, los datos manuales y los totales. |
| Registro e intervalos | Probar estados, desbloqueo del inicio, pausa, pulsación de tres segundos, parciales, repeticiones, alertas, reloj sin red y planes de siete días. |
| Recuperación | Simular cierre, pérdida de Bluetooth, red, GPS y pulso. Verificar recuperación, indicación de huecos, integridad y ausencia de duplicados. |
| Acceso | Comprobar propietario, cuenta ajena, visitante anónimo y visitante con enlace. Verificar que solo se ven campos elegidos y que el resumen caduca tras una hora. |
| Datos y exportación | Probar compresión y restauración sin pérdida, recuperación de copia semanal, cálculos, formatos exportados y dimensiones de imágenes. |
| Precisión en exteriores | Comparar rutas conocidas, distancia, trazado GPS, pulso, ritmo instantáneo y medio, cadencia y desnivel con Samsung Health o una referencia independiente. Usar recorridos repetidos si las apps interfieren al grabar a la vez. |
| Autonomía real | Ensayar al menos cinco horas en el SM-L300, con pantalla siempre activa y una prueba de directo. Registrar perfil, pantalla, GPS, voz, uso del directo, batería inicial y final, interrupciones y ahorro crítico. Documentar si el objetivo no se alcanza. |
| Directo con otra persona | Medir retraso real y antigüedad de cada dato con pantalla apagada o en modo ambiente, cobertura variable y reconexión. Contrastar con la meta de un segundo. Comprobar mapa, espectadores y caducidad. |
| Uso sostenido | Probar varias semanas en rodajes, series y tiradas largas, con y sin cobertura. Registrar incidencias y comparar resultados antes de decidir si se mantiene Samsung Health. |

Las pruebas físicas requieren el reloj, el teléfono y salidas reales. Identificar por separado resultados automáticos, simulaciones, ensayos reales y comprobaciones pendientes. Documentar desviaciones y mediciones antes de fijar tolerancias de precisión. Conservar Samsung Health hasta que el propietario evalúe los resultados.
