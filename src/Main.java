
String name;
int age;
String email;
String adress;
String phoneNumber;
double height;
double weight;
LocalDate birthday;
LocalDate currentBirthday;



void main(String[] args) {
    printMenu();
    setName();
    setAge();
    setBirthday();
    setEmail();
    setAdress();
    setPhoneNumber();
    setHeight();
    setWeight();
    printProfile();
    IO.println("Afsluiten. Tot ziens!");
}

void printMenu() {
    IO.println("======================================");
    IO.println("Welkom bij de profiel app");
    IO.println("Deze app zal het volgende uitvoeren:");
    IO.println(" 1  - Vul naam in");
    IO.println(" 2  - Vul leeftijd in");
    IO.println(" 3 - Vul geboortedatum in (bonus)");
    IO.println(" 4  - Vul e-mail adres in");
    IO.println(" 5  - Vul woonadres in");
    IO.println(" 6  - Vul telefoonnummer in");
    IO.println(" 7  - Vul lengte in (cm)");
    IO.println(" 8  - Vul gewicht in (kg)");
    IO.println(" 9 - Toon profiel");
}

void printProfile() {
    IO.println();
    IO.println("----- PROFIEL -----");
    IO.println("Naam: " + name);
    IO.println("Leeftijd: " + age);
    IO.println("dit jaar ben je jarig op: " + currentBirthday);
    IO.println("Email adres: " + email);
    IO.println("Woonadres: " + adress);
    IO.println("Phone: " + phoneNumber);
    IO.println("Height: " + height);
    IO.println("Weight: " + weight);
    calculateBMI();
    IO.println("-------------------");
}

void setName() {
    IO.print("Voer je volledige naam in: ");
    String input = IO.readln().trim();
    name = input;
    IO.println("Naam opgeslagen: " + name);
}

public void setAge() {
    IO.print("Voer je leeftijd in: ");
    int input = Integer.parseInt(IO.readln());
    age = input;
    IO.println("Leeftijd opgeslagen: " + age);
}

public void setEmail() {
    IO.print("Voer je email adres in: ");
    String input = IO.readln().trim();
    email = input;
    IO.println("Email adres opgeslagen: " + email);
}

public void setAdress() {
    IO.print("Voer je woonadres in: ");
    String input = IO.readln().trim();
    adress = input;
    IO.println("Woonadres opgeslagen: " + adress);
}

public void setPhoneNumber() {
    IO.print("Voer je telefoon nummer in: ");
    String input = IO.readln().trim();
    phoneNumber = input;
    IO.println("Telefoon opgeslagen: " + phoneNumber);
}

public void setHeight() {
    IO.print("Voer je lengte in: ");
    double input = Double.parseDouble(IO.readln());
    height = input;
    IO.println("Lengte opgeslagen: " + height);
}

public void setWeight() {
    IO.print("Voer je gewicht in: ");
    double input = Double.parseDouble(IO.readln());
    weight = input;
    IO.println("Gewicht opgeslagen: " + weight);
}

public void calculateBMI() {
    double heightInMeter = height / 100;
    double bmi = weight / (heightInMeter * 2);
    IO.println("Je BMI is: " + bmi);
}

public void setBirthday() {
    IO.print("Voer je geboortedatum in (yyyy-mm-dd):  ");
    LocalDate input =  LocalDate.parse(IO.readln());
    birthday = input;
    LocalDate today = LocalDate.now();
    int year = today.getYear();
    currentBirthday = birthday.withYear(year);
    IO.println("Je geboortedatum is: " + birthday);
}







