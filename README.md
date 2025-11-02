# 🚗 Parking Slot Management - Spring Modulith Learning Project

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![Spring Modulith](https://img.shields.io/badge/Spring%20Modulith-1.4.4-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Ready-336791)
![Lombok](https://img.shields.io/badge/Lombok-Enabled-red)

## 📚 À propos du projet

Ce projet est une **application d'apprentissage** conçue pour découvrir et maîtriser **Spring Boot Modulith**. Il implémente un système complet de gestion de parking en utilisant une architecture modulaire event-driven.

L'objectif principal est d'explorer les concepts de **modularisation**, **découplage** et **communication inter-modules** dans une application Spring Boot moderne.

## 🎯 Objectifs d'apprentissage

- ✅ Comprendre l'architecture modulaire avec Spring Modulith
- ✅ Implémenter la séparation des responsabilités entre modules
- ✅ Gérer la communication asynchrone via des événements
- ✅ Documenter automatiquement l'architecture modulaire
- ✅ Tester l'intégrité des modules
- ✅ Utiliser Spring Data JPA avec une architecture modulaire
- ✅ Créer des APIs REST avec Spring Web
- ✅ Intégrer Swagger/OpenAPI pour la documentation d'API

## 🏗️ Architecture Modulaire

L'application est organisée en **5 modules métier** indépendants :

```
parking-slot-management/
├── 📦 allocation/              # Gestion de l'allocation des places
│   ├── Slot.java              # Entité place de parking
│   ├── SlotRepository.java    # Repository JPA
│   ├── SlotAllocationService.java
│   └── SlotAllocationServiceImpl.java
│
├── 💰 billing/                 # Gestion de la facturation
│   └── [À implémenter]
│
├── 🚪 entry/                   # Gestion des entrées/sorties
│   ├── ParkingEntry.java      # Entité entrée parking
│   ├── ParkingEntryRepository.java
│   ├── ParkingEntryController.java  # REST Controller
│   ├── ParkingEntryService.java
│   └── ParkingEntryServiceImpl.java
│
├── 📢 event/                   # Events inter-modules
│   └── [Events domain]
│
└── 🔔 notification/            # Système de notifications
    └── [À implémenter]
```

### Principes appliqués

- **Module boundaries** : Chaque module a sa propre responsabilité clairement définie
- **Event-driven communication** : Communication entre modules via événements Spring Modulith
- **Encapsulation** : Les détails d'implémentation restent privés au module
- **Dependency management** : Contrôle strict des dépendances inter-modules
- **REST API** : Exposition des fonctionnalités via des contrôleurs REST

## 🛠️ Technologies utilisées

| Technologie | Version | Usage |
|------------|---------|-------|
| Java | 25 | Langage de programmation (dernière version LTS) |
| Spring Boot | 3.5.7 | Framework principal |
| Spring Modulith | 1.4.4 | Architecture modulaire |
| Spring Data JPA | 3.5.5 | Accès aux données |
| Spring Web | 3.5.7 | API REST |
| PostgreSQL | Latest | Base de données production |
| Hibernate | 6.2.12 | ORM |
| Lombok | Latest | Réduction du boilerplate code |
| SpringDoc OpenAPI | Latest | Documentation API (Swagger) |
| JUnit 5 | 5.12.2 | Tests unitaires |
| Maven | 3.9+ | Gestion des dépendances |

## 🚀 Démarrage rapide

### Prérequis

- Java 25 ou supérieur
- Maven 3.9+
- PostgreSQL installé et configuré

### Installation et lancement

```bash
# Cloner le projet
git clone <url-du-repo>
cd parking-slot-management

# Configurer PostgreSQL (voir section Configuration)

# Compiler le projet
mvn clean install

# Lancer l'application
mvn spring-boot:run
```

L'application démarre sur `http://localhost:8080`

### Accès aux interfaces

- **API REST** : `http://localhost:8080/api`
- **Swagger UI** : `http://localhost:8080/swagger-ui.html`
- **OpenAPI Spec** : `http://localhost:8080/v3/api-docs`

## 📝 Configuration

### Base de données PostgreSQL

Créez un fichier `application.properties` ou `application.yml` :

```properties
# PostgreSQL Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/parkingdb
spring.datasource.username=votre_username
spring.datasource.password=votre_password
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Spring Modulith
spring.modulith.events.externalization.enabled=true
```

### Lombok Configuration

Le projet utilise Lombok pour réduire le boilerplate code. Assurez-vous que votre IDE supporte Lombok :

**IntelliJ IDEA** :
1. Installer le plugin Lombok
2. Enable Annotation Processing : `Settings → Build → Compiler → Annotation Processors`

**Eclipse** :
1. Télécharger lombok.jar
2. Exécuter : `java -jar lombok.jar`

## 🧪 Tests

### Exécuter tous les tests

```bash
mvn test
```

### Vérifier l'intégrité modulaire

```bash
mvn test -Dtest=ParkingSlotManagementApplicationTests#contextLoads
```

Ce test utilise Spring Modulith pour :
- ✅ Vérifier que les modules respectent les règles de dépendance
- ✅ Détecter les dépendances cycliques
- ✅ Valider l'architecture modulaire
- ✅ Générer la documentation de l'architecture

## 📊 Documentation de l'architecture

Spring Modulith génère automatiquement la documentation lors des tests :

```
target/
├── spring-modulith-docs/
│   ├── modulith-structure.adoc    # Structure des modules
│   ├── modulith-canvases.adoc     # Diagrammes C4
│   └── modulith-components.adoc   # Documentation des composants
```

## 🌟 Concepts Spring Modulith explorés

### 1. **Module Detection automatique**
```java
@SpringBootApplication
public class ParkingSlotManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ParkingSlotManagementApplication.class, args);
    }
}
```

### 2. **Verification des modules**
```java
@Test
void contextLoads() {
    ApplicationModules modules = ApplicationModules
        .of(ParkingSlotManagementApplication.class)
        .verify(); // Vérifie l'intégrité modulaire
        
    new Documenter(modules)
        .writeDocumentation(); // Génère la documentation
}
```

### 3. **Event Publication**
```java
// Dans un service
@ApplicationModuleListener
void on(ParkingEntryCreatedEvent event) {
    // Réagir à l'événement de création d'entrée
    // Communication asynchrone entre modules
}
```

### 4. **API REST avec contrôleurs**
```java
@RestController
@RequestMapping("/api/entries")
public class ParkingEntryController {
    
    @PostMapping
    public ResponseEntity<ParkingEntry> createEntry(@RequestBody EntryRequest request) {
        // Logique métier
    }
}
```

## 📐 Structure détaillée des modules

### Module `allocation` 🅿️
Responsable de la gestion des places de parking.

**Responsabilités** :
- Créer et gérer les slots
- Allouer des places disponibles
- Libérer des places occupées

**API Endpoints** : (À venir)
- `POST /api/slots` - Créer une place
- `GET /api/slots/available` - Obtenir les places disponibles
- `PUT /api/slots/{id}/allocate` - Allouer une place

### Module `entry` 🚪
Gère les entrées et sorties des véhicules.

**Responsabilités** :
- Enregistrer les entrées de véhicules
- Enregistrer les sorties de véhicules
- Calculer la durée de stationnement

**API Endpoints** :
- `POST /api/entries` - Enregistrer une entrée
- `PUT /api/entries/{id}/exit` - Enregistrer une sortie
- `GET /api/entries/{id}` - Obtenir les détails d'une entrée

### Module `billing` 💰
(À développer) Gestion de la facturation.

**Responsabilités futures** :
- Calculer les tarifs
- Générer des factures
- Gérer les paiements

### Module `notification` 🔔
(À développer) Système de notifications.

**Responsabilités futures** :
- Envoyer des notifications email/SMS
- Alertes de stationnement
- Rappels de paiement

### Module `event` 📢
Définition des événements du domaine.

**Events** :
- `ParkingEntryCreatedEvent`
- `VehicleParkedEvent`
- `VehicleExitedEvent`
- `SlotAllocatedEvent`
- `SlotReleasedEvent`

## 🎓 Ce que j'ai appris

- ✅ Structurer une application en modules cohérents et découplés
- ✅ Utiliser Spring Modulith pour valider l'architecture
- ✅ Générer automatiquement la documentation de l'architecture
- ✅ Implémenter des repositories avec Spring Data JPA
- ✅ Gérer les dépendances inter-modules de manière contrôlée
- ✅ Créer des APIs REST avec Spring Web
- ✅ Documenter les APIs avec SpringDoc/OpenAPI
- ✅ Utiliser Lombok pour réduire le code boilerplate
- ✅ Configurer PostgreSQL dans une application Spring Boot
- ✅ Tester l'intégrité modulaire avec Spring Modulith Test

## 🔜 Améliorations futures

### Fonctionnalités
- [ ] Implémenter le module `billing` (facturation)
- [ ] Implémenter le module `notification` (notifications)
- [ ] Ajouter la communication par événements entre modules
- [ ] Implémenter un module de reporting avec statistiques
- [ ] Ajouter la gestion des utilisateurs et authentification

### Technique
- [ ] Ajouter des tests d'intégration complets
- [ ] Implémenter la gestion des erreurs globale
- [ ] Ajouter la validation des données (Bean Validation)
- [ ] Mettre en place des logs structurés
- [ ] Ajouter Docker Compose pour PostgreSQL
- [ ] Implémenter la pagination pour les listes
- [ ] Ajouter des métriques avec Actuator

## 📖 Ressources utiles

- [Spring Modulith Documentation](https://docs.spring.io/spring-modulith/reference/)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [Project Lombok](https://projectlombok.org/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Domain-Driven Design](https://martinfowler.com/bliki/DomainDrivenDesign.html)

## 🔧 Commandes Maven utiles

```bash
# Nettoyer et compiler
mvn clean install

# Lancer l'application en mode dev
mvn spring-boot:run

# Exécuter les tests
mvn test

# Générer la documentation Modulith
mvn test -Dtest=*ApplicationTests

# Package sans tests
mvn package -DskipTests

# Voir l'arbre des dépendances
mvn dependency:tree
```

## 👨‍💻 Auteur

Projet d'apprentissage personnel pour explorer Spring Boot Modulith et l'architecture modulaire.

## 📄 License

Ce projet est sous licence MIT - voir le fichier LICENSE pour plus de détails.

---

⭐ **Note** : Ce projet est uniquement à des fins d'apprentissage et d'exploration des concepts d'architecture modulaire. Il ne doit pas être utilisé en production sans les améliorations de sécurité et de robustesse nécessaires.

## 🙏 Remerciements

- Spring Team pour Spring Boot et Spring Modulith
- La communauté Open Source Java