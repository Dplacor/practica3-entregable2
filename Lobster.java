import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * David Pla Cortés
 * Pavel Naumov Mogylko
 * La langosta se mueve un poco más rápido que el cangrejo, cambia de dirección muy de vez en cuando y si se choca con el borde del escenario se da la vuelta
 * Si choca con el cangrejo te come y pierdes, hace un sonido
 * Si choca con un gusano se lo come y aumenta el contador de la langosta
 */
public class Lobster extends Actor
{
    public void act()
    {
        move(4);//La langosta se mueve más rápido que el cangrejo
        if (Greenfoot.getRandomNumber(100) < 10) {//Con un porcentaje del 10%
            turn(Greenfoot.getRandomNumber(90) - 45);//Que gire 
        }
        if (isAtEdge()) {//Si choca con el borde del escenario
            turn(180);//Que de media vuelta
        }

        Crab crab = (Crab) getOneIntersectingObject(Crab.class);//Asignamos el cangrejo a la variable crab para que el código sea legible 
        if (crab != null) { //Si se ha encontrado cangrejo
            getWorld().removeObject(crab); //Se borra cangrejo
            Greenfoot.playSound("lobster-eats.wav"); //Langosta sonido de comer cangrejo
            ((CrabWorld) getWorld()).endGame("¡¡Perdiste!! Te comió la langosta"); //Mensaje de que has perdido
            return;
        }

        
        Worm worm = (Worm) getOneIntersectingObject(Worm.class);//Asignamos el gusano a la variable worm para que el código sea legible 
        if (worm != null) { //Si se ha encontrado worm
            ((CrabWorld) getWorld()).incrementLobsterScore(); //Se aumenta el tamaño de gusanos comidos
            getWorld().removeObject(worm);//Se borra al gusano
            Greenfoot.playSound("lobster-eats-worm.wav");//Langosta ñam sonido de comer gusano
        }
    }
}
