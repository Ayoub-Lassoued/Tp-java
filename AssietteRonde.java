 class AssietteRonde extends Assiette {
    protected double rayon ;
    public  AssietteRonde (int anne,double rayon ){
        super(anne);
        this.rayon=rayon;
    }
    @Override
    public double calculerSurface(){
        return 3.14 * rayon*rayon;
    }
   
}