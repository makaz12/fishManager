package org.example.fishmanager.Database;

public class DBConst {

    // FISH TABLE (Will be pre-populated)
    public static final String TABLE_FISH = "fish";
    public static final String FISH_COLUMN_ID = "id";
    public static final String FISH_COLUMN_NAME = "common_name";
    public static final String FISH_COLUMN_SCI_NAME = "scientific_name";
    public static final String FISH_COLUMN_IMAGE = "image_url";
    public static final String FISH_COLUMN_NATIVE = "native";

    // DATABASE_VERSION TABLE
    public static final String TABLE_DB_VERSION = "version";
    public static final String DB_VERSION_COLUMN_ID = "id";
    public static final String DB_VERSION_COLUMN_NAME = "name";

    //SIGHTING TABLE (What we are CRUDDING)
    public static final String TABLE_SIGHTING = "fish_sighting";
    public static final String SIGHTING_COLUMN_ID = "id";
    public static final String SIGHTING_COLUMN_FISH_ID = "fish_id";
    public static final String SIGHTING_COLUMN_WEIGHT = "weight";
    public static final String SIGHTING_COLUMN_LENGTH = "length";
    public static final String SIGHTING_COLUMN_SEX_ID = "sex";
    public static final String SIGHTING_COLUMN_LAT = "latitude";
    public static final String SIGHTING_COLUMN_LONG = "longitude";
    public static final String SIGHTING_COLUMN_ZONE_ID = "zone_id";
    public static final String SIGHTING_COLUMN_WEATHER_ID = "weather_id";
    public static final String SIGHTING_COLUMN_TIMESTAMP = "timestamp";

    //WEATHER TABLE (Will be pre-populated)
    public static final String TABLE_WEATHER = "weather";
    public static final String WEATHER_COLUMN_ID = "id";
    public static final String WEATHER_COLUMN_NAME = "name";

    //SEX TABLE (Will be pre-populated)
    public static final String TABLE_SEX = "sex";
    public static final String SEX_COLUMN_ID = "id";
    public static final String SEX_COLUMN_NAME = "name";

    //ZONE TABLE (Will be pre-populated)
    public static final String TABLE_ZONE = "zone";
    public static final String ZONE_COLUMN_ID = "id";
    public static final String ZONE_COLUMN_NAME = "name";

    public static final String TABLE_FISH_MAP = "FISH_MAP";


    //Zone Table (Will be pre-populated)
    public static final String CREATE_TABLE_ZONE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_ZONE + "(" +
            ZONE_COLUMN_ID + " int NOT NULL AUTO_INCREMENT, " +
            ZONE_COLUMN_NAME + " VARCHAR(50), " +
            "PRIMARY KEY(" + ZONE_COLUMN_ID +"));";

    //DB_VERSION Table
    public static final String CREATE_TABLE_DB_VERSION =
            "CREATE TABLE IF NOT EXISTS " + TABLE_DB_VERSION + "(" +
                    DB_VERSION_COLUMN_ID + " int NOT NULL AUTO_INCREMENT, " +
                    DB_VERSION_COLUMN_NAME + " VARCHAR(50), " +
                    "PRIMARY KEY(" + DB_VERSION_COLUMN_ID +"));";
    //Weather Table
    public static final String CREATE_TABLE_WEATHER =
            "CREATE TABLE IF NOT EXISTS " + TABLE_WEATHER + "(" +
            WEATHER_COLUMN_ID + " int NOT NULL AUTO_INCREMENT, " +
            WEATHER_COLUMN_NAME + " VARCHAR(50), " +
            "PRIMARY KEY(" + WEATHER_COLUMN_ID +"));";

    //Sex Table (Will be pre-populated)
    public static final String CREATE_TABLE_SEX =
            "CREATE TABLE IF NOT EXISTS " + TABLE_SEX + "(" +
                    SEX_COLUMN_ID + " int NOT NULL AUTO_INCREMENT, " +
                    SEX_COLUMN_NAME + " VARCHAR(50), " +
                    "PRIMARY KEY(" + SEX_COLUMN_ID +"));";

    public static final String CREATE_TABLE_FISH =
            "CREATE TABLE IF NOT EXISTS " + TABLE_FISH + "(" +
                    FISH_COLUMN_ID + " int NOT NULL AUTO_INCREMENT, " +
                    FISH_COLUMN_NAME + " VARCHAR(50), " +
                    FISH_COLUMN_SCI_NAME + " VARCHAR(50), " +
                    FISH_COLUMN_IMAGE + " VARCHAR(50), " +
                    FISH_COLUMN_NATIVE + " TINYINT(1), " +
                    "PRIMARY KEY(" + FISH_COLUMN_ID +"));";

    //Sighting Table
    public static final String CREATE_TABLE_SIGHTINGS =
            "CREATE TABLE IF NOT EXISTS " + TABLE_SIGHTING + "(" +
            SIGHTING_COLUMN_ID + " int NOT NULL AUTO_INCREMENT PRIMARY KEY, " +
            SIGHTING_COLUMN_FISH_ID + " int NOT NULL, " +
            SIGHTING_COLUMN_WEIGHT + " DECIMAL(6,2) NOT NULL, " +
            SIGHTING_COLUMN_LENGTH + " DECIMAL(6,2) NOT NULL, " +
            SIGHTING_COLUMN_SEX_ID + " int NOT NULL, " +
            SIGHTING_COLUMN_LAT + " DECIMAL(8,5) NOT NULL, " +
            SIGHTING_COLUMN_LONG + " DECIMAL(8,5) NOT NULL, " +
            SIGHTING_COLUMN_ZONE_ID + " int NOT NULL, " +
            SIGHTING_COLUMN_WEATHER_ID + " int NOT NULL, " +
            SIGHTING_COLUMN_TIMESTAMP + " DATETIME default CURRENT_TIMESTAMP, " +
            "FOREIGN KEY (" + SIGHTING_COLUMN_FISH_ID +")" +
                    " REFERENCES " + TABLE_FISH + "(" + FISH_COLUMN_ID + ")," +
            "FOREIGN KEY (" + SIGHTING_COLUMN_WEATHER_ID +")" +
                    " REFERENCES " + TABLE_WEATHER + "(" + WEATHER_COLUMN_ID + ")," +
            "FOREIGN KEY (" + SIGHTING_COLUMN_SEX_ID +")" +
                    " REFERENCES " + TABLE_SEX + "(" + SEX_COLUMN_ID + ")," +
            "FOREIGN KEY (" + SIGHTING_COLUMN_ZONE_ID +")" +
                    " REFERENCES " + TABLE_ZONE + "(" + ZONE_COLUMN_ID + "));";


