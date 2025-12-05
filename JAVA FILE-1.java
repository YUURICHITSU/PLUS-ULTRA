import java.util.*;

// =========================
// INTERFACE (Polymorphism)
// =========================
interface HasLocation {
    String getLocation();
}

// =========================
// DATA CLASS (Encapsulation)
// =========================
class WeatherData implements HasLocation {
    private int year;
    private String loc;
    private float temp;
    private float humidity;
    private float heatIndex;

    public WeatherData(int year, String loc, float temp, float humidity) {
        this.year = year;
        this.loc = loc;
        this.temp = temp;
        this.humidity = humidity;
        this.heatIndex = calculateHeatIndex();
    }

    private float calculateHeatIndex() {
        return temp + (humidity / 100) * temp;
    }

    public int getYear() { return year; }
    public String getLocation() { return loc; }
    public float getTemperature() { return temp; }
    public float getHumidity() { return humidity; }
    public float getHeatIndex() { return heatIndex; }

    @Override
    public String toString() {
        return "Year: " + year +
               "\nLocation: " + loc +
               "\nTemperature: " + temp +
               "\nHumidity: " + humidity +
               "\nHeat Index: " + heatIndex + "\n";
    }
}

// ===============================
// DATA MANAGER (Abstraction)
// ===============================
class DataManager {
    private final int MAX = 100;
    private int count = 0;
    private WeatherData[] list = new WeatherData[MAX];

    public boolean add(WeatherData d) {
        if (count >= MAX) return false;
        list[count++] = d;
        return true;
    }

    public boolean delete(int index) {
        if (index < 0 || index >= count) return false;
        for (int i = index; i < count - 1; i++) {
            list[i] = list[i + 1];
        }
        count--;
        return true;
    }

    public void viewAll() {
        if (count == 0) {
            System.out.println("\nNo data available.\n");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ".");
            System.out.println(list[i]);
        }
    }

    public void sort() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                int cmp = list[j].getLocation()
                                 .compareToIgnoreCase(list[j + 1].getLocation());
                if (cmp > 0 || (cmp == 0 && list[j].getYear() > list[j + 1].getYear())) {
                    WeatherData tmp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = tmp;
                }
            }
        }
    }

    public int binarySearch(String key) {
        int low = 0, high = count - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = key.compareToIgnoreCase(list[mid].getLocation());
            if (cmp == 0) return mid;
            else if (cmp > 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public int find(String loc, int year) {
        sort();
        int index = binarySearch(loc);
        if (index == -1) return -1;
        int left = index;
        while (left > 0 && list[left - 1].getLocation().equalsIgnoreCase(loc)) left--;
        for (int i = left; i < count; i++) {
            if (!list[i].getLocation().equalsIgnoreCase(loc)) break;
            if (list[i].getYear() == year) return i;
        }
        return -1;
    }

    public WeatherData get(int index) {
        if (index < 0 || index >= count) return null;
        return list[index];
    }
}

// ============================
// MAIN PROGRAM (UI with Suggestions)
// ============================
public class FinalProjectOOP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DataManager manager = new DataManager();
        int opt;

        System.out.println("==================================");
        System.out.println("\tHEAT INDEX CONSOLE\t");
        System.out.println("==================================");

        do {
            System.out.println("--------------------------------");
            System.out.println("\tMAIN MENU\t");
            System.out.println("--------------------------------");
            System.out.println("|1| Enter Temperature Data");
            System.out.println("|2| View Data");
            System.out.println("|3| Delete Data");
            System.out.println("|4| Find Data");
            System.out.println("|5| Exit");

            System.out.print("\nEnter your option: ");
            opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {

                case 1:
                    System.out.print("\nEnter year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter location: ");
                    String loc = sc.nextLine();

                    System.out.print("Enter temperature: ");
                    float temp = sc.nextFloat();

                    System.out.print("Enter humidity: ");
                    float humidity = sc.nextFloat();

                    WeatherData w = new WeatherData(year, loc, temp, humidity);

                    if (manager.add(w)) {
                        System.out.println("Data added!\n");

                        // --- Temperature Suggestions ---
                        if (temp >= 1 && temp <= 26) {
                            System.out.println("Not Hazardous!!");
                        } else if (temp > 27 && temp <= 32) {
                            System.out.println("Stay Caution!, Experiencing Fatigue and heat Cramps  is possible!!.");
                        } else if (temp > 33 && temp <= 41) {
                            System.out.println("Extreme Caution!, Heat cramps and heat exhaustion and continuing exposure may lead to heat stroke!.");
                        } else if (temp > 41 && temp <= 52) {
                            System.out.println("Extreme Danger!, Heat Stroke imminent!!");
                        } else if (temp > 53 && temp <= 10000) {
                            System.out.println("New Heat index Recorded!!!");
                        }

                    } else {
                        System.out.println();
                    }

                    break;

                case 2:
                    manager.viewAll();
                    break;

                case 3:
                    System.out.print("\nEnter index to delete: ");
                    int del = sc.nextInt();
                    if (manager.delete(del - 1))
                        System.out.println("Deleted!\n");
                    else
                        System.out.println("Invalid index.\n");
                    break;

                case 4:
                    System.out.print("Enter location: ");
                    String floc = sc.nextLine();

                    System.out.print("Enter year: ");
                    int fyear = sc.nextInt();

                    int index = manager.find(floc, fyear);

                    if (index == -1)
                        System.out.println("\nNo matching data found.\n");
                    else
                        System.out.println("\nData found:\n" + manager.get(index));
                    break;

                case 5:
                    System.out.println("\nProgram Terminated.\n");
                    break;

                default:
                    System.out.println("Invalid option.\n");
            }

        } while (opt != 5);

        sc.close();         
    }
}