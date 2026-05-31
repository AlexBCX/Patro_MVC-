package view;


import controller.PlayerControllerInterface;
import domain.PlayerModelInterface;
import observer.PlayerObserver;

import javax.swing.*;
import java.awt.*;


public class DropdownPlayerView extends JFrame implements PlayerObserver, PlayerViewInterface { //Complete class header
    private JComboBox<String> songDropdown = new JComboBox<>();
    private JButton btnPlay = new JButton("▶ Play");
    private JButton btnStop = new JButton("⏹ Stop");
    private JButton btnSwitch = new JButton("⟳ Switch");

    private JLabel lblStatus;

    //Add missing attributes
    private PlayerModelInterface model; //Per als updates
    private PlayerControllerInterface controller;

    public DropdownPlayerView(PlayerModelInterface model) {
        //Do something with input model
        this.model = model;


        setTitle("Compact MVC Player");
        setSize(350, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());


        add(new JLabel("Select Song:"));
        add(songDropdown);

        add(btnPlay);
        add(btnStop);
        add(btnSwitch);

        setTextForLblStatus();
        add(lblStatus);

        // Populate dropdown with song list

        setSongListData(model.getFileNameList().toArray(new String[0]));

        addPlayListener();
        addStopListener();
        addSwitchListener();

        // Add instruction to follow MVC pattern
        model.addObserver(this);

    }

    private void setTextForLblStatus() {
        //TODO: Complete this. Show the appropriate status text in the UI, depending on whether a song is playing or not.
    }

    private void addPlayListener(){
       btnPlay.addActionListener(e -> {
           if(controller != null){
               String selectedSong = (String) songDropdown.getSelectedItem();
               if (selectedSong != null) {
                   controller.playSelectedSong(selectedSong);
                   setTextForLblStatus();
               }
           }
       });
    }

    private void addStopListener() {
        btnStop.addActionListener(e -> {
            if(controller != null){
                controller.stopSong();
                setTextForLblStatus();
            }
        });}


    private void addSwitchListener(){
        //Complete to capture switch button clicks
        btnSwitch.addActionListener(e -> {
            if(controller!=null){
                controller.switchView();
            }
        });
    }

    /**
     * Adds the songs' names in the input array in the appropiate area of the UI,
     * so that they can be shown to the user.
     * @param names
     */
    private void setSongListData(String[] names) {
        //TODO: This may help you populate the song list in the UI
        //TODO: MOSTRAR CANCIONES
    }


    @Override
    public void setController(PlayerControllerInterface playerController) {
        this.controller = playerController;
    }

    @Override
    public void dispose() {
        model.removeObserver(this);
        super.dispose();
    }

    @Override
    public void update() {
        setSongListData(model.getFileNameList().toArray(new String[0]));
    }
}
