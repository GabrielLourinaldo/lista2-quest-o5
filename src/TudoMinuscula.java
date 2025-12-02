public class TudoMinuscula extends ProcessadorTextoBase {

    // Implementa apenas o método que varia: conversão para Minúsculo
    @Override
    protected char[] converterCaracteres(char[] chars) {
        System.out.println("  [Minúscula] Convertendo todos os caracteres para minúsculo.");
        String temp = new String(chars).toLowerCase();
        return temp.toCharArray();
    }
}