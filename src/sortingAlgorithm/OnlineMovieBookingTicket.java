package sortingAlgorithm;

class Theater {
    String movieName;
    int totalSeats;

    Theater(String movieName, int totalSeats){
        this.movieName = movieName;
        this.totalSeats = totalSeats;
    }

    synchronized void bookSeat(String userName,int seats){
        System.out.println("Movie name : " + movieName);
       if(totalSeats>=seats){
           System.out.println("Booking confirmed for " + userName);
           totalSeats -= seats;
           System.out.println("Remaining Seat " + totalSeats);
       }else{
           System.out.println("Booking failed for " + userName + ". Not enough seats!");
       }

        System.out.println("--------------------------------");
    }
}

class User1 extends Thread{
    Theater th;
    String userName;
    int seats;

    User1(Theater th, String userName, int seats){
        this.th = th;
        this.userName = userName;
        this.seats = seats;
    }

    public void run(){
        th.bookSeat(userName,seats);
    }

}




public class OnlineMovieBookingTicket {
    public static void main(String[] args) {
        Theater t = new Theater("Avengers",50);
        User1 u1 = new User1(t,"Skand",4);
        User1 u2= new User1(t,"Radhe",5);
        User1 u3= new User1(t,"Krishna",6);
        User1 u4= new User1(t,"Jai Ho",3);

        u1.start();
        u2.start();
        u3.start();
        u4.start();

    }
}
