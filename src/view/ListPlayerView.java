package view;


import controller.PlayerController;
import controller.PlayerControllerInterface;
import domain.PlayerModelInterface;
import observer.PlayerObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class ListPlayerView extends JFrame implements PlayerObserver,PlayerViewInterface { // Complete class header
    private JButton btnStop = new JButton("⏹ Stop");
    private JButton btnSwitch = new JButton("⟳ Switch");
    private JList<String> songList = new JList<>();
    private JLabel lblStatus = new JLabel("Select a song to start");

    // Add missing attributes
    private PlayerModelInterface model;
    private PlayerControllerInterface controller;

    public ListPlayerView(PlayerModelInterface model) {

        //Do something with input model
        this.model = model;

        setTitle("MVC Audio Player");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        setLayout(new BorderLayout());
        add(new JScrollPane(songList), BorderLayout.CENTER);

        JPanel controls = new JPanel();
        controls.add(btnStop);
        controls.add(btnSwitch);
        add(controls, BorderLayout.SOUTH);

        setTextForLblStatus();
        add(lblStatus, BorderLayout.NORTH);


        //Populate JList with song list
        setSongListData(model.getFileNameList().toArray(new String[0]));

        addClickedSongListener();
        addStopListener();
        addSwitchListener();



        //Add instruction to follow MVC pattern
        model.addObserver(this);

    }



    private void addStopListener() {
        //Complete to capture stop button clicks
        btnStop.addActionListener(e -> controller.stopSong());
    }


    private void addClickedSongListener() {
        songList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Només reproduïm si és un doble clic esquerre i hi ha controller
                if (e.getButton() == MouseEvent.BUTTON1
                        && e.getClickCount() == 2
                        && controller != null) {
                    // Obtenim la cançó seleccionada de la llista
                    String song = songList.getSelectedValue();
                    // Si hi ha una cançó vàlida, l'enviem al controller perquè la reprodueixi
                    if (song != null) {
                        controller.playSelectedSong(song);
                    }
                }
            }
        });
    }

    private void addSwitchListener(){
        // Complete to capture switch button clicks
        btnSwitch.addActionListener(e->{
                if(controller!=null){
                controller.switchView();
                }
             }
        );
    }

    private void setTextForLblStatus() {
        if (model != null && model.isSongPlaying()) {
            lblStatus.setText("Now playing: " + model.getCurrentSongName());
        } else {
            lblStatus.setText("Select a song to start");
        }
    }

    /**
     * Adds the songs' names in the input array in the appropiate area of the UI,
     * so that they can be shown to the user.
     * @param names
     */
    private void setSongListData(String[] names) {
        //This may help you populate the song list in the UI
        songList.setListData(names);
    }


    @Override
    public void update() {
        setSongListData(model.getFileNameList().toArray(new String[0]));
        setTextForLblStatus();
    }

    @Override
    public void setController(PlayerControllerInterface playerController) {
        this.controller =  playerController;
    }

    @Override
    public void dispose() {
        model.removeObserver(this);
        super.dispose();
    }

    @Override
    public void switchView() {
        dispose();
    }
}
