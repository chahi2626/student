/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 *  Modified by: Chahi Ror
 * Date: May 25, 2026
 *Student Number : 991826251
 * @author srinivsi
 */
public class CardTrick {
    
  public static void main(String[] args)
{
    Card[] magicHand = new Card[7];

    for (int i=0; i<magicHand.length; i++)
    {
        Card c = new Card();

        int randomNumber = (int)(Math.random() * 13) + 1;
        c.setValue(randomNumber);

        int randomSuit = (int)(Math.random() * 4);
        c.setSuit(Card.SUITS[randomSuit]);

        magicHand[i] = c;

        System.out.println(c.getValue() + " of " + c.getSuit());
    }

    // creating user's card
    Card userCard = new Card();

    userCard.setValue(2);
    userCard.setSuit("Clubs");

    boolean found = false;

    for(int i = 0; i < magicHand.length; i++)
    {
        if(magicHand[i].getValue() == userCard.getValue() &&
           magicHand[i].getSuit().equals(userCard.getSuit()))
        {
            found = true;
        }
    }

    if(found)
    {
        System.out.println("Card found!");
    }
    else
    {
        System.out.println("Card not found.");
    }
}
}