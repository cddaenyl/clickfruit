import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bomb here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bomb extends Item
{
    public void act()
    {
        gerak(2);
        hilang();
        clickBomb();
    }
    public void clickBomb(){
        if(Greenfoot.mousePressed(this)){
        Greenfoot.playSound("explotion.wav");
        Greenfoot.setWorld(new Score());
        }
    }
}
