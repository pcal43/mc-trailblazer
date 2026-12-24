clean:
    ./gradlew clean

compile:
    ./gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava

jar:
    ./gradlew :fabric:remapJar :neoforge:jar

release-jars:
    ./gradlew buildReleaseJars

compile-common:
    ./gradlew :common:compileJava

test:
    ./gradlew :common:test :fabric:test :neoforge:test

release:
    ./gradlew release

ide:
    ./gradlew cleanIdea idea

pr:
    gh pr view --web 2>/dev/null || gh pr create --web

prs:
    gh pr list --web

deps:
    ./gradlew :fabric:dependencies --configuration runtimeClasspath
    ./gradlew :neoforge:dependencies --configuration runtimeClasspath

clearCaches:
    ./gradlew --stop
    rm -rf "${GRADLE_USER_HOME:-$HOME/.gradle}/caches"

chmod:
    chmod +x gradlew

run-fabric:
    ./gradlew :fabric:runClient

run-neoforge:
    ./gradlew :neoforge:runClient

run-fabric-server:
    ./gradlew :fabric:runServer

run-neoforge-server:
    ./gradlew :neoforge:runServer
