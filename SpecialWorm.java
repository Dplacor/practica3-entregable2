
import greenfoot.*;

public class SpecialWorm extends Worm
{
    public void act()
    {
        super.act();

        if (Greenfoot.getRandomNumber(100) < 25) {
            getImage().rotate(5);
        }
    }
}
