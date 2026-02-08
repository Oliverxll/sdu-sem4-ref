package dk.sdu.se4.common.tool.services;

import dk.sdu.se4.common.data.GameData;
import javafx.scene.Node;

public interface IToolPluginService {
    Node getUIRepresentation(GameData gameData);
}