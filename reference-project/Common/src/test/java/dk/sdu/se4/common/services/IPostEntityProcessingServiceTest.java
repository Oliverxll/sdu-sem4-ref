package dk.sdu.se4.common.services;

import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class IPostEntityProcessingServiceTest {

    @Test
    void testServiceLoaderFindsImplementation() {
        ServiceLoader<IPostEntityProcessingService> loader = ServiceLoader.load(IPostEntityProcessingService.class);
        
        long count = loader.stream().count();
        assertTrue(count > 0, "ServiceLoader should find at least one IPostEntityProcessingService implementation");
    }

    @Test
    void testDummyImplementationCanBeInstantiated() {
        DummyPostEntityProcessingService service = new DummyPostEntityProcessingService();
        assertNotNull(service);
    }

    @Test
    void testProcessMethodIsCalled() {
        DummyPostEntityProcessingService service = new DummyPostEntityProcessingService();

        assertFalse(service.isProcessed());
        service.process();
        assertTrue(service.isProcessed());
    }

    @Test
    void testDefaultProcessDoesNotThrow() {
        IPostEntityProcessingService service = new IPostEntityProcessingService() {};

        assertDoesNotThrow(() -> service.process());
    }

    @Test
    void testServiceLoaderReturnsCorrectType() {
        ServiceLoader<IPostEntityProcessingService> loader = ServiceLoader.load(IPostEntityProcessingService.class);
        
        for (IPostEntityProcessingService service : loader) {
            assertInstanceOf(IPostEntityProcessingService.class, service);
        }
    }
}
