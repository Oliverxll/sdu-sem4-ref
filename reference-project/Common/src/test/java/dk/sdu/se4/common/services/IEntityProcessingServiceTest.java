package dk.sdu.se4.common.services;

import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;

class IEntityProcessingServiceTest {

    @Test
    void testServiceLoaderFindsImplementation() {
        ServiceLoader<IEntityProcessingService> loader = ServiceLoader.load(IEntityProcessingService.class);
        
        long count = loader.stream().count();
        assertTrue(count > 0, "ServiceLoader should find at least one IEntityProcessingService implementation");
    }

    @Test
    void testDummyImplementationCanBeInstantiated() {
        DummyEntityProcessingService service = new DummyEntityProcessingService();
        assertNotNull(service);
    }

    @Test
    void testProcessMethodIsCalled() {
        DummyEntityProcessingService service = new DummyEntityProcessingService();
        GameData gameData = new GameData();
        World world = new World();

        assertFalse(service.isProcessed());
        service.process(gameData, world);
        assertTrue(service.isProcessed());
    }

    @Test
    void testServiceLoaderReturnsCorrectType() {
        ServiceLoader<IEntityProcessingService> loader = ServiceLoader.load(IEntityProcessingService.class);
        
        for (IEntityProcessingService service : loader) {
            assertInstanceOf(IEntityProcessingService.class, service);
        }
    }
}
