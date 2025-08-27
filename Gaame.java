package rizz;

import java.awt.Component;

import javax.swing.JOptionPane;

public class Gaame {
	public static void main (String [] args) {
		
		
		String mName = JOptionPane.showInputDialog("Enter Mage's name dawg: ");
		String wName = JOptionPane.showInputDialog("Enter Warrior's name dawg: ");
		
		
		Mage mage = new Mage(mName);
		Warrior warrior = new Warrior(wName);
		
		JOptionPane.showMessageDialog(null, "Game starts!");
		
		boolean mageTurn = true;
		
		while(mage.isAlive() && warrior.isAlive()) {
			if(mageTurn) {
				String move = JOptionPane.showInputDialog(mage.getName() + "1. First Form\n 2.Fourth Form\n 3.Ninth Form");
				int damage = 0;
				
				switch(move) {
				case "1":
					damage = mage.attack();
					break;
				case "2":
					damage = mage.specialMove();
					break;
				case "3": 
					damage = mage.secretPower();
					default: 
					JOptionPane.showMessageDialog(null, "Invalid move dawg!");
				
				}
					warrior.takeDamage(damage);
			}
			else {
				String move = JOptionPane.showInputDialog(
	                    warrior.getName() + "1. First Form\n2. Sixth Form\n3. Eleventh Form"
	                );
				int damage = 0;
                switch (move) {
                    case "1": damage = warrior.attack();
                    break;
                    case "2": damage = warrior.specialMove();
                    break;
                    case "3": damage = warrior.secretPower();
                    break;
                    default: JOptionPane.showMessageDialog(null, "Invalid move dawg!");
                }
                mage.takeDamage(damage);
            }
			 JOptionPane.showMessageDialog(null,
	                    mage.getName() + " HP: " + mage.getHP() + "\n" +
	                    warrior.getName() + " HP: " + warrior.getHP());

	            mageTurn = !mageTurn; 
			}
		if (mage.isAlive()) {
			JOptionPane.showMessageDialog(null, "si" + mage.getName() + "ang nadaug");
	} else {

		JOptionPane.showMessageDialog(null, "si" + warrior.getName() + "ang nadaug");
	
		
		}
	}

}
