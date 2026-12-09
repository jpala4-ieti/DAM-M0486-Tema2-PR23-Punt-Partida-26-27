# Punt de partida PR2.3 Hibernate (Gestió de Biblioteques)

Codi base de la pràctica **PR2.3**: la capa de dades d'una xarxa de biblioteques amb **JPA, Hibernate 7.4 i Java 21**. Cal completar les anotacions de les entitats i la lògica del `Manager`, i documentar el model a la carpeta `doc`.

El projecte compila tal com està, però no desa res fins que les entitats estan anotades. **Comença per anotar les sis entitats**: Hibernate valida el model sencer en arrencar, i una entitat a mitges pot fer fallar totes les fases del `Main`.

Repositoris d'exemple (mateixes versions i mateixes convencions):

- [DAM-M0486-Tema2-JavaHibernateJPAOneToMany](https://github.com/jpala4-ieti/DAM-M0486-Tema2-JavaHibernateJPAOneToMany): relació 1:N (`Cart` → `Item`).
- [DAM-M0486-Tema2-JavaHibernateJPAManyToMany](https://github.com/jpala4-ieti/DAM-M0486-Tema2-JavaHibernateJPAManyToMany): les dues maneres de modelar una relació N:M (`@ManyToMany` i entitat d'associació), tests i taula d'errors habituals.

---

## Organització del projecte

```
src/main/java/com/project/
├── Main.java                 # Proves organitzades per fases (es descomenten progressivament)
├── domain/                   # Entitats: cal afegir-hi les anotacions JPA
│   ├── Llibre.java           # Propietari de la relació N:M amb Autor
│   ├── Autor.java            # Costat invers de la relació N:M
│   ├── Biblioteca.java       # Seu: 1:N amb Exemplar
│   ├── Exemplar.java         # Còpia física: N:1 amb Llibre i amb Biblioteca
│   ├── Persona.java          # Usuari: 1:N amb Prestec
│   └── Prestec.java          # Entitat d'associació Persona <-> Exemplar (dues @ManyToOne)
├── dao/
│   └── Manager.java          # Accés a dades: mètodes marcats amb TODO
└── sqliteutils/              # Utilitat per veure les taules de SQLite sense Hibernate
src/main/resources/
└── hibernate.properties      # Configuració (SQLite)
doc/
└── README.md                 # Plantilla de l'exercici 1 (diagrames i justificació)
```

## El model: tres tipus de relació

| Relació | Tipus | Com es mapeja | Equivalent a l'exemple |
|---|---|---|---|
| `Llibre` ↔ `Autor` | N:M sense dades pròpies | `@ManyToMany` + `@JoinTable` a `Llibre` (propietari), `mappedBy` a `Autor` | `Employee` ↔ `Project` |
| `Persona` ↔ `Exemplar` | N:M amb dades pròpies i repetible | Entitat d'associació `Prestec` amb dues `@ManyToOne` | `Employee` ↔ `Course` a través d'`Enrollment` |
| `Biblioteca` → `Exemplar`, `Llibre` → `Exemplar` | 1:N | `@ManyToOne` a `Exemplar`, `@OneToMany(mappedBy)` a l'altre costat | `Cart` → `Item` |

---

## Tasques

### 1. Entitats (`com.project.domain`)
Cada classe té els `TODO` numerats. Resum del que es demana:

- `@Entity`, `@Table`, `@Id` i `@GeneratedValue(strategy = GenerationType.IDENTITY)` a totes.
- Camps únics: `Llibre.isbn`, `Exemplar.codiBarres`, `Persona.dni`.
- **Totes les relacions LAZY.** Les col·leccions ja ho són; a les `@ManyToOne` cal `fetch = FetchType.LAZY`.
- A `Prestec`, les dues `@ManyToOne` són obligatòries (`nullable = false`).
- A `Llibre.autors`, cascades només `PERSIST` i `MERGE`.
- Mètodes d'ajuda `Llibre.afegirAutor` i `Llibre.treureAutor`, que mantenen sincronitzats els dos costats.

### 2. Manager (`com.project.dao`)

| Bloc | Mètodes |
|---|---|
| Persistència bàsica | `addAutor`, `addLlibre`, `addBiblioteca`, `addExemplar`, `addPersona` |
| Relació N:M | `updateAutor` |
| Cicle de vida del préstec | `addPrestec`, `registrarRetornPrestec` |
| Consultes HQL | `findLlibresAmbAutors`, `findLlibresEnPrestec`, `findLlibresDeBiblioteca` |

**Criteri d'errors** (el mateix que a l'exemple ManyToMany):

- Regla de negoci incomplerta (prestar un exemplar no disponible, retornar un préstec ja retornat): `IllegalStateException`.
- Id que no existeix: `IllegalArgumentException`.
- L'excepció ha de **sortir** del mètode: la transacció fa *rollback* i no es desa res. No s'ha de capturar dins del Manager per mostrar un missatge i retornar `null`.

### 3. Main (`com.project.Main`)
Descomenta les fases d'una en una. Què s'ha de veure a cada fase:

| Fase | Què s'ha de veure |
|---|---|
| 1 | `Autors creats: OK` i `Llibres creats: OK` |
| 2 | Quatre missatges de vinculació, inclosa la vinculació repetida, sense cap excepció |
| 3 | `OK` a biblioteques, exemplars i persones, i un llistat amb 3 exemplars disponibles |
| 4 | 4.1 préstec creat; 4.2 `Préstec rebutjat correctament. Motiu: ...`; 4.3 retorn registrat; 4.4 `Retorn rebutjat correctament. Motiu: ...`; 4.5 préstec creat. A l'estat final hi ha **2 préstecs** (un amb `actiu=false` i un amb `actiu=true`) i només l'exemplar `COD-HP-A` no està disponible |
| 5 | A) `1984` (1 autor), `Good Omens` (2 autors) i `Harry Potter 1` (1 autor). B) `Harry Potter 1 \| Joan Lector`. C) Biblioteca Central: `1984` i `Harry Potter 1`; Biblioteca del Nord: `Good Omens` |

