/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

/**
 *
 * @author Ihsaanalf
 */
public class Main {
    public static void main(String[] args) {
        
        Student s1 = new Student("Fikri", 90);
        s1.addScore(5);
        s1.reduceScore(20);
        System.out.println(s1);

        Team t = new Team();
        t.addMember(s1);
        t.addMember(new Student("Zeinita", 80));
        System.out.println(t);

        ImmutableStudent is1 = new ImmutableStudent("ZeinitaFikri", 70);
        ImmutableStudent is2 = is1.withAddedScore(15);
        System.out.println(is1); 
        System.out.println(is2); 
    }
}