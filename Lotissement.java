public class Lotissement implements GestionProprite {

    protected Proprite[] tabprop;
    protected int nombre;
    protected int maxp;

    // Constructeur
    public Lotissement(int capacite) {
        tabprop = new Proprite[capacite];
        this.nombre = 0;
        this.maxp = capacite;
    }

    // Affichage des propriétés
    @Override
    public void afficheProprite() {

        for (int i = 0; i < nombre; i++) {

            System.out.println(
                    tabprop[i].toString()
                            + " | Montant à payer : "
                            + tabprop[i].calcullmpot()
                            + "\n"
            );
        }
    }

    // Ajouter une propriété
    @Override
    public boolean ajouter(Proprite p) {
        if (nombre < maxp) {
            tabprop[nombre] = p;
            nombre++;
            return true;
        } else {
            return false;
        }
    }


    @Override
    public boolean supprimer(Proprite p) {

        int index = -1;

        // البحث على propriété بنفس id
        for (int i = 0; i < nombre; i++) {
            if (tabprop[i].id == p.id) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }


        for (int j = index + 1; j < nombre; j++) {
            tabprop[j - 1] = tabprop[j];
        }

        nombre--;
        return true;
    }


    public Proprite getPropriteByIndex(int i) {

        if (i <= 0 || i > nombre) {
            return null;
        }

        return tabprop[i - 1];
    }


    public int getPieces() {
        int n = 0;

        for (int j = 0; j < nombre; j++) {
            if (tabprop[j] instanceof PropritePR) {
                n += ((PropritePR) tabprop[j]).getNbpiece();
            }
        }

        return n;
    }
}
