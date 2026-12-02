
package com.mycompany.projeto_ptda;

public class Sessao {
    //esta variavel estatica significa que e partilhada por toda a aplicação
    private static Utilizador utilizadorAtual;
    
    //regista o utilizador que acabou de fazer login na "memoria" do sistema 
    public static void setUtilizadorAtual (Utilizador user){
        utilizadorAtual = user;
    }
    
    //devolve os dados do utilizador que esta logado no momento
    //isto permite que qualquer ecra (Dashboard, perfil) saiba quem esta a usar a app 
    public static Utilizador getUtilizadorAtual(){
        return utilizadorAtual;
    }
    
    //termina a sessao
    //garante que os dados do user anterior sao removidos antes de outro entrar 
    public static void logout(){
        utilizadorAtual= null;
    }
}
