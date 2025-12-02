/*
 * Template JAVA User Interface
 * =============================
 *
 * Database Management Systems
 * Department of Computer Science  &  Engineering
 * University of California - Riverside
 *
 * Target DBMS: 'Postgres'
 *
 */


import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * This class defines a simple embedded SQL utility class that is designed to
 * work with PostgreSQL JDBC drivers.
 *
 */
public class DBProject {

   // reference to physical database connection.
   private Connection _connection = null;

   // handling the keyboard inputs through a BufferedReader
   // This variable can be global for convenience.
   static BufferedReader in = new BufferedReader(
                                new InputStreamReader(System.in));

   /**
    * Creates a new instance of DBProject
    *
    * @param hostname the MySQL or PostgreSQL server hostname
    * @param database the name of the database
    * @param username the user name used to login to the database
    * @param password the user login password
    * @throws java.sql.SQLException when failed to make a connection.
    */
   public DBProject (String dbname, String dbport, String user, String passwd) throws SQLException {

      System.out.print("Connecting to database...");
      try{
         // constructs the connection URL
         String url = "jdbc:postgresql://localhost:" + dbport + "/" + dbname;
         System.out.println ("Connection URL: " + url + "\n");

         // obtain a physical connection
         this._connection = DriverManager.getConnection(url, user, passwd);
         System.out.println("Done");
      }catch (Exception e){
         System.err.println("Error - Unable to Connect to Database: " + e.getMessage() );
         System.out.println("Make sure you started postgres on this machine");
         System.exit(-1);
      }//end catch
   }//end DBProject

   /**
    * Method to execute an update SQL statement.  Update SQL instructions
    * includes CREATE, INSERT, UPDATE, DELETE, and DROP.
    *
    * @param sql the input SQL string
    * @throws java.sql.SQLException when update failed
    */
   public void executeUpdate (String sql) throws SQLException {
      // creates a statement object
      Statement stmt = this._connection.createStatement ();

      // issues the update instruction
      stmt.executeUpdate (sql);

      // close the instruction
      stmt.close ();
   }//end executeUpdate

   /**
    * Method to execute an input query SQL instruction (i.e. SELECT).  This
    * method issues the query to the DBMS and outputs the results to
    * standard out.
    *
    * @param query the input query string
    * @return the number of rows returned
    * @throws java.sql.SQLException when failed to execute the query
    */
   public int executeQuery (String query) throws SQLException {
      // creates a statement object
      Statement stmt = this._connection.createStatement ();

      // issues the query instruction
      ResultSet rs = stmt.executeQuery (query);

      /*
       ** obtains the metadata object for the returned result set.  The metadata
       ** contains row and column info.
       */
      ResultSetMetaData rsmd = rs.getMetaData ();
      int numCol = rsmd.getColumnCount ();
      int rowCount = 0;

      // iterates through the result set and output them to standard out.
      boolean outputHeader = true;
      while (rs.next()){
	 if(outputHeader){
	    for(int i = 1; i <= numCol; i++){
		System.out.print(rsmd.getColumnName(i) + "\t");
	    }
	    System.out.println();
	    outputHeader = false;
	 }
         for (int i=1; i<=numCol; ++i)
            System.out.print (rs.getString (i) + "\t");
         System.out.println ();
         ++rowCount;
      }//end while
      stmt.close ();
      return rowCount;
   }//end executeQuery

   /**
    * Method to close the physical connection if it is open.
    */
   public void cleanup(){
      try{
         if (this._connection != null){
            this._connection.close ();
         }//end if
      }catch (SQLException e){
         // ignored.
      }//end try
   }//end cleanup

