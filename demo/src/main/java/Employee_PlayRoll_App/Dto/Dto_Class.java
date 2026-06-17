package Employee_PlayRoll_App.Dto;

public class Dto_Class {

        private String name;
        private double salary;

        public Dto_Class() {
        }

        public Dto_Class(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

}
