package dk.sdu.se4.common.services;

/**
 * Base interface for actions that can be activated by the player.
 * Tools, planting, harvesting, and other player actions implement this interface.
 */
public interface IAction {
    /**
     * @return The display name of this action
     */
    String getName();
}
