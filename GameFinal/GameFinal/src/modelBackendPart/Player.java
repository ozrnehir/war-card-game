package modelBackendPart;

import java.util.ArrayList;
import java.util.List;

public class Player {
	
	//Variables
	private String name;
	private int id;
	private List<card> cards;
	
	//Constructor
	public Player(String name, int id ){
		this.name=name;
		this.id=id;
		this.cards=new ArrayList<>();
	}
	
	

	//Setters and Getters
	public void setName(String Name) {
		this.name=Name;
	}
	public String getName() {
		return name;
	}
	
	public void setId(int Id) {
		this.id=Id;
	}
	public int getId() {
		return id;
	}
	
	//
	 public List<card> getCards() {
	        return new ArrayList<>(cards);  // Return a copy to protect encapsulation
	    }
	
	//
	public card putCard() {
		if(cards.size()==0) {
			System.out.println("NO CARDS LEFT!");
			return null;
		}
		else {
			return cards.remove(0);
		}
	}
	
	//Adding the cards which are won
	
	public void winCard(card card) {
		cards.add(card);
	}
	
	//Adding multiple cards that are won
	
	public void winCards(List<card> cards1) {
		cards.addAll(cards1);
	}
	
	//Remaining Cards
	public int remainingCards() {
		return cards.size();
	}
	
	//Checking if each player has any cards left
	
	public boolean hasCards() {
	    return  !(cards.size()==0);
	}
	
	//Display Info
	public void printInfo() {
		System.out.println("Player "+id+" (" +name+ " ) has "+ remainingCards());
	}
	

}