   /**
    * The main execution method
    *
    * @param args the command line arguments this inclues the <mysql|pgsql> <login file>
    */
   public static void main (String[] args) {
      if (args.length != 3) {
         System.err.println (
            "Usage: " +
            "java [-classpath <classpath>] " +
            DBProject.class.getName () +
            " <dbname> <port> <user>");
         return;
      }//end if
      
      Greeting();
      DBProject esql = null;
      try{
         // use postgres JDBC driver.
         Class.forName ("org.postgresql.Driver").newInstance ();
         // instantiate the DBProject object and creates a physical
         // connection.
         String dbname = args[0];
         String dbport = args[1];
         String user = args[2];
         esql = new DBProject (dbname, dbport, user, "");

         boolean keepon = true;
         while(keepon) {
            // These are sample SQL statements
				System.out.println("MAIN MENU");
				System.out.println("---------");
				System.out.println("1. Add new customer");
				System.out.println("2. Add new room");
				System.out.println("3. Add new maintenance company");
				System.out.println("4. Add new repair");
				System.out.println("5. Add new Booking"); 
				System.out.println("6. Assign house cleaning staff to a room");
				System.out.println("7. Raise a repair request");
				System.out.println("8. Get number of available rooms");
				System.out.println("9. Get number of booked rooms");
				System.out.println("10. Get hotel bookings for a week");
				System.out.println("11. Get top k rooms with highest price for a date range");
				System.out.println("12. Get top k highest booking price for a customer");
				System.out.println("13. Get customer total cost occurred for a given date range"); 
				System.out.println("14. List the repairs made by maintenance company");
				System.out.println("15. Get top k maintenance companies based on repair count");
				System.out.println("16. Get number of repairs occurred per year for a given hotel room");
				System.out.println("17. < EXIT");

            switch (readChoice()){
				   case 1: addCustomer(esql); break;
				   case 2: addRoom(esql); break;
				   case 3: addMaintenanceCompany(esql); break;
				   case 4: addRepair(esql); break;
				   case 5: bookRoom(esql); break;
				   case 6: assignHouseCleaningToRoom(esql); break;
				   case 7: repairRequest(esql); break;
				   case 8: numberOfAvailableRooms(esql); break;
				   case 9: numberOfBookedRooms(esql); break;
				   case 10: listHotelRoomBookingsForAWeek(esql); break;
				   case 11: topKHighestRoomPriceForADateRange(esql); break;
				   case 12: topKHighestPriceBookingsForACustomer(esql); break;
				   case 13: totalCostForCustomer(esql); break;
				   case 14: listRepairsMade(esql); break;
				   case 15: topKMaintenanceCompany(esql); break;
				   case 16: numberOfRepairsForEachRoomPerYear(esql); break;
				   case 17: keepon = false; break;
				   default : System.out.println("Unrecognized choice!"); break;
            }//end switch
         }//end while
      }catch(Exception e) {
         System.err.println (e.getMessage ());
      }finally{
         // make sure to cleanup the created table and close the connection.
         try{
            if(esql != null) {
               System.out.print("Disconnecting from database...");
               esql.cleanup ();
               System.out.println("Done\n\nBye !");
            }//end if
         }catch (Exception e) {
            // ignored.
         }//end try
      }//end try
   }//end main
   
   public static void Greeting(){
      System.out.println(
         "\n\n*******************************************************\n" +
         "              User Interface      	               \n" +
         "*******************************************************\n");
   }//end Greeting

   /*
    * Reads the users choice given from the keyboard
    * @int
    **/
   public static int readChoice() {
      int input;
      // returns only if a correct value is given.
      do {
         System.out.print("Please make your choice: ");
         try { // read the integer, parse it and break.
            input = Integer.parseInt(in.readLine());
            break;
         }catch (Exception e) {
            System.out.println("Your input is invalid!");
            continue;
         }//end try
      }while (true);
      return input;
   }//end readChoice

   
   public static void addCustomer(DBProject esql){
	   while (true) {
         try {
            int customerID = readInt("\tEnter customer ID (numeric): ");
            String fName   = readString("\tEnter first name: ");
            String lName   = readString("\tEnter last name: ");
            String address = readString("\tEnter address: ");
            long phNo      = readLong("\tEnter phone number (numeric): ");
            String dob     = readString("\tEnter DOB (YYYY-MM-DD): ");

            String gender;
            while (true) {
               gender = readString("\tEnter gender (Male/Female/Other): ");
               if (gender.equalsIgnoreCase("Male") ||
                  gender.equalsIgnoreCase("Female") ||
                  gender.equalsIgnoreCase("Other")) {
                  break;
               }
               System.out.println("Invalid gender. Please type Male, Female, or Other.");
            }

            String sql = String.format(
               "INSERT INTO Customer(customerID, fName, lName, Address, phNo, DOB, gender) " +
               "VALUES (%d, '%s', '%s', '%s', %d, '%s', '%s');",
               customerID,
               fName.replace("'", "''"),
               lName.replace("'", "''"),
               address.replace("'", "''"),
               phNo,
               dob,
               gender.substring(0,1).toUpperCase() + gender.substring(1).toLowerCase()
            );

            esql.executeUpdate(sql);
            System.out.println("Customer added successfully.");
            break;

            } catch (SQLException e) {
               System.err.println("Database error: " + e.getMessage());
               if (!askYesNo("Do you want to try entering the customer again? (y/n): ")) {
                  break;
               }
            }
         }
   }//end addCustomer

