/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihan;

/**
 *
 * @author Ihsaanalf
 */
public final class ImmutableStudent {
    private final String name;
    private final int score;

    public ImmutableStudent(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score harus antara 0 dan 100");
        }
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Tidak ada setter (immutable)

    // Mengembalikan objek baru dengan nilai score berbeda
    public ImmutableStudent withAddedScore(int delta) {
        int newScore = score + delta;
        if (newScore > 100) newScore = 100;
        if (newScore < 0) newScore = 0;
        return new ImmutableStudent(name, newScore);
    }

    @Override
    public String toString() {
        return name + " (Score: " + score + ")";
    }
}
