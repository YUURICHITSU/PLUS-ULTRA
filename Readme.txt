## quick description
  
+The Heat Index Console Data Manager is a Java console program for storing and managing heat-related records such as year, location, 
and temperature. It lets users add, view, search, and delete data entries while also providing instant safety tips based on the 
recorded temperature. This tool helps track environmental heat conditions and promotes awareness of heat-related risks over time.

## what program does

+This program manages heat index records through a simple console interface. It allows users to input a year, location, and temperature 
to create a data entry that is stored inside the system. Once entries are added, the program can display all stored records, search for 
a specific entry by year, and delete selected data. It also provides automatic suggestions based on the entered temperature to help users 
understand possible heat-related health risks. Overall, it functions as a basic tool for monitoring temperature trends and promoting 
awareness about heat safety.

## Important notes
+This Java program is a simple Heat Index Console application that shows key OOP principles. It uses encapsulation in the 
WeatherData class to keep data fields private. The DataManager class handles data storage, sorting, 
searching, and deletion without revealing internal details. The DataManager also has a basic sorting and binary search system to 
quickly find records by location and year.

+The FinalProjectOOP class provides the user interface, which includes a menu for adding, viewing, removing, and locating 
temperature data.  It ensures clean input handling and performs operations in conjunction with the DataManager.  All things considered,
the program is a brief example of object-oriented design for managing meteorological data, combining modularity, code reuse, and user 
interaction.

##Key Features
+This Java uses encapsulation to protect data inside the WeatherData class, variation through the HasLocation interface, 
and abstraction in the DataManager class to manage the storing, sorting, and querying of weather records.   
Users can effectively add, view, remove, and locate temperature and humidity data with automatic heat index computation.

#REFERENCE
https://www.pagasa.dost.gov.ph/weather/heat-index