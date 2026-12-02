
void main() {
Scanner input = new Scanner(System.in);
int senha = 0;
int senhaPredefinida = 2026;


while(senha != 505){

    System.out.println("digite a senha: ");

    senha = input.nextInt();

    if(senha != senhaPredefinida){
        System.out.println("Senha incorreta tente novamente");
    }

else{
        System.out.println("Acesso autorizado!");
    }

}
}


