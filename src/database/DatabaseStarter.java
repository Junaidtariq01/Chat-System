package database;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;

public class DatabaseStarter {

    public static void startMySQL() {

        try {

            // Check if DB is already running
            Connection con = DBConnection.getConnection();

            if (con != null) {
                con.close();
                System.out.println("Database running.");
                return;
            }

        } catch (Exception e) {

            System.out.println("Database not running. Attempting to start MySQL...");
        }

        try {

            ProcessBuilder pb = new ProcessBuilder(
                    "cmd",
                    "/c",
                    "net",
                    "start",
                    "MySQL97");   // <-- Change this if your service name is different

            pb.redirectErrorStream(true);

            Process process = pb.start();

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()));

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

            process.waitFor();

            // Wait a few seconds for MySQL to finish starting
            Thread.sleep(3000);

            // Try connecting again
            Connection con = DBConnection.getConnection();

            if (con != null) {

                System.out.println(" Database Connected Successfully!");

                con.close();
            }

        } catch (Exception ex) {

            System.out.println(" Could not start MySQL.");
            ex.printStackTrace();
        }
    }
}