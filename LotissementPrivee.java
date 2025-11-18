public class LotissementPrivee extends Lotissement {
    public LotissementPrivee(int capacite){
        super(capacite);
    }
    public boolean ajouter(Proprite p){
        if (p instanceof PropritePR){
            return super.ajouter(p);
        }
        return false;
    }
    public PropritePR getproprieteByIndex(int i){
        if(i>=0 && i<nombre && tabprop[i] instanceof PropritePR)return  (PropritePR) tabprop[i];
        return null;
    }
    public int getPieces(){
        return super.getPieces();
    }
}

