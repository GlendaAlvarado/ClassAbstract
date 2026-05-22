/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.classabstract;

public class Cats extends Felines{
   @Override
    public String getscientificName(){
        return"Felis silvestris catus";
    }
    @Override
    public String getsounds(){
        return "meowing";
    }
    @Override
    public String getfood(){
        return"mice";
    }
    @Override
    public String gethabitat(){
        return "domestic";
    }

}
