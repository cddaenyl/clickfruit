import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ClickButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ClickButton extends Actor
{
    public void act()
    {
       effect();
    }
    public void effect(){ 
        if(Greenfoot.mousePressed(this)){
            Greenfoot.playSound("select.wav");
            getImage().scale((int)Math.round(getImage().getWidth() * 0.9), (int)Math.round(getImage().getHeight() * 0.9));
            Greenfoot.delay(5);
        }
    }
}
