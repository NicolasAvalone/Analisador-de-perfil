void main (){
    Scanner scan = new Scanner(System.in);

    System.out.println("== CADASTRO E ANALISADOR DE PERFIL ==");
    System.out.print("Digite o seu nome completo: ");
    String nomeCompleto = scan.nextLine();
    System.out.print("Digite o seu ano de nascimento: ");
    int anoNascimento = scan.nextInt();
    System.out.print("Digite sua pontuação atual n sistema (ex: 85.75): ");
    double pontuacao = scan.nextDouble();
    System.out.println("\n------------------------");
    System.out.println("    RESULTADO DA ANALISA");
    System.out.println("------------------------");
    String nomeFormatado = formatarNome(nomeCompleto);
    String primeiroNome = obterPrimeiroNome(nomeCompleto);
    System.out.println(primeiroNome);
}

private String obterPrimeiroNome(String nomeCompleto) {
    String nomeLimpo = nomeCompleto.trim();
    int indiceEspaco = nomeLimpo.indexOf(" ");
    System.out.println(indiceEspaco);

    if (indiceEspaco == -1){
        return nomeLimpo;
    }
    return nomeLimpo.substring(0, indiceEspaco);
}

public static String formatarNome(String nomeCompleto) {
    String nomeLimpo = nomeCompleto.trim().toUpperCase();
    return nomeLimpo;
}