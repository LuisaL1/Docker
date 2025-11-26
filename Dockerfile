FROM eclipse-temurin:21-jdk

# Crear carpeta de trabajo
WORKDIR /app

# Copiar los .java desde la carpeta docker/ del proyecto
COPY docker/CalcularMDCLuisa.java docker/
COPY docker/CalcularMCDLuisa.java docker/

# Compilar (incluye el package docker)
RUN javac docker/CalcularMDCLuisa.java docker/CalcularMCDLuisa.java

# Ejecutar con el nombre completo del paquete
CMD ["java", "docker.CalcularMDCLuisa"]
