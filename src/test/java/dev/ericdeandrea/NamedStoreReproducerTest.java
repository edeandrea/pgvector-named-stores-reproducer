package dev.ericdeandrea;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStore;
import io.quarkiverse.langchain4j.EmbeddingStoreName;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Reproducer: two named pgvector stores sharing the default datasource
 * causes a duplicate PgVectorAgroalPoolInterceptor bean registration error.
 *
 * Expected: both named stores resolve as CDI beans.
 * Actual: build fails with "A synthetic bean with identifier ... is already registered"
 */
@QuarkusTest
class NamedStoreReproducerTest {

    @Inject
    @EmbeddingStoreName("store-a")
    EmbeddingStore<TextSegment> storeA;

    @Inject
    @EmbeddingStoreName("store-b")
    EmbeddingStore<TextSegment> storeB;

    @Test
    void bothNamedStoresResolve() {
        assertNotNull(storeA);
        assertNotNull(storeB);
    }
}
