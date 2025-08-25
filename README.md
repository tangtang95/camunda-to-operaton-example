# Camunda to Operaton with liquibase

PoC for migrating from Camunda to Operaton with Liquibase

## Requirements

- Java 17
- Maven 3+
- Docker/Podman

NOTE: if you want you can use nix flake to replicate the required environment (just run `nix develop` to enter the shell)

## Migration test

First use the `main` branch which uses Camunda dependencies. It requires first the postgres DB to be running.
Use docker for this:
```shell
docker-compose -f local/docker-compose.yaml up
```

Then run the application:
```shell
mvn spring-boot:run
```

With this the DB should be created using liquibase migration scripts. 
Now let's stop the application and switch to `operaton` branch that uses the Operaton dependencies. 
Then run again the application and there should be the liquibase error due to migration being re-run.

NOTE: if you try to run the `operaton` branch with an empty DB, the operaton server starts without any issue.
