/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package klasabstrak;

/**
 *
 * @author User
 */
public class SegiEmpat extends BangunDatar{
    public int panjang, lebar;
    
    @Override
    public void hitungLuas(){
        this.luas = panjang * lebar;
    }
    
    @Override
    public void hitungKeliling(){
        this.keliling = Math.pow(panjang * lebar, 2);
    }
}
