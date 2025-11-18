
abstract class Ustensile {

    protected int anne;

    public Ustensile(int anne) {
        this.anne = anne;
    }

    public int calculvaleur() {
        if (2025 - anne < 50) {
            return 0;
        } else {
            return 2025 - anne - 50;

        }

    }

}
