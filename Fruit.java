import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Fruit extends Item
{
    private GreenfootImage[] fruit = new GreenfootImage[9];
    private int randomFruit = Greenfoot.getRandomNumber(9);
    public void act()
    {
        setImage(fruit[randomFruit]);
        gerak(3);
        hilang();
        clickFruit();
    }
    public Fruit(){
        fruit[0] = new GreenfootImage("fruit1.png");
        fruit[1] = new GreenfootImage("fruit2.png");
        fruit[2] = new GreenfootImage("fruit3.png");
        fruit[3] = new GreenfootImage("fruit4.png");
        fruit[4] = new GreenfootImage("fruit5.png");
        fruit[5] = new GreenfootImage("fruit6.png");
        fruit[6] = new GreenfootImage("fruit7.png");
        fruit[7] = new GreenfootImage("fruit8.png");
        fruit[8] = new GreenfootImage("fruit9.png");
    }
    public void clickFruit(){
        if(Greenfoot.mousePressed(this)){
        Greenfoot.playSound("bagus.wav");
        getScore();
        getWorld().removeObject(this);
        }
    }
    public void getScore(){
        Scoring plus = (Scoring) getWorld();
        plus.updateScore();
    }
}
