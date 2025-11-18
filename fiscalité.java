public class fiscalité {
    public static void main(String[] args) {
        Persone p1=new Persone(1,"ayoub","lassoued") ;
        Persone p2=new Persone (2,"med","slim");
        Persone p3=new Persone (3,"eya   ","ls");
        Lotissement l=new Lotissement(10);
        l.ajouter(new PropritePR(1,p1,"Corniche",350,4));
        l.ajouter(new Villa(2,p2,"Dar Chaabane", 400,6,true));
        l.ajouter(new Appartement(3,p2,"Hammamet",1200,8, 3));
        l.ajouter(new PropritePF(4,p3,"Korba", 1000, 50,true));
        l.ajouter(new PropritePF(5,p1,"Bir Bouragba",2500, 400, false));
        l.afficheProprite();
        System.out.println("Nombre global des piece : "+l.getPieces() );
        double min= l.maxp;
        int x=0;
        for(int j=0;j<l.nombre;j++){
            if(l.tabprop[j] instanceof PropritePR){
                if (((PropritePR)l.tabprop[j]).calcullmpot()<min){
                    min=((PropritePR)l.tabprop[j]).calcullmpot();
                    x=j;
                }
            }
        }
        System.out.println("--- La propriété privée qui paye le moins d’impôts, : "+l.tabprop[x] + " le montant : "+min);
        l.supprimer(l.tabprop[2]);
        l.afficheProprite();
        System.out.println("--- Lotissement Privé ---");
        Lotissement lt= new LotissementPrivee(10);
        lt.ajouter(new PropritePR(1,p1,"Corniche",350,4));
        lt.ajouter(new Villa(2,p2,"Dar Chaabane", 400,6,true));
        lt.ajouter(new Appartement(3,p2,"Hammamet",1200,8, 3));
        lt.ajouter(new PropritePF(4,p3,"Korba", 1000, 50,true));
        lt.ajouter(new PropritePF(5,p1,"Bir Bouragba",2500, 400, false));
        lt.afficheProprite();
        System.out.println("--- Supprimé l adress Dar chaabane ---");
        lt.supprimer(lt.tabprop[1]);
        lt.afficheProprite();
        System.out.println("Get proprité by index :");
        System.out.println(lt.getPropriteByIndex(1));
    }}