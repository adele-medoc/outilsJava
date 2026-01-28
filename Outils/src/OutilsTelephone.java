public class OutilsTelephone {

    private OutilsTelephone() {}

    public static String formatNumeroTelephone(String numero) {
        String p1 = "^(\\+33)";
        String p2 ="[ /.-]";
        numero = numero.trim();
        numero = numero.replaceAll(p1,"0");
        numero = numero.replaceAll(p2,"");
        StringBuilder sb = new StringBuilder(numero);
        if (!numero.matches("\\d{10}")){
            numero = "<< numero incorrect >>";
            return numero;
        }else {
            for (int i=2;i<14;i+=3){
                sb.insert(i,".");
            }
            return sb.toString();
        }
    }
}
