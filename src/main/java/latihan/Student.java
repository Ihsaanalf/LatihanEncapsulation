/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

/**
 *
 * @author Ihsaanalf
 */
public class Student {
    private final String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        setScore(score);
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    private void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score harus antara 0 dan 100");
        }
        this.score = score;
    }

    public void addScore(int delta) {
        int newScore = this.score + delta;
        if (newScore > 100) newScore = 100;
        setScore(newScore);
    }

    public void reduceScore(int delta) {
        int newScore = this.score - delta;
        if (newScore < 0) newScore = 0;
        setScore(newScore);
    }

    @Override
    public String toString() {
        return name + " (Score: " + score + ")";
    }
}
