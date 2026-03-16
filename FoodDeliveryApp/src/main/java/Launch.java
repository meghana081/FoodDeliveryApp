import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.UserDAOImpl;
import com.tap.daoimpl.RestaurantDAOImpl;
import com.tap.model.User;
import com.tap.model.Restaurant;

public class Launch {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // ================= USER OPERATIONS (COMMENTED) =================

        // UserDAOImpl userDAOImpl = new UserDAOImpl();

        // ================= RESTAURANT OPERATIONS =================

        RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();

        // ================= INSERT RESTAURANTS ======================

        Restaurant r1 = new Restaurant(
                0,
                "Food Palace",
                1,   // adminUserId (must exist in user table)
                "Hyderabad",
                "South Indian",
                4.3,
                25,
                "food1.jpg",
                true
        );

        Restaurant r2 = new Restaurant(
                0,
                "Spicy Hub",
                1,
                "Bangalore",
                "North Indian",
                4.5,
                30,
                "food2.jpg",
                true
        );

        Restaurant r3 = new Restaurant(
                0,
                "Pizza World",
                1,
                "Chennai",
                "Italian",
                4.1,
                20,
                "food3.jpg",
                true
        );

        Restaurant r4 = new Restaurant(
                0,
                "Dragon Express",
                1,
                "Mumbai",
                "Chinese",
                4.4,
                35,
                "food4.jpg",
                true
        );

        Restaurant r5 = new Restaurant(
                0,
                "BBQ Nation",
                1,
                "Delhi",
                "Barbecue",
                4.6,
                40,
                "food5.jpg",
                true
        );

        // ===== INSERT WITH RESULT PRINTING =====

        System.out.println("Insert r1 = " + restaurantDAOImpl.addRestaurant(r1));
        System.out.println("Insert r2 = " + restaurantDAOImpl.addRestaurant(r2));
        System.out.println("Insert r3 = " + restaurantDAOImpl.addRestaurant(r3));
        System.out.println("Insert r4 = " + restaurantDAOImpl.addRestaurant(r4));
        System.out.println("Insert r5 = " + restaurantDAOImpl.addRestaurant(r5));

        System.out.println("Restaurants insertion attempted ✅");

        // ================= FETCH ALL RESTAURANTS ======================

        List<Restaurant> allRestaurants = restaurantDAOImpl.getAllRestaurants();

        System.out.println("Total Restaurants: " + allRestaurants.size());

        for (Restaurant r : allRestaurants) {
            System.out.println(r);
        }

        scan.close();
    }
}