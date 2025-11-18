class PropritePF extends Proprite {
    private int nbEmp ;
    private  boolean estEtatique ;
    public PropritePF(int id , Persone responsable ,String adress , double surface , int nbEmp, Boolean estBoolean){
        super(id, responsable, adress, surface);
        this.nbEmp=nbEmp;
        this.estEtatique=estBoolean;
    }
    @Override 
    public double calcullmpot(){
        return  100/100+30 ;
    }
   




}