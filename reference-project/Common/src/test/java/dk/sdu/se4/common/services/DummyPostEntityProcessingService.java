package dk.sdu.se4.common.services;

public class DummyPostEntityProcessingService implements IPostEntityProcessingService {
    
    private boolean processed = false;

    @Override
    public void process() {
        processed = true;
    }

    public boolean isProcessed() {
        return processed;
    }
}
