/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.jpatienda;

/**
 *
 * @author Josel
 */
public class JPATienda {

    public static void main(String[] args) {
        ProductoDAO dao=new ProductoDAO();
        Producto p1=new Producto();
        p1.setNombre("PC");
        p1.setPrecio(15000);
        dao.insertar(p1);
        
        //buscar
        Producto uscado=dao.buscar(1);
        System.out.println("Producto encontrado: "+uscado.getNombre());
        
        //actualizar
        uscado.setPrecio(16000.50);
        dao.actualizar(uscado);
        
        //eliminar
        dao.eliminar(1);
    }
}
