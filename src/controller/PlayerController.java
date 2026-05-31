package controller;

import domain.PlayerModel;
import domain.PlayerModelInterface;
import view.PlayerViewInterface;

public class PlayerController implements PlayerControllerInterface {
    PlayerModelInterface model;
    PlayerViewInterface view;

    public PlayerController(PlayerModelInterface model, PlayerViewInterface view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void setPlayerView(PlayerViewInterface newView) {
        view.setVisible(false);
        this.view=newView;
        view.setVisible(true);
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
       //todo: view.switchView(); implementar mas tarde
    }
}
