package com.pluralsight;

public class NameFormatter {

    private NameFormatter() {
    }


    public static String format(String firstName, String lastName) {
        return lastName + ", " + firstName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {
        return lastName + ", " + prefix + " " + firstName + " " + middleName + ", " + suffix;
    }

    public static String format(String fullName) {
        String[] nameSections = fullName.split(" ");
        if (fullName.contains(",") && fullName.contains(".")) {
            if (nameSections.length == 5) {
                return nameSections[3] + " " + nameSections[0] + " " + nameSections[1] + " " + nameSections[2] + ", " + nameSections[4];
            } else if (nameSections.length == 4) {
                return nameSections[2] + " " + nameSections[0] + " " + nameSections[1] + ", " + nameSections[3];
            }
        } else if (fullName.contains(",")) {
            if (nameSections.length == 4) {
                return nameSections[2] + " " + nameSections[0] + " " + nameSections[1] + ", " + nameSections[3];
            } else if (nameSections.length == 3) {
                return nameSections[1] + " " + nameSections[0] + ", " + nameSections[2];
            }
        } else if (fullName.contains(".")) {
            if (nameSections.length == 4) {
                return nameSections[3] + ", " + nameSections[0] + " " + nameSections[1] + " " + nameSections[2];
            } else if (nameSections.length == 3) {
                return nameSections[2] + ", " + nameSections[0] + " " + nameSections[1];
            }

        } else {
            if (nameSections.length == 3) {
                return nameSections[2] + ", " + nameSections[0] + " " + nameSections[1];
            } else {
                return nameSections[1] + " " + nameSections[0];
            }
        }
        return fullName;
    }
}
