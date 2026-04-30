# Regla de implementación

Para todas las nuevas implementaciones de este proyecto, la tecnología base será **Java**.

## Lineamiento obligatorio

Solo se permitirá **programación funcional** en el código nuevo.

## Criterios de desarrollo

- Usar operaciones funcionales y declarativas siempre que sea posible.
- Priorizar el uso de `Map` para modelar asociaciones, búsquedas y transformaciones de datos.
- Favorecer expresiones con `stream()`, `filter()`, `map()`, `reduce()`, `forEach()` y colectores cuando aplique.
- Evitar nuevas implementaciones con lógica imperativa innecesaria.
- Diseñar el código para que sea claro, composable y fácil de mantener.

## Restricción

Cualquier nueva funcionalidad deberá construirse siguiendo este enfoque funcional en Java; no se deben introducir implementaciones nuevas basadas en estilos ajenos a este lineamiento, salvo que exista una excepción técnica documentada.
