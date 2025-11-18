class  Persone {
    protected int cin ;
    protected String nom ;
    protected  String prenom ;
    public Persone (int cin , String nom , String prenom ){
        this.cin=cin ;
        this.nom=nom;
        this.prenom=prenom ;

    }
    public int getCin(){
        return cin ;
    }
       public String getNom(){
        return nom ;
    }
       public String getPrenom(){

        return prenom ;
    }
    public void setCin(int cin){
        this.cin=cin ;
    }
    public void setNom(String ch){
        nom= ch ;
    }
    public void setprenom(String prenom ){
        this.prenom=prenom ;
    }
    @Override
    public String toString (){
        return "cin:" + cin +" nom:" +nom + "prenom:" + prenom ;
    }

}