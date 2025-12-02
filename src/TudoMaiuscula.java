public class TudoMaiuscula extends ProcessadorTextoBase {
    
    // Implementa apenas o método que varia: conversão para Maiúsculo
    @Override
    protected char[] converterCaracteres(char[] chars) {
        System.out.println("  [Maiúscula] Convertendo todos os caracteres para MAIÚSCULO.");
        String temp = new String(chars).toUpperCase();
        return temp.toCharArray();
    }
}