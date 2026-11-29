public class ClasseScolastica {
    private static String[] students;
    private static int logicLength;

    public static void classeScolastica(String[] names) {
        students = new String[names.length];
        setStudents(names);

        logicLength = names.length;
    }

    public static void classeScolastica(int len) {
        students = new String[len];
        logicLength = 0;
    }

    public static String[] getStudents() {
        return students;
    }

    public static void setStudents(String[] names) {
        for (int i = 0; i < names.length; ++i) {
            students[i] = names[i];
        }
    }

    public static void addStudents(String studentToAdd) {
        if (logicLength >= students.length){
            String[] newStudent = new String[logicLength * 2];

            for (int i = 0; i < students.length; ++i) {
                newStudent[i] = students[i];
            }

            students = newStudent;
        }

        students[logicLength] = studentToAdd;
        ++logicLength;
    }

    public static void removeStudent(String studentToRemove) {
        int idxToRemove, i = 0;
        boolean finded = false;

        while (i < logicLength && !finded) {
            if (students[i].equalsIgnoreCase(studentToRemove)) {
                idxToRemove = i;
                leftShiftFromIndex(idxToRemove);
                --logicLength;

                finded = true;
            }

            ++i;
        }
    }

    //metodo di appoggio per remove student
    private static void leftShiftFromIndex(int idx) {
        for (int i = idx; i < logicLength - 1; i++) {
            students[i] = students[i + 1];
        }
        students[logicLength - 1] = "";
    }

    //insertion sort ma con confronto lessiografico invece che numerico
    public static void alphabeticOrder() {
        for (int i = 1; i < logicLength; i++) {
            int j = i;
            while (j > 0 && students[j].compareToIgnoreCase(students[j - 1]) < 0) {
                String temp = students[j];
                students[j] = students[j - 1];
                students[j - 1] = temp;

                j--;
            }
        }
    }

    public String toString() {
        String returnValue = "";

        for (int i = 0; i < logicLength; ++i) {
            returnValue += "Studente N° " + (i + 1) + ": " + students[i] + "\n";
        }

        return returnValue;
    }
}
