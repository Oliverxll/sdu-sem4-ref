package dk.sdu.se4.common.services;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;

public class DummyPostEntityProcessingService implements IPostEntityProcessingService {
    
    private boolean processed = false;

    @Override
    public void process(GameData gameData, World world) {
        processed = true;
    }

    public boolean isProcessed() {
        return processed;
    }
}
