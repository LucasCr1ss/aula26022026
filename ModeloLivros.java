package exercicioaula;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class ModeloLivros {
    public int livrosVendidos (int t, int v) {
        return t-v;
    }
    public int reporEstoque (int reestoque, int v, int t) {
        return t-v+reestoque;
    }
    public double DiaPagamento (double caixa) {
        return caixa/3;
    }
    public int DiaPromoçao (int LeveDoisPagueUm, int v,int t) {
        return (v-t)*LeveDoisPagueUm;
    } 
}
