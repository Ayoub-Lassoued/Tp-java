abstract  class Proprite  {
    protected int id  ;
    protected Persone responsable;
    protected String adress ;
    protected double surface ;
    public Proprite (int id , Persone responsable , String adress , double surface) {
        this.id=id;
        this.responsable=responsable;
        this.adress=adress;
        this.surface=surface ;
    }
    @Override
    public String toString(){
        return "id: " + id + "responsable: " + responsable +"adress : " + adress + "surface :" + surface ;
    }
    abstract  double calcullmpot();


    }


    
