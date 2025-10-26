## Propósito

Este archivo proporciona instrucciones concisas para agentes IA que editan o revisan este repositorio Java minimalista. Céntrate en los patrones reales encontrados en el árbol de código y en preguntas que el humano debe resolver cuando algo no es detectable desde los archivos.

## Panorama rápido (qué hay en el repo)

- `dao/` — clases DAO de nivel superior: `categoriadao.java`, `productodao.java`, `usuario.java` (archivos presentes, actualmente vacíos).
- `src/main/java/com/inventary/cloud/model/` — modelos del dominio, p. ej. `categoria.java` (archivo presente, actualmente vacío).

Observación: en la copia inspeccionada no se encontraron archivos de build (`pom.xml`, `build.gradle`) ni configuración de ejecución (por ejemplo `application.properties`), por lo que las tareas de compilación/ejecución requieren confirmación humana.

## Arquitectura observada (big picture)

- Patrón: separación DAO ↔ modelos. Los DAOs viven en la carpeta raíz `dao/` y los modelos en el paquete `com.inventary.cloud.model`.
- Suposición segura: los DAOs implementan acceso a persistencia para los modelos (ej. `productodao` operando sobre `producto`/`categoria`), pero el repositorio no contiene la implementación concreta ni el framework (JPA, JDBC, MyBatis) — preguntar al mantenedor.

## Convenciones del proyecto (detectables)

- Estructura de paquetes Java convencional bajo `src/main/java/com/inventary/cloud/model`.
- Nombres de archivos en minúsculas: `categoria.java`, `productodao.java` — observa y sigue el estilo existente.
- Los DAOs están en un paquete raíz `dao/` fuera de `src/main/java` — nuevas DAOs deberían mantener esa ubicación salvo indicación.

## Qué hacer cuando edites código (guía para el agente)

1. Buscar si existe un sistema de build en el repo; si no existe, preguntar al mantenedor cuál usar (Maven/Gradle/IDE).
2. Mantener la estructura de paquetes: cualquier clase en `com.inventary.cloud.model` debe declarar el mismo package.
3. Para cambios en DAOs, mantén las firmas públicas simples y evita introducir dependencias externas nuevas sin aprobación (documenta la necesidad).
4. Añade tests sólo si el repo muestra framework de tests; si no, crea cambios mínimos y pide al humano añadir el sistema de build/test.

## Ejemplos concretos (referencias del código)

- Añadir un nuevo método de consulta en `dao/productodao.java`: coloca la firma pública, documenta la intención en un comentario y crea la correspondiente entidad en `src/main/java/com/inventary/cloud/model/` si no existe.
- Para modelar `Categoria`, edita `src/main/java/com/inventary/cloud/model/categoria.java` y asegúrate de declarar `package com.inventary.cloud.model;` encima de la clase.

## Integraciones y puntos de atención

- No se detectó configuración de DB ni propiedades de entorno. Antes de implementar acceso real a BD, solicitar la URL/credenciales y el framework elegido.
- Si se agregan dependencias (JPA, JDBC, Lombok, etc.), actualiza el sistema de build; si no hay build, documenta el cambio y pide al mantenedor crear `pom.xml` o `build.gradle`.

## Mensajes útiles para pedir al humano (cuando falten detalles)

- "¿Qué sistema de build/gestor de dependencias prefiere — Maven o Gradle?"
- "¿Qué framework de persistencia usan (JPA/Hibernate, MyBatis, JDBC puro)?"
- "¿Dónde van los tests y qué framework usan (JUnit, TestNG)?"

## Estilo de commits/PRs (breve)

- Hacer PRs pequeños y con propósito claro. Incluir en el PR notas sobre:
  - archivos tocados (DAO/model),
  - impacto esperado,
  - pasos para compilar/probar (si aplica).

## Resumen y próxima acción recomendada

1. Confirmar sistema de build y framework de persistencia con el mantenedor.
2. Si quieres, autoriza a este agente a crear un `pom.xml` base para Maven; incluiré dependencias mínimas y una tarea `mvn -DskipTests package` para validar compilación.

Si algo en estas observaciones está equivocado o incompleto, indícalo y ajustaré este archivo con ejemplos más concretos.
