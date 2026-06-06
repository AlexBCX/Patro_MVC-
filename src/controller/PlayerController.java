package controller;

import domain.PlayerModel;
import domain.PlayerModelInterface;
import view.DropdownPlayerView;
import view.ListPlayerView;
import view.PlayerViewInterface;
import view.ViewType;

public class PlayerController implements PlayerControllerInterface {
    PlayerModelInterface model;
    PlayerViewInterface view;
    ViewType CurrentType;

    public PlayerController(PlayerModelInterface model, PlayerViewInterface view) {
        this.model = model;
        this.view = view;
        if (view instanceof DropdownPlayerView) {
            this.CurrentType = ViewType.DROPDOWN;
        } else {
            this.CurrentType = ViewType.LIST;
        }
    }

    @Override
    public void setPlayerView(PlayerViewInterface newView) {
        if (this.view != null) {
            this.view.switchView();
        }

        this.view = newView;
        this.view.setController(this);

        if (newView instanceof DropdownPlayerView) {
            this.CurrentType = ViewType.DROPDOWN;
        } else {
            this.CurrentType = ViewType.LIST;
        }

        this.view.setVisible(true);
    }

    @Override
    public void playSelectedSong(String filename) {
        model.playSong(filename);
    }

    @Override
    public void stopSong() {
        model.stopSong();

    }

    @Override
    public void switchView() {
        // 1. Decirle a la vista actual que se cierre (invoca al switchView de tu JFrame)
        this.view.switchView();

        // 2. Intercambiar el tipo de vista activa
        if (this.CurrentType == ViewType.DROPDOWN) {
            this.CurrentType = ViewType.LIST;
            this.view = new ListPlayerView(this.model);
        } else {
            this.CurrentType = ViewType.DROPDOWN;
            this.view = new DropdownPlayerView(this.model);
        }

        this.view.setController(this);
        this.view.setVisible(true);
    }
}
