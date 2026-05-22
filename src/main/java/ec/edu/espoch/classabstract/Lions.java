/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.classabstract;

public class Lions extends Felines{
    @Override
    public String getscientificName(){
        return"Panthera leo";
    }
    @Override
    public String getsounds(){
        return "roaring ";
    }
    @Override
    public String getfood(){
        return"carnivorous";
    }
    @Override
    public String gethabitat(){
        return "grassland";
    }
}
