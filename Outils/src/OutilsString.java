public class OutilsString {

    private OutilsString(){}

    public static String premiereLettreEnMajuscule(String nom){
        char premiereLettre = Character.toUpperCase(nom.charAt(0));
        nom = nom.replace(nom.charAt(0), premiereLettre);
        return nom;
    }
}
