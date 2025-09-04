/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.varsitysemestermarks2;

//Reference List
// 1. loch, J. (2018). Effective Java (3rd ed.). Addison-Wesley.
// 2. Farrell, J. (2023). Java Programming (10th ed.). Cengage Learning.
// 3. DeepSeek. (2024). DeepSeek Chat (Sep 4 version) 
//4. The Independent Institute of Education (The IIE). (2024). Varsity College

public class VarsityStudent extends Person {   //IIE VARSITY COLLEGE
    private int[] marks;
    private double average;

    public VarsityStudent(String id, String name, int[] marks) {   //IIE VARSITY COLLEGE
        super(id, name);
        this.marks = marks;
        calculateAverage();
    }

    public void calculateAverage() {  // open AI was used here for calculations
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        average = (double) sum / marks.length;
    }

    public double getAverage() {    //IIE VARSITY COLLEGE
        return average;
    }

    public String getGrade() {   //IIE VARSITY COLLEGE
        if (average >= 75) return "A";
        else if (average >= 65) return "B";
        else if (average >= 50) return "C";
        else if (average >= 40) return "D";
        else return "F";
    }

    public int[] getMarks() {    //IIE VARSITY COLLEGE
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
        calculateAverage();
    }

    @Override
    public String toString() {   //open AI was used here
        return getId() + "\t" + getName() + "\t" + String.format("%.2f", average) + "\t" + getGrade();
    }
}
