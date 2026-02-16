ADP372S – Mini Assignment 1
Overview
This project implements a Student Management System using:
Builder Design Pattern
Inheritance and Polymorphism
SOLID Principles

The system supports different types of students:
UndergraduateStudent
GraduateStudent
Each student type extends the abstract Student class.

Student: Responsible only for defining common student attributes and abstract behavior.

UndergraduateStudent: Responsible only for undergraduate-specific logic such as:
creditHours
scholarshipAmount
undergraduate tuition calculation

GraduateStudent: Responsible only for graduate-specific logic such as:
researchAssistant
stipend
graduate tuition calculation

Builder classes: Responsible only for constructing student objects.
Example from Code:
In UndergraduateStudent:
@Override
public double calculateTuition() {
    double tuitionPerCredit = 1500;
    return (creditHours * tuitionPerCredit) - scholarshipAmount;
}

This method handles only undergraduate tuition logic.
The Builder class inside UndergraduateStudent is responsible only for object creation:
public UndergraduateStudent build() {
    return new UndergraduateStudent(this);
}
The Student class is abstract:

public abstract class Student {
    public abstract double calculateTuition();
    public abstract String getStudentType();
}
The Student class is abstract because it acts as a base class for all student types.
