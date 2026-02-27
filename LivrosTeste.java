/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercicioaula;

/**
 *
 * @author Admin
 */
public class LivrosTeste {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int v = 56;
       int t = 104;
       int reestoque = 50;
       double caixa = 3600.90;
       int LeveDoisPagueUm = -2;

       
       
        ModeloLivros Mliv = new ModeloLivros();
       
        System.out.println("O total restante de livros é " + Mliv.livrosVendidos(t,v));
        System.out.println("Chegaram novos livros agr temos " + Mliv.reporEstoque(reestoque, v, t));
        System.out.println("Chegou o dia do pagamento cada funcionario recebera " + Mliv.DiaPagamento(caixa));
        System.out.println("Promoção na loja, LEVE DOIS PAGUE UM, tudo q vendemos do estoque sera dobrado, Vendemos " + Mliv.DiaPromoçao(LeveDoisPagueUm, v, t));
    }
    
}
