package com.example.data;

public class Specialization {
    private int specializationId;
    private String specializationName;
    private String salaryGrade;

    public Specialization(int specializationId, String specializationName, String salaryGrade) {
        this.specializationId = specializationId;
        this.specializationName = specializationName;
        this.salaryGrade = salaryGrade;
    }

    public Specialization(int specializationId) {
        this.specializationId = specializationId;
    }

    public int getSpecializationId()      { return specializationId; }
    public String getSpecializationName() { return specializationName; }
    public String getSalaryGrade()        { return salaryGrade; }

    public String toString() {
        return specializationId + " | " + specializationName + " | Grade: " + salaryGrade;
    }
}
