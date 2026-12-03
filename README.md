# U3-ejercicio34
# Gestión de Personal Docente e Investigador en Universidades

## Objetivo principal

Implementar una jerarquía de clases en Java para gestionar diferentes tipos de personal universitario mediante herencia, especialización de métodos y polimorfismo.

## Descripción

Se desarrolla una clase base `PersonalUniversitario` que contiene los atributos comunes nombre, legajo y antigüedad.

A partir de esta clase se crean las subclases `ProfesorTitular`, `Investigador` y `AyudanteCatedra`, cada una con características particulares y su propia implementación del método `calcularSalario()`.

El sistema calcula las retribuciones mensuales considerando sueldos base, adicionales por docencia, bonos por investigación, subsidios y antigüedad.

En la clase principal se utiliza un `ArrayList` de tipo `PersonalUniversitario` para almacenar diferentes empleados, calcular sus salarios y generar un reporte institucional por consola.

## Conceptos aplicados

- Herencia
- Encapsulamiento
- Constructores y uso de `super`
- Sobrescritura de métodos (`@Override`)
- Polimorfismo
- Colecciones con `ArrayList`
- Cálculos y operaciones matemáticas

- ![U3 ejercicio34](U3%20ejercicio34.png)
