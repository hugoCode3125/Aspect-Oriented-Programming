# Aspect-Oriented-Programming

Projet Maven minimal qui montre un aspect AspectJ autour de la méthode `main` d'une classe Java.

## Fonctionnalités

- Définit un pointcut sur `ma.enset.test.Application.main(..)`.
- Entoure l'exécution de `main` avec un message avant et un message après.
- Affiche `Hello World!` depuis la classe cible.
- Compile les sources et tisse l'aspect avec le plugin Maven AspectJ.
- Contient une classe `Main` vide comme point d'entrée alternatif.

## Stack technique

- Java 25
- Maven
- AspectJ 1.9.25 (`aspectjrt`)
- `aspectj-maven-plugin` 1.15.0

## Architecture

Le projet tient en deux classes actives. `FirstAspect` déclare le pointcut et l'advice `@Around`. `Application` contient la méthode interceptée. Le tissage est réalisé à la compilation par le plugin AspectJ.

```mermaid
flowchart LR
    A[Application.main] --> B[FirstAspect.aroundMain]
    B --> C[Before main]
    C --> D[pjp.proceed]
    D --> E[After main]
```

`Main` ne contient aucun traitement. Toute la démonstration passe par `Application`.

## Installation et lancement

Prérequis : JDK 25 et Maven.

```bash
mvn clean compile
```

Le `pom.xml` ne configure pas de plugin d'exécution. Pour voir la sortie, lancer la classe `ma.enset.test.Application` depuis l'IDE après compilation.

Sortie attendue :

```text
Before main
Hello World!
After main
```

## Auteur

Hugues Ouedraogo, élève-ingénieur ENSET Mohammedia
