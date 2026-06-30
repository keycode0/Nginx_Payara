# ============================================================
# Etapa 1: Compilar la aplicacion Jakarta EE con Maven
# ============================================================
FROM maven:3.9-eclipse-temurin-11 AS builder

WORKDIR /build

# Copiar descriptor de proyecto y codigo fuente
COPY app/pom.xml ./pom.xml
COPY app/src    ./src

# Construir el WAR (sin ejecutar tests)
RUN mvn clean package -DskipTests -q

# ============================================================
# Etapa 2: Servidor Payara con la aplicacion desplegada
# ============================================================
FROM payara/server-full:6.2025.4

# Copiar el WAR al directorio de auto-despliegue de Payara
COPY --from=builder /build/target/prj_balanceo-1.0-SNAPSHOT.war \
     /opt/payara/deployments/prj_balanceo-1.0-SNAPSHOT.war

# Copiar la configuracion de Hazelcast (TCP-IP para Docker)
# Se coloca en /tmp para evitar conflictos con los VOLUME declarados en la imagen base
COPY payara/hazelcast-config.xml /tmp/hazelcast-config.xml

# Copiar los comandos de configuracion post-arranque
# Payara los ejecuta automaticamente tras iniciar el dominio
COPY payara/post-boot-commands.asadmin \
     /opt/payara/scripts/post-boot-commands.asadmin

# Puertos expuestos:
#   8080 -> HTTP (aplicaciones)
#   4848 -> Admin Console
#   5900 -> Hazelcast (clustering entre nodos)
EXPOSE 8080 4848 5900
