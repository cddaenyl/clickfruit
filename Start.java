import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
@aisyawnz
 */
public class Start extends World
{
    public Start()
    {    
        super(600, 400, 1); 
        prepare();
    }
    private void prepare()
    {
        addObject(new StartButton(),300,250);
        addObject(new CaraMain(),570,30);
    }
}
