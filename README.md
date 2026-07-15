# Roadmap POO en Java

Este proyecto contiene una guía interactiva de Programación Orientada a Objetos en Java usando un ejemplo práctico de una flota de vehículos.

## Contenido

- `roadmap-poo-flota.html`: roadmap completo con teoría, código, UML y autoevaluación.
- `index.html`: página de entrada para GitHub Pages.
- `flota-java/`: proyecto Java con clases separadas que pueden ejecutarse en IntelliJ IDEA o compilarse desde GitHub Actions.

## GitHub Pages

La página se publica automáticamente desde GitHub Actions al hacer push a `main` o `master`.

Una vez habilitado GitHub Pages en el repositorio, la URL será algo como:

`https://<tu-usuario>.github.io/<nombre-del-repositorio>/`

## Compilación en GitHub Actions

El workflow en `.github/workflows/deploy-pages.yml` compila el ejemplo Java y prepara la carpeta `site/` para publicar.

## Compilación local

```bash
mkdir -p flota-java/out
javac -d flota-java/out $(find flota-java/src -name '*.java')
java -cp flota-java/out SistemaFlota
```
