
void main(String [] args) {
    //test1
//    String seatnumber = "l12500";
//    String gate = "1a";
//    String flightID = "P12410";
//    String destination = "London";
//    BoardingPass boardingPass = new BoardingPass(seatnumber, gate);
//    Flight flight = new Flight(seatnumber, gate, flightID, destination);
//    System.out.println(boardingPass.toString() + "\n" + flight.getFlightID() + "\n" + flight.getDestination());
    //test2
//    String brand = "Samsung";
//    String isPowerOn = "On";
//    SmartDevice device = new SmartDevice(brand, isPowerOn);
//    Hub<SmartDevice> hub = new Hub<>();
//    System.out.println(hub.statusReport());
//    System.out.println("Retrieved brand: " + device.getBrand());
    //test3
    Book book1 = new Book(" O'tgan kunlar", "Abdulla Qodiriy");
    Professor prof = new Professor("Odilbek");
    LibrarySystem library = new LibrarySystem();
    library.checkout(prof, book1);
}


