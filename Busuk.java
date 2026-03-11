import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Busuk extends Item
{
    private GreenfootImage[] busuk = new GreenfootImage[5];
    private int randomBusuk = Greenfoot.getRandomNumber(5);
    public void act()
    {
        setImage(busuk[randomBusuk]);
        gerak(3);
        hilang();
        clickBusuk();
    }
    public Busuk(){
        busuk[0] = new GreenfootImage("busuk1.png");
        busuk[1] = new GreenfootImage("busuk2.png");
        busuk[2] = new GreenfootImage("busuk3.png");
        busuk[3] = new GreenfootImage("busuk4.png");
        busuk[4] = new GreenfootImage("busuk5.png");
    }
    public void clickBusuk(){
        if(Greenfoot.mousePressed(this)){
        Greenfoot.playSound("busuk.wav");
        livesMin();
        getWorld().removeObject(this);
        }
    }
    public void livesMin(){
        Scoring minusL = (Scoring) getWorld();
        minusL.updateLives();
    }
}
