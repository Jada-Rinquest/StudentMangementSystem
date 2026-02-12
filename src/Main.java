package studentmanagement;

public class Main {
    public static void main(String[] args) {

        studentmanagement.UndergraduateStudent undergrad = new studentmanagement.UndergraduateStudent.Builder("U001", "Jada Smith")
                .email("jada@gmail.com")
                .department("Information Technology")
                .creditHours(5)
                .scholarshipAmount(2000)
                .build();

        studentmanagement.GraduateStudent graduate = new studentmanagement.GraduateStudent.Builder("G001", "John Doe")
                .email("john@gmail.com")
                .department("Computer Science")
                .researchAssistant(true)
                .stipend(5000)
                .build();

        undergrad.displayStudentDetails();
        graduate.displayStudentDetails();
    }
}