Si a la Fase 5 surt `1984 (2 autor/s)`, la vinculació repetida de la Fase 2 ha creat una fila duplicada.

### 4. Documentació (`doc`)
Diagrama de classes, esquema de la base de dades (Mermaid i imatge) i justificació. La plantilla és a [`doc/README.md`](doc/README.md).

---

## Aclariments

- **`toString()` de les entitats.** Ja està escrit i no accedeix a cap relació. Amb relacions LAZY, un `toString()` que fes `llibre.getTitol()` llançaria `LazyInitializationException` amb la sessió tancada. No hi afegeixis relacions: per mostrar dades relacionades, fes una consulta amb `JOIN FETCH`.
- **Objectes *detached*.** Els objectes que retorna el Manager queden desvinculats de la sessió. Quan tornen com a paràmetre (`addExemplar`, `addPrestec`, `updateAutor`), s'han de tornar a carregar dins la nova sessió amb `session.find(...)`.
- **No cal `merge` per desar canvis.** Un objecte carregat dins la sessió està gestionat: Hibernate en detecta els canvis i fa l'`UPDATE` en el `commit` (*dirty checking*).
- **`equals` i `hashCode`.** No són imprescindibles per resoldre la pràctica, però són recomanables en entitats que es guarden en un `Set`. Si els implementes, fes-ho com a l'exemple ManyToMany (comparació per id i `hashCode` constant).
- **`hibernate.column_ordering_strategy=legacy`.** No eliminis aquesta línia de `hibernate.properties`. Amb Hibernate 7.4 i SQLite, sense ella la clau primària es pot crear malament i desar-se a NULL (vegeu la presentació A2.2).
- **Dates a SQLite.** SQLite no té tipus de data: Hibernate desa els `LocalDate` com a número. Amb `MainSQLite` veuràs números a les columnes de data; és correcte.
- **Claus foranes a SQLite.** Hibernate crea les columnes de clau forana però no les restriccions; amb MySQL sí. Tingues-ho en compte en fer l'esquema de l'exercici 1.

---

## Compilació i execució

```bash
mvn clean compile
```

### Execució amb script (recomanat)
Els scripts configuren les opcions de Java necessàries (`--add-opens`).

**Windows (PowerShell):**
```bash
.\run.ps1 com.project.Main
.\run.ps1 com.project.sqliteutils.MainSQLite
```
**Linux/macOS:**
```bash
./run.sh com.project.Main
./run.sh com.project.sqliteutils.MainSQLite
```

`MainSQLite` mostra les taules i les dades que ha creat l'última execució del `Main`.

### Execució directa amb java (jar package)
`mvn clean package` genera un jar únic amb totes les dependències:
```bash
mvn clean package
java --add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.nio=ALL-UNNAMED --add-opens java.base/java.util=ALL-UNNAMED -jar target/mp0486-tema2-pr23-1.0.0.jar
```

---

## Base de dades

### SQLite (per defecte)
- Fitxer: `./data/database-pr23.db`. Es crea sol; no cal instal·lar res.
- `hibernate.hbm2ddl.auto=create`: les taules es tornen a crear a cada execució.
- `hibernate.show_sql=true` mostra les consultes que genera Hibernate.

### MySQL (exercici d'ampliació)
El `pom.xml` ja inclou el driver de MySQL. El repositori d'exemple ManyToMany té un `docker/docker-compose.yml` per arrencar MySQL i un `hibernate-mysql.properties` de mostra. `Manager.createSessionFactory("hibernate-mysql.properties")` carrega un fitxer de propietats alternatiu.

---

## Tests (exercici d'ampliació)

El projecte no porta tests, però el `pom.xml` està preparat per a JUnit 6: crea'ls a `src/test/java`, com els de l'exemple ManyToMany. `Manager.getSessionFactory()` permet comprovar la base de dades directament des dels tests.

```bash
# Executar TOTS els tests
mvn test
# Una classe de test
mvn test "-Dtest=PrestecTest"
```

El workflow `.github/workflows/maven.yml` executa `mvn test` a cada *push*: comprova que el projecte compila i, si n'hi ha, que els tests passen.

---

## Llicència

Aquest projecte està sota la llicència **GNU General Public License v3.0**. Consulta el fitxer `LICENSE` per més detalls.
