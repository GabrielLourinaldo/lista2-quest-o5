public abstract class ProcessadorTextoBase {

    // O Template Method: Define o esqueleto do algoritmo. 
    // Deve ser final para garantir que as subclasses não alterem a sequência.
    public final String converterTexto(String entrada) {
        // 1. Etapa Comum
        char[] caracteres = extrairCaracteres(entrada);
        
        // 2. Etapa Variável (Hook Method)
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        
        // 3. Etapa Comum
        String resultado = juntarCaractares(caracteresConvertidos);
        
        System.out.println("Processamento concluído: " + resultado);
        return resultado;
    }

    // Método Abstrato (Hook Method): Deve ser implementado pelas subclasses.
    // É o passo que realmente faz a conversão (Maiúsculo ou Minúsculo).
    protected abstract char[] converterCaracteres(char[] chars);

    // Método Comum 1: Implementado na classe base
    private char[] extrairCaracteres(String texto) {
        // Implementação real da extração
        System.out.println("  [Base] Extraindo caracteres da entrada.");
        return texto.toCharArray();
    }

    // Método Comum 2: Implementado na classe base
    private String juntarCaractares(char[] chars) {
        // Implementação real da junção
        System.out.println("  [Base] Juntando caracteres para formar a string final.");
        return new String(chars);
    }
}