   public static void addRoom(DBProject esql){
	   try {
         int bID       = readInt("\tEnter booking ID (numeric): ");
         int customer  = readInt("\tEnter customer ID (numeric): ");
         int hotelID   = readInt("\tEnter hotelID (numeric): ");
         int roomNo    = readInt("\tEnter room number (numeric): ");
         String date   = readDate("\tEnter booking date (YYYY-MM-DD): ");
         int people    = readInt("\tEnter number of people (numeric): ");
         double price  = readDouble("\tEnter price (numeric, e.g., 199.99): ");

         //Check customer exists
         String checkCust = "SELECT COUNT(*) FROM Customer WHERE customerID = " + customer;
         if (esql.executeQuery(checkCust) == 0) {
            System.out.println("Error: customer " + customer + " does not exist.");
            return;
         }

         //Check room exists
         String checkRoom =
            "SELECT COUNT(*) FROM Room WHERE hotelID = " + hotelID +
            " AND roomNo = " + roomNo;
         if (esql.executeQuery(checkRoom) == 0) {
            System.out.println("Error: room " + roomNo + " at hotel " + hotelID + " does not exist.");
            return;
         }

         //Check room is not already booked for that date
         String checkBooked =
            "SELECT COUNT(*) FROM Booking WHERE hotelID = " + hotelID +
            " AND roomNo = " + roomNo +
            " AND bookingDate = '" + date + "'";
         int alreadyBooked = esql.executeQuery(checkBooked);
         if (alreadyBooked > 0) {
            System.out.println("Error: room " + roomNo + " at hotel " + hotelID +
                               " is already booked on " + date + ".");
            return;
         }

         //Insert booking
         String insert =
            "INSERT INTO Booking(bID, customer, hotelID, roomNo, bookingDate, noOfPeople, price) " +
            "VALUES (" + bID + ", " + customer + ", " + hotelID + ", " + roomNo +
            ", '" + date + "', " + people + ", " + price + ")";
         esql.executeUpdate(insert);
         System.out.println("Booking created successfully.");

      } catch (SQLException e) {
        System.out.println("Could not create booking: " + e.getMessage());
      } catch (Exception e) {
        System.out.println("Unexpected error: " + e.getMessage());
      }
   }//end addRoom

