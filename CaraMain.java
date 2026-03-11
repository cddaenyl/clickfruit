import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class CaraMain here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CaraMain extends ClickButton
{
    public void act()
    {
        effect();
        changeWorld();
    }
    public void changeWorld(){
        if(Greenfoot.mousePressed(this)){
        Greenfoot.setWorld(new Info());
        }
    }
}
