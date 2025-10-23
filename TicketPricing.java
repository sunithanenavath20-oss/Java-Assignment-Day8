package com.codegnan.conditionalStmts;
public class TicketPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				String passengerType = "Adult";
				String bookingType   = "early";
			    boolean isMemberShip = true;
				double basePrice = 5000.0;
		//passenger type discount,
				if(passengerType.equalsIgnoreCase("child")) {
					 basePrice *=0.5;
				}else {
					if(passengerType.equalsIgnoreCase("senior")) {
						basePrice *= 0.8;
					}else {
						if(passengerType.equalsIgnoreCase("adult")) {
							//no Discount
						}else {
							System.out.println("invalid passenger Type");
							return;
						}
					}
				}
				//booking time adjustment
				if(bookingType.equalsIgnoreCase("early")){
					basePrice *= 0.9;
					}else {
						if(bookingType.equalsIgnoreCase("normal")) {
							//no discount
						}else {
							if(bookingType.equalsIgnoreCase("last-minute")) {
								basePrice *= 1.2;
							}else {
								System.out.println("invalid booking time");
								return;
							}
						}
						if(isMemberShip) {
							basePrice *=0.95;
						}
						System.out.println("final ticket price: "+baseprice);
					}
						
				}

}
