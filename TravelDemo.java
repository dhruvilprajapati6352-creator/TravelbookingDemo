import java.util.Scanner;
class TravelPackage {
    String PackageName;
    String Destination;
    double baseprice;

    TravelPackage(String PackageName, String Destination, double baseprice) {
        this.PackageName = PackageName;
        this.Destination = Destination;
        this.baseprice = baseprice;
    }
    //SABHEE CLASSIS KE LIYE HAM PLUIS POINT FIND KARNA HAI..
    double calculateCost() {
        return baseprice;
    }

    void display() {
        System.out.println("PackageName :" + PackageName);
        System.out.println("Destination :" + Destination+"km");
        System.out.println(" baseprice :" + baseprice);
    }
}
class FlightPackage extends TravelPackage{
    int distance;//ISME HAME ECONOMY PREMIUM CLKASS WALA BHE KARANA HJO TO KAR SAKTE HAI ..
    FlightPackage(String PackageName,String  Destination,double baseprice,int distance){
        super(PackageName,Destination,baseprice);
        this.distance=distance;
    }
    double calculateCost() {
        double cost =baseprice+(distance*5);
        return cost;
    }
    void display(){
        super.display();
        System.out.println("F;ight Distance :"+distance+"km");
        System.out.println("Total Cost:"+ calculateCost());
    }
}
class  HotelPackage extends TravelPackage {
    double priceperinght;
    int night;//FOOD KE LIYE ADD KARNA HAI ..

    HotelPackage(String PackageName, String Destination, double baseprice, int distance, int night) {
        super(PackageName, Destination, baseprice);
        this.night = night;
        this.priceperinght = priceperinght;
    }
    double calculateCost() {
        double cost = baseprice+(night*priceperinght);
        return cost;
    }
    void display(){
        System.out.println("Price Per Night :"+priceperinght);
        System.out.println("Total night:"+night);
        System.out.println("Total Cost : "+calculateCost());
    }

}
class TourPackage extends TravelPackage{
    int days;
    boolean includGudie;
    TourPackage(String PackageName, String Destination, double baseprice,int days,boolean includGudie) {
        super(PackageName, Destination, baseprice);
        this.days = days;
        this.includGudie = includGudie;
    }
    double claculateCost(){
        double  total=baseprice+(days*1000);
        if(includGudie){
            total=total+2000;
        }
        return total;
    }
    void display(){
        super.display();
        System.out.println("Days :"+days);
        System.out.println("Guied Included:"+includGudie);
        System.out.println("Total Cost "+claculateCost());
    }
}
class TravelBookingSystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TravelPackage T = new TravelPackage("Dhruvul","230 km ",56.32);
        T.display();
    }
}
