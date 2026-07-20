import java.util.Scanner;
public class JogoDaForca {

    public static void main(String[] args) {

        Scanner scanner =  new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String palavraSecreta = scanner.next().toUpperCase();
        scanner.nextLine();

        char[] palavraOculta = new char[palavraSecreta.length()];

        int tentativas = palavraSecreta.length();

        boolean venceu = false;
        
        for(int i = 0; i < palavraSecreta.length(); i++){
            palavraOculta[i] = '_';

        }
        
        System.out.println("A palavra possui " + palavraSecreta.length() + " letras");
        System.out.println(String.valueOf(palavraOculta));
        System.out.println("Voce possui " + tentativas + " tentativas");

        while (tentativas > 0) {

            boolean acertou = false;
            System.out.println("Digite uma letra: ");
            char letra = scanner.next().toUpperCase().charAt(0);

            for(int i = 0; i < palavraSecreta.length(); i++){

                if(palavraSecreta.charAt(i) == letra){

                    palavraOculta[i] = letra;
                    acertou = true;
                }
                
            }
            System.out.println(String.valueOf(palavraOculta));

            if(!acertou){
                tentativas--;
                System.out.println("Letra incorreta");
                System.out.println("Tentativas restantes: " + tentativas);
            }else{

                System.out.println("Letra correta");
            }
            
            if(String.valueOf(palavraOculta).equals(palavraSecreta)){

                
                venceu = true;
                break;

            }
        }
        
            if(!venceu){
                System.out.println("Fim de jogo");
                System.out.println("Voce perdeu");
                System.out.println("Tentatvas restantes: " + tentativas);
                System.out.println("A palavra era: " + palavraSecreta);
            }else{
                
                System.out.println("Parabens voce venceu o jogo");
                System.out.println("Tentativas restantes: " + tentativas);
                System.out.println("A palavra era: " + palavraSecreta);
            }
        
        
        
            scanner.close();
        
        }
        

    }
    

