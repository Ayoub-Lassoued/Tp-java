
class PropritePR extends Proprite {

    public int getNbpiece() {
        return nbpiece;
    }

    protected int nbpiece;

    public PropritePR(int id, Persone responsable, String adress, double surface, int nbpiece) {
        super(id, responsable, adress, surface);
        this.nbpiece = nbpiece;
    }

    @Override
    public double calcullmpot() {
        return (50/100+10)/nbpiece;
    }

}
