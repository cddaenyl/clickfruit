import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
  @aisyawnz
 */
public class Item extends Actor
{
    int speed;
    public void act()
    {
        gerak(speed);
    }
    public void gerak(int speed){
    setLocation(getX(),getY()+speed);
    }
    public void hilang(){
    if(isAtEdge()){
    getWorld().removeObject(this);
    }
    }
}
