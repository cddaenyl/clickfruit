import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Mode here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Mode extends World
{

    /**
     @aisyawnz 
     */
    public Mode()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        prepare();
    }
    private void prepare()
    {
        addObject(new EasyMode(),300,155);
        addObject(new MediumMode(),300,205);
        addObject(new HardMode(),300,254);
        addObject(new BackStart(),570,30);
    }
}
