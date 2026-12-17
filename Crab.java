import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * David Pla Cortés
 * Pavel Naumov Mogylko
 * El cangrejo se mueve, cambia de dirección al presionar las flechas de derecha e izquierda
 * Cuando choca con un gusano se lo come y aumenta el contador de gusanos comidos, emite un sonido 
 * Si el gusano comido es un gusano especial, aumenta el tiempo de juego
 */
public class Crab extends Actor
{
    public void act() 
    {
        move(3);//El cangrejo se mueve a velocidad normal
        if (Greenfoot.isKeyDown("left")) turn(-3);//El cangrejo gira en sentido de las agujas del reloj
        if (Greenfoot.isKeyDown("right")) turn(3);//El cangrejo gira en sentido contrario a las agujas del reloj
        Worm worm = (Worm) getOneIntersectingObject(Worm.class);//Asigno gusano a la variable gusano para mejor legibilidad
        if (worm != null) {//Si se encuentra gusano
            getWorld().removeObject(worm); //Quitar gusano
            Greenfoot.playSound("eating.wav"); //Ñam sonido
            ((CrabWorld) getWorld()).incrementCrabScore(); //Actualizar contador

            

            
            
        }
    }
}

