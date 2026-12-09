# Exercici 1: Documentació del model

> Plantilla. Substitueix aquest contingut pel teu i afegeix els fitxers a aquesta carpeta.

## Què s'ha d'entregar en aquesta carpeta

| Fitxer | Contingut |
|---|---|
| `diagrama-classes.mmd` i `diagrama-classes.png` (o `.svg`) | Diagrama de classes de les entitats amb les relacions, les cardinalitats i el costat propietari de cada relació |
| `esquema-bd.mmd` i `esquema-bd.png` (o `.svg`) | Esquema de la base de dades que crea la teva aplicació: taules, claus primàries, claus foranes i la taula pont |
| `README.md` (aquest fitxer) | Justificació breu (entre 5 i 10 línies) |

Els diagrames es fan en format Mermaid (`.mmd`) i s'exporten a imatge, com a la carpeta `doc` del repositori d'exemple [DAM-M0486-Tema2-JavaHibernateJPAManyToMany](https://github.com/jpala4-ieti/DAM-M0486-Tema2-JavaHibernateJPAManyToMany/tree/main/doc). Es poden editar i exportar a <https://mermaid.live>.

L'esquema ha de correspondre a les taules reals: executa `com.project.sqliteutils.MainSQLite` després del `Main` per veure quines taules i columnes ha creat Hibernate.

## Diagrama de classes

<!-- ![Diagrama de classes](diagrama-classes.png) -->

## Esquema de la base de dades

<!-- ![Esquema de la BD](esquema-bd.png) -->

## Justificació

<!-- Entre 5 i 10 línies:
- Per què Llibre <-> Autor es mapeja amb @ManyToMany.
- Per què Persona <-> Exemplar es mapeja amb l'entitat Prestec.
- Quines cascades has posat a cada relació i per què.
-->
