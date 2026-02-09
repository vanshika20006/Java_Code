import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class SupabaseDisplay {
    public static void main(String[] args) {
        try {
            String urlStr = "https://lfbhpecepyytuihapgfq.supabase.co/rest/v1/students?select=*";
            URL url = new URL(urlStr);

            // Put your actual anon key here
            String apiKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImxmYmhwZWNlcHl5dHVpaGFwZ2ZxIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjMwNDQwNzYsImV4cCI6MjA3ODYyMDA3Nn0.dZ9FJ18Ek8mB2QHzDi6O6qKzrj2bISL6yzYZBXc1Utg";

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("apikey", apiKey);
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            System.out.println("All Records from Students Table:");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
