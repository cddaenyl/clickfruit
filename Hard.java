import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Hard here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hard extends Scoring
{
    public Hard()
    {       
        prepare();
        resetScore();
        updateScore();
        updateLives();
    }
    private void prepare()
    {
        Greenfoot.playSound("start.wav");
        addObject(new BackMode(),570,30);
    }
    public void act(){
        if(Greenfoot.getRandomNumber(500)<4){
            addObject(new Bomb(),Greenfoot.getRandomNumber(600),5);
        }
        if(Greenfoot.getRandomNumber(300)<4){
            addObject(new Fruit(),Greenfoot.getRandomNumber(600),5);
        }
        if(Greenfoot.getRandomNumber(400)<4){
            addObject(new Busuk(),Greenfoot.getRandomNumber(600),5);
        }
        checkLives();
    }
}
