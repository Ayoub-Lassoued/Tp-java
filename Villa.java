
class Villa extends PropritePR {

    protected boolean avecPiscine;

    public Villa(int id, Persone responsable, String adress, double surface, int nbpiece, boolean avecPiscine) {
        super(id, responsable, adress, surface, nbpiece);
        this.avecPiscine = avecPiscine;

    }

    @Override
    public String toString() {
        return "id: " + id + "responsable: " + responsable + "adress : " + adress + "surface :" + surface + "nbpiece :" + nbpiece + "avecPiscine : " + avecPiscine;
    }

    @Override
    public double calcullmpot() {
        double x = super.calcullmpot();
        if (avecPiscine) {
            x+=200;

        }
        return x;


    }
}