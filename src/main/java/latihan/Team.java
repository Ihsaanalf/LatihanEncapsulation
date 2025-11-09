/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

/**
 *
 * @author Ihsaanalf
 */
import java.util.ArrayList;
import java.util.List;

public class Team {
    private final List<Student> members = new ArrayList<>();

    public void addMember(Student s) {
        members.add(s);
    }

    public List<Student> getMembers() {
        return new ArrayList<>(members);
    }

    @Override
    public String toString() {
        return "Team Members: " + members;
    }
}
