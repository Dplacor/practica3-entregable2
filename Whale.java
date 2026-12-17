import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * David Pla Cortés 
 * Pavel Naumov Mogylko
 * La ballena se mueve igual de rápido que el cangrejo, cambia de dirección muy de vez en cuando y si se choca con el borde del escenario se da la vuelta
 * Si choca con el cangrejo te come y pierdes, hace un sonido
 * Si choca con un gusano se lo come y hace el mismo sonido
 * El sonido es el de una aspiradora, porque las ballenas aspiran krill :)
 */
public class Whale extends Actor
{
    private int currentSize = 100; //Tamaño actual de la ballena
    private int growthRate = 6;   // Porcentaje en el que se le aumenta el tamaño
    
    public void act()
    {
        move(3);
        if (Greenfoot.getRandomNumber(100) < 5) {//Con un porcentaje del 5%
            turn(Greenfoot.getRandomNumber(90) - 45); //Que gire 
        }
        if (isAtEdge()) {//Si al borde del escenario
            turn(180); //Dar media vuelta
        }

        Crab crab = (Crab) getOneIntersectingObject(Crab.class);//Asignamos el cangrejo a la variable crab para legibilidad
        if (crab != null) {//Si encuentra cangrejo
            getWorld().removeObject(crab); //Quitar cangrejo
            grow(); // Crecer
            ((CrabWorld) getWorld()).endGame("¡¡Perdiste!! Te comió la ballena"); //Mensaje de que has perdido
        }

        Lobster lobster = (Lobster) getOneIntersectingObject(Lobster.class);//Asignamos la langosta a la variable lobster para legibilidad
        if (lobster != null) {//Si encuentra langosta
            getWorld().removeObject(lobster); //Quitar langosta
            grow(); // Crecer
        }

        Worm worm = (Worm) getOneIntersectingObject(Worm.class);//Asignamos los worms a la variable worm para legibilidad
        if (worm != null) {//Si encuentra gusano
            getWorld().removeObject(worm); //Quitar gusano
            grow(); // Crecer
        }
    }

    
    private void grow() { // Método para crecer
        currentSize += growthRate; // Aumentar la variable tamaño para luego actualizar el tamaño real
        getImage().scale(getImage().getWidth() * currentSize / 100, getImage().getHeight() * currentSize / 100); //Conseguir la imagen y hacerla algo más grande de lo que era
        Greenfoot.playSound("whale-eat.wav"); //ASPIRADORA MOMENTO
    
    }
}
