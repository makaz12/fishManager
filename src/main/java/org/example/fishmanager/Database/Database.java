package org.example.fishmanager.Database;

import java.sql.*;

import static org.example.fishmanager.Database.Const.*;

public class Database {

    private static Database instance;
    private Connection connection;
    private Database(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost/"+DB_NAME+
                    "?serverTimezone=UTC", DB_USER, DB_PASS);
            System.out.println("Created Connection!");
            initializedDB();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static Database getInstance(){
        if(instance == null){
            instance = new Database();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public void createTable(String tableQuery, Connection connection) throws SQLException {
        connection.createStatement().execute(tableQuery);
        System.out.println("Table has been created or exists");
    }

    public void initializedDB() throws SQLException {
        PreparedStatement statement;
        String[] queries = {DBConst.CREATE_TABLE_DB_VERSION,
                DBConst.CREATE_TABLE_SEX,
                DBConst.CREATE_TABLE_FISH,
                DBConst.CREATE_TABLE_WEATHER,
                DBConst.CREATE_TABLE_ZONE,
                DBConst.CREATE_TABLE_SIGHTINGS,
                DBConst.CREATE_FISH_MAP_VIEW};
        for(String query : queries){
            statement = connection.prepareStatement(query);
            statement.executeUpdate();
            System.out.println("Table has been created or exists");
        }
        String check = "SELECT COUNT(*) AS COUNT FROM " + DBConst.TABLE_DB_VERSION;
        statement = connection.prepareStatement(check);
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()){
            int count = resultSet.getInt("COUNT");
            if(count == 0){
                //Execute Insert Queries
                String[] insert_queries = {DBConst.WEATHER_INSERT_QUERY, DBConst.FISH_INSERT_QUERY,
                                           DBConst.SEX_INSERT_QUERY, DBConst.ZONE_INSERT_QUERY,
                                           DBConst.DB_VERSION_INSERT_QUERY,};
                for(String insert : insert_queries){
                    statement = connection.prepareStatement(insert);
                    statement.executeUpdate();
                }
                System.out.println("Initial Records Inserted");

            }
        }
    }


}
