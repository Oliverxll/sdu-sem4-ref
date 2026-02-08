package dk.sdu.se4.common.data;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import dk.sdu.se4.common.services.IAction;
import javafx.scene.Node;

public class GameData {

    private final GameTime time = new GameTime();
    private final GameInput input = new GameInput();
    private IAction activeAction;
    private final List<Consumer<IAction>> activeActionListeners = new ArrayList<>();
    private Node mapNode;

    private int displayWidth = 1440;
    private int displayHeight = 810;
    private int money = 0;

    public void setDisplayWidth(int width) {
        this.displayWidth = width;
    }

    public int getDisplayWidth() {
        return displayWidth;
    }

    public void setDisplayHeight(int height) {
        this.displayHeight = height;
    }

    public int getDisplayHeight() {
        return displayHeight;
    }

    public GameTime getTime() {
        return time;
    }

    public GameInput getInput() {
        return input;
    }

    public IAction getActiveAction() {
        return activeAction;
    }

    public void setActiveAction(IAction activeAction) {
        this.activeAction = activeAction;
        // Notify all listeners of the change
        for (Consumer<IAction> listener : activeActionListeners) {
            listener.accept(activeAction);
        }
    }

    /**
     * Register a listener to be notified when the active action changes.
     * @param listener Consumer that receives the new active action (may be null)
     */
    public void addActiveActionListener(Consumer<IAction> listener) {
        activeActionListeners.add(listener);
    }

    /**
     * Remove a previously registered listener.
     * @param listener The listener to remove
     */
    public void removeActiveActionListener(Consumer<IAction> listener) {
        activeActionListeners.remove(listener);
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public void addMoney(int amount) {
        this.money += amount;
    }

    public Node getMapNode() {
        return mapNode;
    }

    public void setMapNode(Node mapNode) {
        this.mapNode = mapNode;
    }
}
