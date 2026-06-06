package main;

import controller.PlayerController;
import controller.PlayerControllerInterface;
import domain.DirectoryWatcher;
import domain.PlayerModel;
import domain.PlayerModelInterface;
import view.DropdownPlayerView;
import view.ListPlayerView;
import view.PlayerViewInterface;
import view.ViewType;

import java.nio.file.FileSystems;
import java.nio.file.Path;

public class Application {

    private Path directoryPath;
    private PlayerModelInterface model;
    private PlayerViewInterface view;
    private DirectoryWatcher watcher;
    private PlayerControllerInterface controller;
    private ViewType currentViewType;

    public Application(){
        directoryPath = FileSystems.getDefault().getPath("resources");
        model = new PlayerModel(directoryPath);
        view = new DropdownPlayerView(model);
        currentViewType = ViewType.DROPDOWN;
        watcher = new DirectoryWatcher(directoryPath,model);
        //Create Controller

        controller = new PlayerController(model,view);
        view.setController(controller);
        view.setVisible(true);
    }

    /**
     * This method is called when the user wishes to switch the view (the UI).
     */
    public void switchView(){
        //TODO: Some guidance
        //1. Hide current view
        view.setVisible(false);
        //2. Dispose of the view/UI (we do NOT want to exit and shutdown)
        view.dispose();
        //3. Prepare the new view and make sure that all relevant attributes are updated
        if(currentViewType == ViewType.DROPDOWN){
            view = new ListPlayerView(model);
            currentViewType = ViewType.LIST;
        }else{
            view = new DropdownPlayerView(model);
            currentViewType = ViewType.DROPDOWN;
        }
        //4. Make changes so that view and controller and properly linked
        view.setController(controller);
        //5. Show new view
        controller.setPlayerView(view);
        view.setVisible(true);
    }

    public static void main (String[] args){

        new Application();

    }

}

