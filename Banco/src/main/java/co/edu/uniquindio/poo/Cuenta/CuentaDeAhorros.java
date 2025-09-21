package co.edu.uniquindio.poo.Cuenta;

import javax.swing.*;

public class CuentaDeAhorros extends Cuenta{
    protected boolean esActiva;
    protected float restar;

    public CuentaDeAhorros(float saldo, int numConsignaciones, int numRetiros, float tasaAnual, float comisionMensual, boolean esActiva,  float restar) {
        super(saldo, numConsignaciones, numRetiros,tasaAnual,comisionMensual);
        this.esActiva = esActiva;
        this.restar = restar;
    }
    public boolean getEsActiva() {
        return esActiva;
    }
    public void setEsActiva(boolean esActiva) {
        this.esActiva = esActiva;
    }

    //metodos

    public boolean esActiva(){
        if(getSaldo() >= 10000){
            return esActiva = true;
        }else{
            return esActiva = false;
        }
    }

    @Override
    public float consignarDinero(){
        if(esActiva){
            float dinero = Float.parseFloat(JOptionPane.showInputDialog(null, "Cuanto quieres consignar: ")) ;
            saldo = dinero + saldo;
        }
        return saldo;
    }

    @Override
    public float retirarDinero(){
        if(esActiva==true){
            float dinero= Float.parseFloat(JOptionPane.showInputDialog(null,"cuanto dinero desea retirar: "));

            if (dinero<saldo){
                if(extractoMensual() == 0){
                    saldo= saldo-dinero;
                    comisionMensual += 1;
                }else{
                    saldo= saldo-dinero-restar;
                    comisionMensual += 1;
                }

            }else{
                JOptionPane.showMessageDialog(null, "Saldo insuficiente");
            }

        }
        return saldo;
    }

    @Override
    public float interesMensual(){
        float resultado = 0;
        return resultado;
    }

    @Override
    public float extractoMensual(){

        if(esActiva){
            if(comisionMensual>=4){
                restar = 1000;
            }
            else{
                restar = 0;
            }
        }
        return restar;
    }

    @Override
    public String toString() {
        return "CuentaDeAhorros{" +
                "esActiva=" + esActiva +
                ", saldo=" + saldo +
                ", transacciones=" + numConsignaciones + numRetiros +
                ", comisionMensual=" + comisionMensual +
                '}';
    }
}
