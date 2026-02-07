package model;

import java.util.Random;

public class NumberGuessGame {

    public static final int MAX_KEY = 100;

    private int key;
    private int guess;
    private boolean showKeyOn;
    private int attempts;
    private GameaState state;
    private PlayStrategy strategy;
    public String progressMessage;

    public NumberGuessGame() {
        key = -1;
        guess = -1;
        showKeyOn = false;
        attempts = 0;
        state = GameaState.INIT;
        strategy = PlayStrategy.HighLow;
    }

    public void start(){
        key = generateNewKey();
        guess = -1;
        attempts = 0;
        progressMessage = null;

    }

    private int generateNewKey(){
        Random r= new Random();
        int newKey;
        do{
            newKey = r.nextInt(MAX_KEY+ 1);
        } while (newKey == key);
        return newKey;
    }
    public void play(int guess){
        ++attempts;
        if(strategy == PlayStrategy.HighLow){
            PlayHighLow(guess);
        } else if(strategy == PlayStrategy.CloserAway){
            PlayCloserAway(guess);
        }
    }

    private void PlayHighLow(int guess) {
    this.guess = guess;
    int diff = guess - key;
    if (diff < 0) {
        progressMessage = "Go Higher!";
    } else if (diff == 0) {
        progressMessage = "You got it! The key was " + key;
    } else {
        progressMessage = "Go Lower!";
    }
}

    private void PlayCloserAway(int guess){
        int prevDiff = Math.abs(key - this.guess);
        int newDiff = Math.abs(key - guess);
        this.guess= guess;
        if(newDiff - prevDiff < 0){
            progressMessage = "Getting closer";
        }else{
            progressMessage = "Not getting closer";
        }
        
    }

    public int getAttempts(){
        return attempts;
    }
    public void setAttempts(int attempts){
        this.attempts = attempts;
    }
    public PlayStrategy getsStrategy(){
        return strategy;
    }
    public void setState(GameaState state){
        this.state = state;
    }
    public GameaState getState() {
        return state;
    }
    public boolean isShowKeyOn(){
        return showKeyOn;
    }
    public void setShowKeyOn(boolean showKeyOn){
        this.showKeyOn = showKeyOn;
    }
    
    public int getGuess(){
        return guess;
    }
    public void setGuess(int guess){
        this.guess = guess;
    }

     public int getKey(){
        return key;
     }
     @Override
     public String toString(){
        return String.format(
            "key(%d) guess(%d) attempts(%d)",
            key, guess, attempts
        );
     }

     public void setStrategy(PlayStrategy strategy) {
    this.strategy = strategy;
    this.progressMessage = null;
        
     }
    
}
