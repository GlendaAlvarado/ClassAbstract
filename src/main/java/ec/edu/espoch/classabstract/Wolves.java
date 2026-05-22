/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.classabstract;

public class Wolves extends Canids{
    @Override
    public String getscientificName(){
        return"Cani lupus";
    }
    @Override
    public String getsounds(){
        return "howling";
    }
    @Override
    public String getfood(){
        return"carnivorous";
    }
    @Override
    public String gethabitat(){
        return "forest";
    }
}
