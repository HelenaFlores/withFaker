package utils;

import com.github.javafaker.Faker;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class RandomUtils {

    Faker faker = new Faker(new Locale("en-GB"));

    public String getRandomFirstName() {

        return faker.name().firstName();
    }

    public String getRandomLastname() {

        return faker.name().lastName();
    }


    public String getRandomEmail() {

        return faker.internet().emailAddress();
    }

    public String getRandomAddress() {

        return faker.address().streetAddress();
    }

    public String getRandomPhone() {

        return faker.phoneNumber().subscriberNumber(10);

    }

      public int getRandomInt(int min, int max) {

        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public String getRandomItemFromArray(String[] array) {
        int index = getRandomInt(0, array.length - 1);

        return array[index];
    }

    public String getRandomGender() {
        String[] genders = {"Male", "Female", "Other"};

        return faker.numerify(getRandomItemFromArray(genders));
    }

    public String getRandomHobby() {
        String[] hobby = {"Sports", "Reading", "Music"};

        return faker.numerify(getRandomItemFromArray(hobby));
    }

    public String getRandomSubject() {
        String[] subject = {"Hindi",
                "English", "Maths", "Physics", "Chemistry", "Biology",
                "Computer Science", "Commerce", "Accounting", "Economics",
                "Arts", "Social Studies", "History", "Civics"};

        return faker.numerify(getRandomItemFromArray(subject));
    }

    public String getRandomState() {
        String[] state = {"NCR", "Uttar Pradesh", "Haryana", "Rajasthan"};

        return faker.numerify(getRandomItemFromArray(state));
    }

    public String getRandomCity() {
        String[] cityNCR = {"Delhi", "Gurgaon", "Noida"};
        String[] cityUttarPradesh = {"Agra", "Lucknow", "Merrut"};
        String[] cityHaryana = {"Karnal", "Panipat"};
        String[] cityRajasthan = {"Jaipur", "Jaiselmer"};

        String state = getRandomState();
        String[] selectedCities = null;

        if (state.equals("NCR")) {
            selectedCities = cityNCR;
        }
        else if (state.equals("Uttar Pradesh")) {
            selectedCities = cityUttarPradesh;
        }
        else if (state.equals("Haryana")) {
            selectedCities = cityHaryana;
        }
        else if (state.equals("Rajasthan")) {
            selectedCities = cityRajasthan;
        }

        return faker.numerify(getRandomItemFromArray(selectedCities));
    }

    public String getRandomMonth() {
        String[] monthRandom = {    "January", "February", "March", "April",
                "May", "June", "July", "August", "September", "October",
                "November", "December"
        };

        return faker.numerify(getRandomItemFromArray(monthRandom));
    }

    // 1900 - 2100
    public String getRandomYear() {
        String[] yearRandom = new String[201];
        for (int i = 0; i <= 200; i++) {
            yearRandom[i] = String.valueOf(1900 + i);
        };

        return faker.numerify(getRandomItemFromArray(yearRandom));
    }

    public String getRandomDay() {
        String[] dayRandom = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10",
                "11", "12", "13", "14", "15", "16", "17", "18", "19", "20",
                "21", "22", "23", "24", "25", "26", "27", "28"
        };

        return faker.numerify(getRandomItemFromArray(dayRandom));
    }
}
