package dk.sdu.se4.common.services;

import dk.sdu.se4.common.data.GameData;
import dk.sdu.se4.common.data.World;

public class DummyGamePluginService implements IGamePluginService {
    
    private boolean started = false;
    private boolean stopped = false;

    @Override
    public void start(GameData gd, World w) {
        started = true;
    }

    @Override
    public void stop(GameData gd, World w) {
        stopped = true;
    }

    public boolean isStarted() {
        return started;
    }

    public boolean isStopped() {
        return stopped;
    }
}
