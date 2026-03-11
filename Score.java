import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 @aisyawnz
 */
public class Score extends Scoring
{
    public Score()
    {     
        prepare();
        result();
        Greenfoot.playSound("score.wav");
    }
    private void prepare()
    {
        addObject(new ReplayButton(),300,300);
    }
    public void result(){
        showText(" "+Scoring.returnScore()+" ", 300, 234);;
    }
}
