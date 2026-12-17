
import greenfoot.*;

public class Worm extends Actor
{
    private int direction = 1;

    public void act()
    {
        setLocation(getX() + direction, getY());

        if (getX() <= 5 || getX() >= getWorld().getWidth() - 5) {
            direction *= -1;
            getImage().mirrorHorizontally();
        }
    }
}

