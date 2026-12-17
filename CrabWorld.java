
import greenfoot.*;

public class CrabWorld extends World
{
    private int specialWormChance = 20;
    private int crabScore = 0;
    private int lobsterScore = 0;
    private boolean gameEnded = false;

    public CrabWorld()
    {
        super(600, 400, 1);
        prepare();
        Greenfoot.start();
    }

    public void incrementCrabScore()
    {
        crabScore++;
    }

    public void incrementLobsterScore()
    {
        lobsterScore++;
    }

    public void act()
    {
        if (gameEnded) {
            return;
        }

        showText("Cangrejo: " + crabScore, 150, 20);
        showText("Langosta: " + lobsterScore, 270, 20);

        if (getObjects(Worm.class).isEmpty()) {
            if (crabScore > lobsterScore) {
                endGame("¡¡¡Gana el cangrejo!!!");
            } else if (lobsterScore > crabScore) {
                endGame("¡¡¡Gana la langosta!!!");
            } else {
                endGame("¡¡¡Empate!!!");
            }
        }
    }

    private void prepare()
    {
        Crab crab = new Crab();
        Lobster lobster = new Lobster();
        Whale whale = new Whale();

        addObject(crab, getWidth() / 2, getHeight() / 2);
        addObject(lobster, 100, 100);
        addObject(whale, 500, 300);

        int wormCount = Greenfoot.getRandomNumber(10) + 10;

        for (int i = 0; i < wormCount; i++) {
            Worm worm;

            if (Greenfoot.getRandomNumber(100) < specialWormChance) {
                worm = new SpecialWorm();
            } else {
                worm = new Worm();
            }

            addObject(worm, Greenfoot.getRandomNumber(getWidth()), Greenfoot.getRandomNumber(getHeight()));
        }
    }

    public void endGame(String message)
    {
        if (!gameEnded) {
            gameEnded = true;
            showText(message, getWidth() / 2, getHeight() / 2);
            Greenfoot.stop();
        }
    }
}


