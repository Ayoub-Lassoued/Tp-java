
class Appartement extends PropritePR {

    protected int numEtage;

    public Appartement(int id, Persone responsable, String adress, double surface, int nbpiece, int numEtage) {
        super(id, responsable, adress, surface, nbpiece);
        this.numEtage = numEtage;

    }

    @Override
    public String toString() {
        return "id: " + id + "responsable: " + responsable + "adress : " + adress + "surface :" + surface + "nbpiece :" + nbpiece + "numetage : " + numEtage;
    }

}
