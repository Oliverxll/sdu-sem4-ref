package dk.sdu.se4.common.data;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class WorldTest {

    private World world;

    @BeforeEach
    void setup() {
        world = new World();
    }

    @Test
    void sampleTest() {
        assertEquals(2, 1 + 1);
    }

    // Test entities for different types
    static class TestEntity1 extends Entity {
        private final String id;

        TestEntity1(String id) {
            this.id = id;
        }

        @Override
        public String getID() {
            return id;
        }
    }

    static class TestEntity2 extends Entity {
        private final String id;

        TestEntity2(String id) {
            this.id = id;
        }

        @Override
        public String getID() {
            return id;
        }
    }

    @Test
    void testAddEntity() {
        Entity entity = new TestEntity1("test1");
        String id = world.addEntity(entity);
        assertEquals("test1", id);
        assertEquals(entity, world.getEntity("test1"));
    }

    @Test
    void testRemoveEntityById() {
        Entity entity = new TestEntity1("test1");
        world.addEntity(entity);
        assertNotNull(world.getEntity("test1"));
        world.removeEntity("test1");
        assertNull(world.getEntity("test1"));
    }

    @Test
    void testRemoveEntityByEntity() {
        Entity entity = new TestEntity1("test1");
        world.addEntity(entity);
        assertNotNull(world.getEntity("test1"));
        world.removeEntity(entity);
        assertNull(world.getEntity("test1"));
    }

    @Test
    void testGetEntities() {
        Entity entity1 = new TestEntity1("test1");
        Entity entity2 = new TestEntity2("test2");
        world.addEntity(entity1);
        world.addEntity(entity2);
        Collection<Entity> entities = world.getEntities();
        assertEquals(2, entities.size());
        assertTrue(entities.contains(entity1));
        assertTrue(entities.contains(entity2));
    }

    @Test
    void testGetEntitiesByType() {
        Entity entity1 = new TestEntity1("test1");
        Entity entity2 = new TestEntity2("test2");
        Entity entity3 = new TestEntity1("test3");
        world.addEntity(entity1);
        world.addEntity(entity2);
        world.addEntity(entity3);
        List<Entity> entities1 = world.getEntities(TestEntity1.class);
        assertEquals(2, entities1.size());
        assertTrue(entities1.contains(entity1));
        assertTrue(entities1.contains(entity3));
        List<Entity> entities2 = world.getEntities(TestEntity2.class);
        assertEquals(1, entities2.size());
        assertTrue(entities2.contains(entity2));
    }

    @Test
    void testGetEntity() {
        Entity entity = new TestEntity1("test1");
        world.addEntity(entity);
        assertEquals(entity, world.getEntity("test1"));
        assertNull(world.getEntity("nonexistent"));
    }
}
