package domain;

import observer.PlayerObserver;
import observer.PlayerSubject;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PlayerModel implements PlayerModelInterface{

    private Clip currentClip;
    private List<File> availableFiles;
    private Path musicDirectory;

    //You may add attribues if you need them.
    private String currentSong;
    private List<PlayerObserver> observers;



    public PlayerModel(Path musicDirectory) {
        this.musicDirectory = musicDirectory;
        availableFiles = new ArrayList<>();
        observers = new ArrayList<>();
        currentSong ="";
        loadFileInfo();
    }

    @Override
    public void playSong(String fileName) {
        //Ensure only one song/audio clip plays at a time
        if(currentClip != null && currentClip.isOpen()) {
            currentClip.stop();
            currentClip.flush();
            currentClip.close();
        }
        try {
            File filePath = new File(musicDirectory + "/" + fileName);
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(filePath);
            currentClip = AudioSystem.getClip();
            currentClip.open(audioInput);
            currentClip.start();
            //At this point, the clip can be played
            currentSong = fileName;
            notifyObservers();

            //Use a LineListener to receive notifications when an audio clip stops playing because it's over
            currentClip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    if(currentClip.getFrameLength() == currentClip.getFramePosition()) {
                        currentClip.close();
                        currentSong = "";
                        notifyObservers();
                    }
                }
            });
        } catch (UnsupportedAudioFileException e) {
            System.err.println("Format no soportat (Java nativo solo soporta WAV, AIFF, AU): " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error entre l'ordinador i la cadira: " + e.getMessage());
        } catch (LineUnavailableException e) {
            System.err.println("El clip está ocupat o no disponible.");
        } catch (Exception e) {
            e.printStackTrace();
     }
    }

    /**
     * Creates a list of files containing the .wav files in the directory
     */
    private void loadFileInfo(){
        File dir = musicDirectory.toFile();
        File[] fileList = dir.listFiles();
        assert fileList != null; //We know resources is a directory, if it's not, we have a problem
        availableFiles.clear(); //We start from scratch
        for(File file: fileList){
            String name = file.getName();
            if(file.isFile() && name.toLowerCase().endsWith(".wav")) {
                availableFiles.add(file);
            }
        }
    }

    @Override
    public void stopSong() {
        if (currentClip != null && isSongPlaying()) {
            currentClip.stop();
            currentSong = "";
            notifyObservers();
        }
    }

    @Override
    public List<String> getFileNameList() {
        return availableFiles.stream().map(File::getName).toList(); //lo ha dado el autocompletar
    }

    @Override
    public void updateFileList() {
        this.loadFileInfo();
    }

    @Override
    public boolean isSongPlaying() {
        return currentClip != null && currentClip.isActive();
    }

    @Override
    public String getCurrentSongName() {
        return currentSong;
    }


    @Override
    public void addObserver(PlayerObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(PlayerObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for(PlayerObserver observer: observers){
            observer.update();
        }
    }
}
