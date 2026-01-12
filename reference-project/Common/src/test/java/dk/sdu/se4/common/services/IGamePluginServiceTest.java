package dk.sdu.se4.common.services;

import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;

class IGamePluginServiceTest {

    @Test
    void testServiceLoaderFindsImplementation() {
        ServiceLoader<IGamePluginService> loader = ServiceLoader.load(IGamePluginService.class);
        
        long count = loader.stream().count();
        assertTrue(count > 0, "ServiceLoader should find at least one IGamePluginService implementation");
    }

    @Test
    void testDummyImplementationCanBeInstantiated() {
        DummyGamePluginService service = new DummyGamePluginService();
        assertNotNull(service);
    }

    @Test
    void testStartMethodIsCalled() {
        DummyGamePluginService service = new DummyGamePluginService();
        GameData gameData = new GameData();
        World world = new World();

        assertFalse(service.isStarted());
        service.start(gameData, world);
        assertTrue(service.isStarted());
    }

    @Test
    void testStopMethodIsCalled() {
        DummyGamePluginService service = new DummyGamePluginService();
        GameData gameData = new GameData();
        World world = new World();

        assertFalse(service.isStopped());
        service.stop(gameData, world);
        assertTrue(service.isStopped());
    }

    @Test
    void testDefaultStartDoesNotThrow() {
        IGamePluginService service = new IGamePluginService() {};
        GameData gameData = new GameData();
        World world = new World();

        assertDoesNotThrow(() -> service.start(gameData, world));
    }

    @Test
    void testDefaultStopDoesNotThrow() {
        IGamePluginService service = new IGamePluginService() {};
        GameData gameData = new GameData();
        World world = new World();

        assertDoesNotThrow(() -> service.stop(gameData, world));
    }
}
