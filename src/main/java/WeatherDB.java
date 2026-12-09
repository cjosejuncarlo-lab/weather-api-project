import javax.swing.*;
import java.sql.*;
public class WeatherDB {

    public static Connection conn(){
        final String URL="jdbc:sqlite:weather.db";
        try{
            return DriverManager.getConnection(URL);
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
        return null;


    }

    public static void createTable(){
        Connection conn=conn();
            String sql="CREATE TABLE IF NOT EXISTS weather (id INTEGER PRIMARY KEY, city TEXT, temperature REAL, windspeed REAL, searchedAt TEXT DEFAULT CURRENT_TIMESTAMP)";
            try{
                Statement st=conn.createStatement();
                st.execute(sql);
            }catch (SQLException e){
                JOptionPane.showMessageDialog(null,e.getMessage());
            }

    }


    public static void saveWeather(String city,double temp,double wind){
        String sql="INSERT INTO WEATHER (city,temperature,windspeed) VALUES (?,?,?)";
        try{
            Connection conn=conn();
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,city);
            ps.setDouble(2,temp);
            ps.setDouble(3,wind);
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }

    }

    public static void showWeather(){
        try{
            Statement st = conn().createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM weather");
            while(rs.next()){
                System.out.println(rs.getInt(1)+" | "+rs.getString("city")+" | "+rs.getDouble("temperature")+" | "+rs.getDouble("windspeed"));
            }
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public static String getLatestWeather(){
        try{
            Connection conn=conn();
           Statement st = conn.createStatement();
           ResultSet rs=st.executeQuery("SELECT * FROM weather ORDER BY id DESC LIMIT 1");
           while (rs.next()){
               return "{\"city\":\""+rs.getString("city")+"\",\"temperature\":"+rs.getDouble("temperature")+
                       ",\"windspeed\":"+rs.getDouble("windspeed")+"}";
           }


        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return "{}";
    }

    public static void loadHistory(javax.swing.table.DefaultTableModel model){
   model.setRowCount(0);
   try{
       String sql="SELECT city, temperature, windspeed, searchedAt FROM weather ORDER BY id DESC";
     Statement st = conn().createStatement();
     ResultSet rs=st.executeQuery(sql);
     while (rs.next()){

         model.addRow(new Object[]{
                 rs.getString(1),
                 rs.getDouble(2),
                 rs.getDouble(3),
                 rs.getString(4)
         });

     }


    } catch (SQLException e) {
       JOptionPane.showMessageDialog(null, e.getMessage());
   }
   }

   public  static  void dropTable(){
        try{
            Statement st = conn().createStatement();
        st.execute("DROP TABLE IF EXISTS weather");


        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
   }

    public static void clearHistory(){
        try{
            Statement st = conn().createStatement();
            st.execute("DELETE FROM weather");
        }catch (SQLException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }


}
