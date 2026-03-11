import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ReplayButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ReplayButton extends ClickButton
{
    /**
     * Act - do whatever the ReplayButton wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        effect();
        changeWorld();
    }
    public void changeWorld(){
        if(Greenfoot.mousePressed(this)){
        Greenfoot.setWorld(new Mode());
        }
    }
}
