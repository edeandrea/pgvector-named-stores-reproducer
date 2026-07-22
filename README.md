# pgvector Named Stores Reproducer

Minimal reproducer for a bug in `quarkus-langchain4j-pgvector` where
multiple named embedding stores sharing the same default datasource
cause a duplicate bean registration error at build time.

## The Bug

When two or more named pgvector stores are configured with
`datasource=<default>` (or implicitly use the default datasource),
the `PgVectorAgroalPoolInterceptor` synthetic bean gets registered
once per named store with the same bean identifier, causing:

```
java.lang.IllegalStateException: A synthetic bean with identifier
qRjk8s5CiB1hAOpwW8ZGm_odoWQ is already registered: SYNTHETIC bean
[types=[io.agroal.api.AgroalPoolInterceptor,
io.quarkiverse.langchain4j.pgvector.PgVectorAgroalPoolInterceptor,
java.lang.Object], qualifiers=[@Any, @Default], target=n/a]
```

## Configuration

```properties
quarkus.langchain4j.pgvector.default-store-enabled=false

quarkus.langchain4j.pgvector."store-a".datasource=<default>
quarkus.langchain4j.pgvector."store-a".table=store_a
quarkus.langchain4j.pgvector."store-a".dimension=768

quarkus.langchain4j.pgvector."store-b".datasource=<default>
quarkus.langchain4j.pgvector."store-b".table=store_b
quarkus.langchain4j.pgvector."store-b".dimension=768
```

## To Reproduce

```bash
./mvnw test
```

## Expected

Both named stores resolve as CDI beans and the test passes.

## Actual

Build fails at the CDI validation step with the duplicate bean error.

## Environment

- Quarkus 3.37.3
- quarkus-langchain4j-pgvector (managed by quarkus-langchain4j-bom 3.37.3)
- Java 25
