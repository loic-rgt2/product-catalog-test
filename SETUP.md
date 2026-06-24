# Guide d’installation du projet

Ce document fournit des instructions détaillées pour exécuter l’ensemble du projet (base de données PostgreSQL via Docker Compose et API backend Java).

## Prérequis

Avant de commencer, assurez-vous que les éléments suivants sont installés sur votre système :

- **Docker** (avec Docker Compose) - [Installer Docker](https://docs.docker.com/get-docker/)
- **Java 21** - [Installer Java](https://adoptopenjdk.net/) ou le JDK de votre choix
- **Maven 3.6+** - [Installer Maven](https://maven.apache.org/install.html)

## Structure du projet

```
test-technique/
├── backend/                      # API Java Spring Boot
│   ├── src/
│   ├── pom.xml
│   └── ...
├── docker-compose.yml            # Conteneurs PostgreSQL + pgAdmin
├── README.md                     # Présentation du test technique
└── SETUP.md                      # Ce fichier
```

## Étape 1 : Démarrer la base de données

Le projet utilise PostgreSQL comme base de données. Elle s’exécute dans des conteneurs Docker gérés par Docker Compose.

### 1.1 Se placer à la racine du projet

```bash
cd test-technique
```

### 1.2 Démarrer le Docker Compose

```bash
docker-compose up -d
```

## Étape 2 : Compiler et lancer l’API

### 2.1 Se placer dans le répertoire de l'API

```bash
cd backend
```

### 2.2 Construire le projet avec Maven

```bash
mvn clean package -DskipTests
```

### 2.3 Démarrer l’application Spring Boot

#### Option A : Via Maven
```bash
mvn spring-boot:run
```

#### Option B : Via le JAR généré
```bash
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

L’application sera accessible à l’adresse : `http://localhost:8080`

## Documentation Swagger

Une fois le backend démarré, vous pouvez accéder à la documentation interactive de l’API via :
```
http://localhost:8080/api/swagger-ui.html
```

Ou à la spécification OpenAPI au format JSON via :
```
http://localhost:8080/api/v3/api-docs
```