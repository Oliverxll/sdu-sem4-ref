package dk.sdu.se4.common.services;

public interface IPostEntityProcessingService {
    default void process() {
        // Default implementation does nothing
    }
}