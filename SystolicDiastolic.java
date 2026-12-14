public class SystolicDiastolic { 

    public String gradeOf(int systolic) {
        if (systolic < 0 || systolic > 250) {
            throw new IllegalArgumentException("Invalid systolic value: " + systolic);
        }
}
