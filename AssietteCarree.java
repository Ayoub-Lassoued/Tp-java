class AssietteCarree extends Assiette {
    protected double code ;
    public AssietteCarree (int anne , double code){
        super(anne);
        this.code=code ;

    }
    @Override
    public double calculerSurface(){
        return  code*code;
    }
     @Override
    public int calculvaleur (){
       return 5 * super.calculvaleur();
    }
}
