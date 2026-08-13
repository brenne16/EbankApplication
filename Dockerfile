# =============================================================================
# Build Stage - Compilation de l'application
# =============================================================================
FROM eclipse-temurin:25.0.3_9-jdk-alpine-3.23 AS build
WORKDIR /build

# Mettre à jour les packages système (build stage)
RUN apk update && \
    apk upgrade --no-cache && \
    rm -rf /var/cache/apk/*

# Copier les fichiers de configuration Maven
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

# Télécharger les dépendances (mise en cache)
RUN ./mvnw dependency:go-offline -B

# Copier le code source et compiler
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# =============================================================================
# Runtime Stage - Image finale légère avec sécurité renforcée
# =============================================================================
FROM eclipse-temurin:25.0.3_9-jre-alpine-3.23

# Mettre à jour les packages système pour corriger les vulnérabilités
RUN apk update && \
    apk upgrade --no-cache && \
    apk add --no-cache \
        ca-certificates \
        tzdata && \
    rm -rf /var/cache/apk/*


# Créer un utilisateur non-root pour la sécurité
RUN addgroup -S appgroup && \
    adduser -S appuser -G appgroup && \
    mkdir -p /app/logs && \
    chown -R appuser:appgroup /app

WORKDIR /app

# Variables d'environnement avec valeurs par défaut sécurisées
ENV DB_USERNAME=anbg
ENV DB_PASSWORD=anbg
ENV DB_PORT=5432
ENV DB_NAME=anbg
ENV DB_HOST=localhost

# Copier le JAR depuis le build stage
COPY --from=build --chown=appuser:appgroup /build/target/ebank-0.0.1.jar bank.jar

# Volume pour les logs (optionnel mais bonne pratique)
VOLUME ["/app/logs"]

# Changer vers l'utilisateur non-root
USER appuser

# Exposer le port
EXPOSE 8888

# Health check pour vérifier que l'application est démarrée
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8888/actuator/health || exit 1

# Commande de démarrage optimisée
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar ebank.jar"]