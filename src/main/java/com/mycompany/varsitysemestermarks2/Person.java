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


public class Person {  // we are storing the data here
    private String name;
    private String id;

    public Person(String id, String name) {    //IIE VARSITY COLLEGE
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }  //open AI was used here
    public void setName(String name) { this.name = name; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
