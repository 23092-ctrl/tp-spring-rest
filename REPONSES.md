# Réponses aux questions de réflexion (Partie 8)

**7. Quelle est la différence entre `@RestController` et `@Controller` ?**
* `@Controller` est typiquement utilisé pour des applications web hybrides (MVC classique). Il renvoie le nom d'une vue (comme un fichier HTML Thymeleaf ou JSP) qui sera rendue côté serveur.
* `@RestController` est une spécialisation qui combine `@Controller` et `@ResponseBody`. Toutes ses méthodes renvoient directement les données (généralement converties en format JSON ou XML) dans le corps de la réponse HTTP, ce qui est l'approche standard pour les APIs REST.

**8. Pourquoi utiliser un DTO (Data Transfer Object) ?**
* **Séparation des préoccupations :** Sépare l'entité (qui représente la structure dans la base de données) de l'objet transmis par l'API.
* **Sécurité :** Permet de ne pas exposer des informations sensibles (par exemple, un mot de passe ou un solde bancaire) en les omettant dans le DTO.
* **Éviter les problèmes de sérialisation :** Empêche les boucles infinies (circular references) lors de la conversion en JSON, courant avec les relations bidirectionnelles (`@OneToMany`, `@ManyToMany`).
* **Flexibilité :** Permet de combiner des données provenant de plusieurs entités ou de formater spécifiquement la requête/réponse sans modifier le modèle de domaine.

**9. Quel est le rôle de `@Transactional` ?**
L'annotation `@Transactional` définit les limites d'une transaction de base de données. Elle garantit le principe ACID : si plusieurs opérations sont effectuées dans la même méthode, elles sont toutes validées ensemble (commit). Si une exception (RuntimeException) survient pendant le traitement, toutes les opérations déjà effectuées sont annulées (rollback), assurant ainsi l'intégrité et la cohérence de la base de données.

**10. Quelle est la différence entre `findById()` et `getById()` ?**
* `findById()` : Lance immédiatement une requête SELECT en base de données pour récupérer l'entité et renvoie un `Optional<T>`.
* `getById()` (désormais remplacé par `getReferenceById()` dans les versions modernes de Spring Data) : Ne fait pas de requête immédiate. Il renvoie un "proxy" (un objet factice) contenant uniquement l'ID. La requête SELECT en base ne se fera que lorsqu'on tentera d'accéder à un autre champ de l'entité (Lazy Loading). C'est très utile pour des opérations limitées (comme associer une entité dans une relation sans avoir besoin de charger tout son contenu de la base).

**11. Pourquoi utiliser la validation (`@Valid`) ?**
L'annotation `@Valid` permet de déclencher la validation automatique des objets (souvent reçus via `@RequestBody`) selon les contraintes de Bean Validation Java (`@NotNull`, `@Email`, `@Size`, etc.). 
Cela évite d'écrire de multiples vérifications "if/else" dans le code des contrôleurs pour contrôler l'intégrité des requêtes clientes. Si une non-conformité est détectée, le traitement s'arrête net, et Spring renvoie par défaut une erreur HTTP 400 (Bad Request).
