import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Elecbike{
    private String bikeId;
    private String brand;
    private String model;
    private double baseprice;
    private boolean isAvailable;

    public Elecbike(String bikeId, String brand, String model, double baseprice) {
        this.bikeId = bikeId;
        this.brand = brand;
        this.model = model;
        this.baseprice = baseprice;
        this.isAvailable = true;

    }
    public String getbikeId(){
        return bikeId;
    }
    public String getBrand(){
        return brand;
    }
    public String getmodel(){
        return model;
    }
    public double CalculatePrice(int rentalDays){
        return baseprice * rentalDays;
    }
    public boolean isAvailable(){
        return isAvailable;
    }
    public void rent(){
        isAvailable = false;
    }

    public void returnElecbike() {
    }
}

class Customer{
    private String customerId;
    private String name;

    public Customer (String customerId, String name){
        this.customerId = customerId;
        this.name = name;
    }
    public String getcustomerId(){
        return customerId;
    }
    public String getname(){
        return name;
    }
}

class Rental{
    private Elecbike elecbike;
    private Customer customer;
    private int days;

    public Rental(Elecbike elecbike,Customer customer, int days){
        this.elecbike = elecbike;
        this.customer = customer;
        this.days = days;

    }
    public Elecbike getelecbike(){
        return elecbike;
    }
    public Customer getcustomer(){
        return customer;
    }
    public int getdays(){
        return days;
    }
}

class BikzRentals{
    private List<Elecbike>elecbikes;
    private List<Customer>customers;
    private List<Rental>rentals;

    public BikzRentals(){
        elecbikes = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }
    public void addElecbike(Elecbike elecbike){
        elecbikes.add(elecbike);
    }
    public void addCustomer(Customer customer){
        customers.add(customer);
    }

    public void rentElecbike(Elecbike elecbike, Customer customer, int days){
        if(elecbike.isAvailable()){
            elecbike.rent();
            rentals.add(new Rental(elecbike,customer,days));
        }
        else{
            System.out.println("Electrical Bike is currently not available");
        }
    }

    public void returnElecbike(Elecbike elecbike){
        
        elecbike.returnElecbike();
        Rental rentalToRemove = null;
        for(Rental rental : rentals){
            if(rental.getelecbike() == elecbike ){
                rentalToRemove = rental;
                break;
            }
        }
        if (rentalToRemove != null){
            rentals.remove(rentalToRemove);
            System.out.println("Electric Bike returned successfully.");
        }
        else{
            System.out.println("Electric Bike was not rented");
        }
    }

    public void menu(){
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("===Bikz Rentals===");
            System.out.println("1.Rent an Electric Bike");
            System.out.println("2.Return an Electric Bike");
            System.out.println("3.Exit");
            System.out.println("Enter your Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if(choice==1){
                System.out.println("\n== Rent an Electric Bike ==\n");
                System.out.println("Enter your name: ");
                String customerName = scanner.nextLine();

                System.out.println("\nAvailable Bikes:");
                for(Elecbike elecbike : elecbikes){
                    if(elecbike.isAvailable()){
                        System.out.println(elecbike.getbikeId()+" - "+elecbike.getBrand()+" "+elecbike.getmodel());
                    }
                }
                System.out.println("\nEnter the electric bike you want to rent: ");
                String bikeId = scanner.nextLine();

                System.out.println("Enter the number the number of days for rental: ");
                int rentalDays = scanner.nextInt();
                scanner.nextLine();

                Customer newCustomer = new Customer("CUS" + (customers.size() + 1),customerName);
                addCustomer(newCustomer);

                Elecbike selectedElecbike = null;
                for (Elecbike elecbike: elecbikes){
                    if (elecbike.getbikeId().equals(bikeId) && elecbike.isAvailable()){
                        selectedElecbike = elecbike;
                        break;
                    }
                }

                if (selectedElecbike != null){
                    double totalPrice = selectedElecbike.CalculatePrice(rentalDays);
                    System.out.println("\n== Rental Information ==\n");
                    System.out.println("Customer ID: " + newCustomer.getcustomerId());
                    System.out.println("Customer Name: " + newCustomer.getname());
                    System.out.println("Bike: " + selectedElecbike.getBrand() + " " + selectedElecbike.getmodel());
                    System.out.println("Rental Days: " + rentalDays);
                    System.out.printf("Total Price: $%.2f%n", totalPrice);

                    System.out.println("\nConfirm Rental (Y/N): ");
                    String confirm = scanner.nextLine();

                    if(confirm.equalsIgnoreCase("Y")){
                        rentElecbike(selectedElecbike, newCustomer , rentalDays);
                        System.out.println("\nElectric Bike rented successfully");
                    }
                    else{
                        System.out.println("\nRental Cancelled.");
                    }
                }
                else{
                    System.out.println("\nInvalid Electric bike or selection not available for rent");
                }
            }
            else if(choice==2){
                System.out.println("\n== Return an Electric Bike ==\n");
                System.out.println("Enter an Electric Bike ID you want to return: ");
                String bikeId = scanner.nextLine();

                Elecbike elecbikeToReturn = null;
                for (Elecbike elecbike: elecbikes){
                    if (elecbike.getbikeId().equals(bikeId) && !elecbike.isAvailable()){
                        elecbikeToReturn = elecbike;
                        break;
                    }
                }

                if(elecbikeToReturn != null){
                    Customer customer = null;
                    for (Rental rental: rentals){
                        if(rental.getelecbike() == elecbikeToReturn){
                            customer = rental.getcustomer();
                            break;
                        }
                    }
                    if (customer != null){
                        returnElecbike(elecbikeToReturn);
                        System.out.println("Electric Bike returned successfully by " + customer.getname());
                    }
                    else{
                        System.out.println("Electric bike wasn't rented or rental information is missing.");
                    }
                }
                else{
                    System.out.println("Invalid Bike ID or bike isn't rented");
                }
            }
            else if(choice==3){
                break;
            }
            else {
                System.out.println("Invalid choice . Please enter a valid option");
            }
        }
        System.out.println("\nThank you for using the Bikz Rental Systems!");
    }
}

public class Main{
    public static void main(String[] args){
        BikzRentals rentalSystem = new BikzRentals();

        Elecbike elecbike1 = new Elecbike("B001" , "Toyota", "Camry" , 100);
        Elecbike elecbike2 = new Elecbike("B002" , "HOnda", "Accord" , 120);
        rentalSystem.addElecbike(elecbike1);
        rentalSystem.addElecbike(elecbike2);

        rentalSystem.menu();
    }
}