    public static final String FISH_INSERT_QUERY = "INSERT INTO `" + TABLE_FISH + "` (`" + FISH_COLUMN_ID +"`, `" + FISH_COLUMN_NAME + "`, `" +
            FISH_COLUMN_SCI_NAME + "`, `" + FISH_COLUMN_IMAGE + "`, `" + FISH_COLUMN_NATIVE + "`) VALUES "
            + "(1, 'walleye', 'Sander vitreus', '\"\"', 1),"
            + "(2, 'Yellow Perch', 'Perca flavescens', '\"\"', 1),"
            + "(3, 'Smallmouth Bass', 'Micropterus dolomieu', '\"\"', 1),"
            + "(4, 'Largemouth Bass', 'Micropterus salmoides', '\"\"', 1),"
            + "(5, 'Lake Whitefish', 'Coregonus clupeaformis', '\"\"', 1),"
            + "(6, 'Channel Catfish', 'Ictalurus punctatus', '\"\"', 1),"
            + "(7, 'Freswater Drum', 'Aplodinotus grunniens', '\"\"', 1),"
            + "(8, 'Bluegill', 'Lepomis macrochirus', '\"\"', 1),"
            + "(9, 'Pumpkinseed', 'Lepomis gibbosus', '\"\"', 1),"
            + "(10, 'Rock Bass', 'Ambloplites rupestris', '\"\"', 1),"
            + "(11, 'Black Crappie', 'Pomoxis nigromaculatus', '\"\"', 1),"
            + "(12, 'Common Carp', 'Cyprinus carpio', '\"\"', 0),"
            + "(13, 'Round Goby', 'Neogobius melanostomus', '\"\"', 0);";


    public static final String SEX_INSERT_QUERY = "INSERT INTO `" + TABLE_SEX +
            "` (`" + DBConst.SEX_COLUMN_ID +"`, `" + DBConst.SEX_COLUMN_NAME +"`) VALUES "
            + "(1, 'male'),"
            + "(2, 'female');";

    public static final String WEATHER_INSERT_QUERY = "INSERT INTO `" + TABLE_WEATHER +
            "` (`" + WEATHER_COLUMN_ID +"`, `" + WEATHER_COLUMN_NAME +"`) VALUES "
            + "(1, 'sunny'),"
            + "(2, 'overcast'),"
            + "(3, 'rainy'),"
            + "(4, 'partly overcast'),"
            + "(5, 'windy'),"
            + "(6, 'foggy');";

    public static final String ZONE_INSERT_QUERY = "INSERT INTO `" + TABLE_ZONE +
            "` (`" + ZONE_COLUMN_ID +"`, `" + ZONE_COLUMN_NAME +"`) VALUES "
            + "(1, 'FMZ 1'),"
            + "(2, 'FMZ 2'),"
            + "(3, 'FMZ 3'),"
            + "(4, 'FMZ 4'),"
            + "(5, 'FMZ 5'),"
            + "(6, 'FMZ 6'),"
            + "(7, 'FMZ 7'),"
            + "(8, 'FMZ 8'),"
            + "(9, 'FMZ 9'),"
            + "(10, 'FMZ 10'),"
            + "(11, 'FMZ 11'),"
            + "(12, 'FMZ 12'),"
            + "(13, 'FMZ 13'),"
            + "(14, 'FMZ 14'),"
            + "(15, 'FMZ 15'),"
            + "(16, 'FMZ 16'),"
            + "(17, 'FMZ 17'),"
            + "(18, 'FMZ 18'),"
            + "(19, 'FMZ 19'),"
            + "(20, 'FMZ 20');";

    public static final String DB_VERSION_INSERT_QUERY = "INSERT INTO `" + TABLE_DB_VERSION +
            "` (`" + DBConst.DB_VERSION_COLUMN_ID +"`, `" + DBConst.DB_VERSION_COLUMN_NAME +"`) VALUES "
            + "(1, 'Version 1');";

    /*
   CREATE VIEW FISH_MAP AS SELECT fish_sighting.id,
       fish.common_name,
       fish_sighting.latitude,
       fish_sighting.longitude,
       fish_sighting.timestamp
       from fish_sighting
       JOIN fish on fish_sighting.fish_id = fish.id
       ORDER BY fish_sighting.id ASC;
    */
    public static final String CREATE_FISH_MAP_VIEW =
            "CREATE VIEW IF NOT EXISTS FISH_MAP AS SELECT fish_sighting.id, "+
            "fish.common_name, "+
            "fish_sighting.latitude, " +
            "fish_sighting.longitude, " +
            "fish_sighting.timestamp " +
            "from fish_sighting " +
            "JOIN fish on fish_sighting.fish_id = fish.id " +
            "ORDER BY fish_sighting.id ASC;";


}
