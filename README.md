# NumLogic Explorer

## Descripción
NumLogic Explorer es una aplicación educativa desarrollada en Java que permite a los usuarios adivinar un número secreto dentro de un rango configurable.  
El sistema fue diseñado bajo buenas prácticas de ingeniería de software, priorizando mantenibilidad, robustez y capacidad de análisis del desempeño del usuario.

---

## Arquitectura
El proyecto implementa el patrón **Modelo–Vista–Controlador (MVC)**:

- **Model**: Contiene la lógica del juego, validaciones y métricas de desempeño.
- **View**: Gestiona la interacción con el usuario mediante consola.
- **Controller**: Coordina el flujo entre la vista y el modelo.

Esta separación permite modificar la interfaz o la lógica sin afectar otras capas del sistema.

---

## Configuración de Dificultad
Los niveles de dificultad se definen mediante el archivo externo:


Esto permite ajustar los rangos sin modificar el código fuente, mejorando la mantenibilidad y escalabilidad del sistema.

---

## Analítica de Desempeño
Al finalizar cada sesión, el sistema muestra un resumen con:

- Número de intentos
- Tiempo total de juego
- Eficiencia (intentos vs rango total)

Estas métricas permiten analizar el desempeño del usuario y facilitan auditorías técnicas.

---

## Manejo de Errores
El sistema valida:
- Entrada numérica inválida (texto o caracteres especiales)
- Valores fuera del rango configurado
- Opciones incorrectas en la selección de dificultad

Las validaciones se manejan de forma controlada, evitando fallos del sistema.

---

## Pruebas
Se implementaron pruebas unitarias y de frontera utilizando **JUnit 5**, verificando:

- Validación de entrada numérica
- Incremento correcto de intentos
- Límites inferior y superior del rango
- Valores fuera del rango permitido

Todas las pruebas fueron ejecutadas exitosamente.

---

## Ejecución del Proyecto
1. Compilar el proyecto
2. Asegurar que el archivo `difficulty.properties` esté en el classpath
3. Ejecutar la clase `Main`

---

## Mantenibilidad
El código está documentado con JavaDoc y estructurado de forma modular.  
La separación por capas y la configuración externa permiten que futuros ingenieros realicen mantenimiento o extensiones de forma sencilla y segura.
