import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Scoring here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Scoring extends World
{
    public static int score = 0;
    private int upScore = 10;
    private int Lives = 3;
    private int countdown = 60*30;
    public Scoring()
    {    
        super(600, 400, 1);
    }
    public void updateScore(){
    showText("SCORE : "+ score,150,60);
    score+=upScore;
    }
    public static int returnScore(){
       return score;
    }
    public void resetScore(){
       Lives = 3;
       score = 0;
    }
    public void updateLives(){
    showText("JIWA  : "+ Lives,450,60);
    Lives--;
    checkLives();
    }
    public void checkLives(){
    showText("TIME  : "+ countdown,300,60);
    countdown--;
    if(Lives<0 || countdown<0){
        Greenfoot.setWorld(new Score());
    }
    }
}