   public static void addMaintenanceCompany(DBProject esql){
      try {
         System.out.print("\tEnter company ID (numeric): ");
         String cmpID = in.readLine();

         System.out.print("\tEnter company name: ");
         String name = in.readLine();

         System.out.print("\tEnter company address: ");
         String address = in.readLine();

         System.out.print("\tIs the company certified? (true/false): ");
         String isCertified = in.readLine(); // PostgreSQL accepts true/false

         String query =
            "INSERT INTO MaintenanceCompany (cmpID, name, address, isCertified) " +
            "VALUES (" + cmpID + ", '" + name + "', '" + address + "', " + isCertified + ");";

         esql.executeUpdate(query);
         System.out.println("Maintenance company successfully added.");
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end addMaintenanceCompany

   public static void addRepair(DBProject esql){
	   try {
         System.out.print("\tEnter repair ID (numeric): ");
         String rID = in.readLine();

         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         System.out.print("\tEnter room number (numeric): ");
         String roomNo = in.readLine();

         System.out.print("\tEnter maintenance company ID (numeric): ");
         String mCompany = in.readLine();

         System.out.print("\tEnter repair date (YYYY-MM-DD): ");
         String repairDate = in.readLine();

         System.out.print("\tEnter repair description: ");
         String description = in.readLine();

         System.out.print("\tEnter repair type (e.g., 'Plumbing', 'Electrical'): ");
         String repairType = in.readLine();

         String query =
            "INSERT INTO Repair (rID, hotelID, roomNo, mCompany, repairDate, description, repairType) " +
            "VALUES (" + rID + ", " + hotelID + ", " + roomNo + ", " + mCompany + ", '" +
                     repairDate + "', '" + description + "', '" + repairType + "');";

         esql.executeUpdate(query);
         System.out.println("Repair successfully added.");
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end addRepair

   public static void bookRoom(DBProject esql){
	   try {
      System.out.print("\tEnter booking ID (numeric): ");
      int bid = Integer.parseInt(in.readLine());

      System.out.print("\tEnter customer ID (numeric): ");
      int customer = Integer.parseInt(in.readLine());

      System.out.print("\tEnter hotelID (numeric): ");
      int hotelID = Integer.parseInt(in.readLine());

      System.out.print("\tEnter room number (numeric): ");
      int roomNo = Integer.parseInt(in.readLine());

      System.out.print("\tEnter number of people (numeric): ");
      int numPeople = Integer.parseInt(in.readLine());

      System.out.print("\tEnter price (numeric, e.g., 199.99): ");
      float price = Float.parseFloat(in.readLine());

      // Now we loop on the *date* only
      while (true) {
         System.out.print("\tEnter booking date (YYYY-MM-DD) (or q to cancel): ");
         String bookingDate = in.readLine();

         if (bookingDate.equalsIgnoreCase("q")) {
            System.out.println("\tBooking cancelled. Returning to main menu.");
            return;
         }

         String query = String.format(
            "INSERT INTO Booking (bID, customer, hotelID, roomNo, bookingDate, noOfPeople, price) " +
            "VALUES (%d, %d, %d, %d, '%s', %d, %f);",
            bid, customer, hotelID, roomNo, bookingDate, numPeople, price
         );

         try {
            esql.executeUpdate(query);
            System.out.println("\tBooking created successfully!");
            return; // success → leave method → back to menu
         } catch (Exception e) {
            String msg = e.getMessage();
            // This is the message from your trigger:
            // "Room X at hotel Y is already booked on Z"
            if (msg != null && msg.contains("already booked")) {
               System.out.println("\tThat room is already booked on that date.");
               System.out.println("\tPlease try a different date.");
               // loop again and ask for a new date
            } else {
               System.err.println("\tError: " + msg);
               System.out.println("\tReturning to main menu.");
               return;
            }
         }
      }

      } catch (Exception e) {
      System.err.println(e.getMessage());
      }
   }//end bookRoom

   public static void assignHouseCleaningToRoom(DBProject esql){
	   try {
         System.out.print("\tEnter assignment ID (numeric): ");
         String asgID = in.readLine();

         System.out.print("\tEnter staff SSN (numeric): ");
         String staffID = in.readLine();

         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         System.out.print("\tEnter room number (numeric): ");
         String roomNo = in.readLine();

         String query =
            "INSERT INTO Assigned (asgID, staffID, hotelID, roomNo) " +
            "VALUES (" + asgID + ", " + staffID + ", " + hotelID + ", " + roomNo + ");";

         esql.executeUpdate(query);
         System.out.println("Staff successfully assigned to room.");
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end assignHouseCleaningToRoom
   
   public static void repairRequest(DBProject esql){
	   try {
         System.out.print("\tEnter request ID (numeric): ");
         String reqID = in.readLine();

         System.out.print("\tEnter manager SSN (numeric): ");
         String managerID = in.readLine();

         System.out.print("\tEnter repair ID (numeric, existing in Repair): ");
         String repairID = in.readLine();

         System.out.print("\tEnter request date (YYYY-MM-DD): ");
         String requestDate = in.readLine();

         System.out.print("\tEnter request description: ");
         String description = in.readLine();

         String query =
            "INSERT INTO Request (reqID, managerID, repairID, requestDate, description) " +
            "VALUES (" + reqID + ", " + managerID + ", " + repairID + ", '" +
                     requestDate + "', '" + description + "');";

         esql.executeUpdate(query);
         System.out.println("Repair request successfully created.");
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end repairRequest
   
   public static void numberOfAvailableRooms(DBProject esql){
	   try {
         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         String query =
            "SELECT COUNT(*) AS num_available " +
            "FROM Room r " +
            "WHERE r.hotelID = " + hotelID + " " +
            "AND NOT EXISTS ( " +
            "   SELECT 1 FROM Booking b " +
            "   WHERE b.hotelID = r.hotelID AND b.roomNo = r.roomNo " +
            ");";

         esql.executeQuery(query); // prints header + count
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }

   }//end numberOfAvailableRooms
   
   public static void numberOfBookedRooms(DBProject esql){
	   try {
         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         String query =
            "SELECT COUNT(*) AS num_booked " +
            "FROM ( " +
            "   SELECT DISTINCT hotelID, roomNo " +
            "   FROM Booking " +
            "   WHERE hotelID = " + hotelID +
            ") AS booked_rooms;";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end numberOfBookedRooms
   
   public static void listHotelRoomBookingsForAWeek(DBProject esql){
	   try {
         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         System.out.print("\tEnter start date (YYYY-MM-DD): ");
         String startDate = in.readLine();

         String query =
            "SELECT b.bID, b.roomNo, b.bookingDate, b.noOfPeople, b.price " +
            "FROM Booking b " +
            "WHERE b.hotelID = " + hotelID + " " +
            "AND b.bookingDate >= '" + startDate + "'::date " +
            "AND b.bookingDate <  '" + startDate + "'::date + INTERVAL '7 days' " +
            "ORDER BY b.bookingDate, b.roomNo;";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end listHotelRoomBookingsForAWeek
   
   public static void topKHighestRoomPriceForADateRange(DBProject esql){
	   try {
         System.out.print("\tEnter K (numeric): ");
         String k = in.readLine();

         System.out.print("\tEnter start date (YYYY-MM-DD): ");
         String startDate = in.readLine();

         System.out.print("\tEnter end date (YYYY-MM-DD): ");
         String endDate = in.readLine();

         String query =
            "SELECT b.hotelID, b.roomNo, MAX(b.price) AS max_price " +
            "FROM Booking b " +
            "WHERE b.bookingDate >= '" + startDate + "'::date " +
            "AND   b.bookingDate <= '" + endDate + "'::date " +
            "GROUP BY b.hotelID, b.roomNo " +
            "ORDER BY max_price DESC " +
            "LIMIT " + k + ";";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end topKHighestRoomPriceForADateRange
   
   public static void topKHighestPriceBookingsForACustomer(DBProject esql){
	   try {
         System.out.print("\tEnter customer first name: ");
         String fName = in.readLine();

         System.out.print("\tEnter customer last name: ");
         String lName = in.readLine();

         System.out.print("\tEnter K (numeric): ");
         String k = in.readLine();

         String query =
            "SELECT b.bID, b.hotelID, b.roomNo, b.bookingDate, b.price " +
            "FROM Booking b " +
            "JOIN Customer c ON b.customer = c.customerID " +
            "WHERE c.fName = '" + fName + "' " +
            "AND   c.lName = '" + lName + "' " +
            "ORDER BY b.price DESC " +
            "LIMIT " + k + ";";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end topKHighestPriceBookingsForACustomer
   
   public static void totalCostForCustomer(DBProject esql){
	   try {
         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         System.out.print("\tEnter customer first name: ");
         String fName = in.readLine();

         System.out.print("\tEnter customer last name: ");
         String lName = in.readLine();

         System.out.print("\tEnter start date (YYYY-MM-DD): ");
         String startDate = in.readLine();

         System.out.print("\tEnter end date (YYYY-MM-DD): ");
         String endDate = in.readLine();

         String query =
            "SELECT SUM(b.price) AS total_cost " +
            "FROM Booking b " +
            "JOIN Customer c ON b.customer = c.customerID " +
            "WHERE b.hotelID = " + hotelID + " " +
            "AND   c.fName = '" + fName + "' " +
            "AND   c.lName = '" + lName + "' " +
            "AND   b.bookingDate >= '" + startDate + "'::date " +
            "AND   b.bookingDate <= '" + endDate + "'::date;";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end totalCostForCustomer
   
   public static void listRepairsMade(DBProject esql){
	   try {
         System.out.print("\tEnter maintenance company name: ");
         String name = in.readLine();

         String query =
            "SELECT r.rID, r.repairType, r.hotelID, r.roomNo, r.repairDate, r.description " +
            "FROM Repair r " +
            "JOIN MaintenanceCompany m ON r.mCompany = m.cmpID " +
            "WHERE m.name = '" + name + "' " +
            "ORDER BY r.repairDate;";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }

   }//end listRepairsMade
   
   public static void topKMaintenanceCompany(DBProject esql){
	   try {
         System.out.print("\tEnter K (numeric): ");
         String k = in.readLine();

         String query =
            "SELECT m.name, COUNT(*) AS repair_count " +
            "FROM Repair r " +
            "JOIN MaintenanceCompany m ON r.mCompany = m.cmpID " +
            "GROUP BY m.name " +
            "ORDER BY repair_count DESC " +
            "LIMIT " + k + ";";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end topKMaintenanceCompany
   
   public static void numberOfRepairsForEachRoomPerYear(DBProject esql){
	   try {
         System.out.print("\tEnter hotelID (numeric): ");
         String hotelID = in.readLine();

         System.out.print("\tEnter room number (numeric): ");
         String roomNo = in.readLine();

         String query =
            "SELECT EXTRACT(YEAR FROM repairDate) AS year, COUNT(*) AS repair_count " +
            "FROM Repair " +
            "WHERE hotelID = " + hotelID + " " +
            "AND   roomNo = " + roomNo + " " +
            "GROUP BY year " +
            "ORDER BY year;";

         esql.executeQuery(query);
      } catch (Exception e) {
         System.err.println(e.getMessage());
      }
   }//end listRepairsMade

   public static int readInt(String prompt) {
      while (true) {
         try {
            System.out.print(prompt);
            String line = in.readLine();
            return Integer.parseInt(line.trim());
         } catch (Exception e) {
            System.out.println("  Invalid number, please try again.");
         }
      }
   }

   private static long readLong(String prompt) {
      while (true) {
         try {
            System.out.print(prompt);
            String line = in.readLine();
            return Long.parseLong(line.trim());
         } catch (Exception e) {
         System.out.println("Invalid number, please try again.");
         }
      }
   }

   public static double readDouble(String prompt) {
      while (true) {
         try {
            System.out.print(prompt);
            String line = in.readLine();
            return Double.parseDouble(line.trim());
         } catch (Exception e) {
            System.out.println("  Invalid number (e.g. 199.99), please try again.");
         }
      }
   }
   public static String readNonEmptyString(String prompt) {
      while (true) {
         try {
            System.out.print(prompt);
            String line = in.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
         } catch (Exception e) {
            // ignore
         }
        System.out.println("  Input cannot be empty, please try again.");
      }
   }

   public static String readGender(String prompt) {
      while (true) {
        String g = readNonEmptyString(prompt);
        g = g.trim();
        if (g.equalsIgnoreCase("Male"))   return "Male";
        if (g.equalsIgnoreCase("Female")) return "Female";
        if (g.equalsIgnoreCase("Other"))  return "Other";
        System.out.println("  Please enter Male, Female, or Other.");
      
      }
   }

   public static String readDate(String prompt) {
      while (true) {
        String d = readNonEmptyString(prompt);
        if (d.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return d;
         }
        System.out.println("  Please use format YYYY-MM-DD (e.g., 2025-12-01).");
      }
   }
   private static String readString(String prompt) {
   while (true) {
      try {
         System.out.print(prompt);
         String line = in.readLine();
         if (line != null) {
            line = line.trim();
         }
         if (line != null && !line.isEmpty()) {
            return line;
         }
         System.out.println("Input cannot be empty, please try again.");
      } catch (Exception e) {
         System.out.println("Error reading input, please try again.");
      }
      }
   }
   private static boolean askYesNo(String prompt) {
   while (true) {
      try {
         System.out.print(prompt);
         String line = in.readLine();
         if (line == null) {
            System.out.println("Please answer y or n.");
            continue;
         }
         line = line.trim().toLowerCase();
         if (line.equals("y") || line.equals("yes")) {
            return true;
         } else if (line.equals("n") || line.equals("no")) {
            return false;
         } else {
            System.out.println("Please answer y or n.");
         }
      } catch (Exception e) {
         System.out.println("Error reading input, please answer y or n.");
      }
      }
   }
}//end DBProject
