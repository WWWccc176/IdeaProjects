public class W522 {
    public static boolean isStaffXJTLUemailRefinedImproved(String email) {
        if (email == null) {
            return false;
        }
        if (!email.endsWith("@xjtlu.edu.cn")) {
            return false;
        }

        String namePart = email.substring(0, email.indexOf('@'));
        String nameBasePart = namePart;
        String suffixDigits = "";

        if (namePart.length() >= 2) {
            String possibleSuffix = namePart.substring(namePart.length() - 2);
            if (isAllDigits(possibleSuffix) && possibleSuffix.length() == 2 && !possibleSuffix.equals("01")) {
                suffixDigits = possibleSuffix;
                nameBasePart = namePart.substring(0, namePart.length() - 2);
            }
        }

        String[] names = nameBasePart.split("\\.");
        if (names.length != 2) {
            return false;
        }

        String firstName = names[0];
        String lastName = names[1];

        return isAllLetters(firstName) && isAllLetters(lastName);
    }


    public static boolean isStudentXJTLUemailRefinedImproved(String email) {
        if (email == null) {
            return false;
        }
        if (!email.endsWith("@student.xjtlu.edu.cn")) {
            return false;
        }

        String nameYearPart = email.substring(0, email.indexOf('@'));
        String nameBasePart = nameYearPart;
        String yearDigits = "";
        String sequenceDigits = "";

        if (nameYearPart.length() >= 4) {
            String possibleSuffix = nameYearPart.substring(nameYearPart.length() - 4);
            if (isAllDigits(possibleSuffix) && possibleSuffix.length() == 4) {
                String possibleYear = possibleSuffix.substring(0, 2);
                String possibleSequence = possibleSuffix.substring(2, 4);
                if (isAllDigits(possibleYear) && possibleYear.length() == 2 && isAllDigits(possibleSequence) && possibleSequence.length() == 2 && !possibleSequence.equals("01")) {
                    yearDigits = possibleYear;
                    sequenceDigits = possibleSequence;
                    nameBasePart = nameYearPart.substring(0, nameYearPart.length() - 4);
                }
            }
        }
        if (nameBasePart.equals(nameYearPart) && nameYearPart.length() >= 2) { // Only check for 2 digit sequence if 4 digit suffix was not found
            String possibleSuffix = nameYearPart.substring(nameYearPart.length() - 2);
            if (isAllDigits(possibleSuffix) && possibleSuffix.length() == 2 && !possibleSuffix.equals("01")) {
                sequenceDigits = possibleSuffix;
                nameBasePart = nameYearPart.substring(0, nameYearPart.length() - 2);
                yearDigits = ""; // No year digits in this case
            }
        }


        String[] names = nameBasePart.split("\\.");
        if (names.length != 2) {
            return false;
        }

        String firstName = names[0];
        String lastName = names[1];

        return isAllLetters(firstName) && isAllLetters(lastName);
    }

    private static boolean isAllLetters(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isLetter(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean isAllDigits(String text) {
        if (text == null || text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Staff Email Tests (Improved):");
        System.out.println("\"Thomas.Selig@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.Selig@xjtlu.edu.cn"));
        System.out.println("\"Thomas.Selig02@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.Selig02@xjtlu.edu.cn"));
        System.out.println("\"Thomas.Selig01@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.Selig01@xjtlu.edu.cn"));
        System.out.println("\"Thomas.Selig22@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.Selig22@xjtlu.edu.cn"));
        System.out.println("\"Thomas.Selig002@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.Selig002@xjtlu.edu.cn"));
        System.out.println("\"Thomas.SeligA2@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("Thomas.SeligA2@xjtlu.edu.cn"));
        System.out.println("\"first.last@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("first.last@xjtlu.edu.cn"));
        System.out.println("\"ThomasSelig@xjtlu.edu.cn\" 是否是改进后的员工 XJTLU 邮箱? " + isStaffXJTLUemailRefinedImproved("ThomasSelig@xjtlu.edu.cn")); // Added test case: missing dot

        System.out.println("\nStudent Email Tests (Improved):");
        System.out.println("\"Haoyue.Zhu18@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu18@student.xjtlu.edu.cn"));
        System.out.println("\"Haoyue.Zhu1803@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu1803@student.xjtlu.edu.cn"));
        System.out.println("\"Haoyue.Zhu1801@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu1801@student.xjtlu.edu.cn"));
        System.out.println("\"Haoyue.Zhu1822@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu1822@student.xjtlu.edu.cn"));
        System.out.println("\"Haoyue.Zhu18003@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu18003@student.xjtlu.edu.cn"));
        System.out.println("\"Haoyue.Zhu18A3@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu18A3@student.xjtlu.edu.cn"));
        System.out.println("\"first.last18@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("first.last18@student.xjtlu.edu.cn"));
        System.out.println("\"HaoyueZhu18@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("HaoyueZhu18@student.xjtlu.edu.cn")); // Added test case: missing dot
        System.out.println("\"Haoyue.Zhu@student.xjtlu.edu.cn\" 是否是改进后的学生 XJTLU 邮箱? " + isStudentXJTLUemailRefinedImproved("Haoyue.Zhu@student.xjtlu.edu.cn")); // Added test case: no year/sequence
    }
}


