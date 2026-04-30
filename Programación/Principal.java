package es.canaveral.ejer.util;

import es.canaveral.ejercicio.data.Contacto;

public class Principal {
    public static void main(String[] args) {

        //buscar
        System.out.println("pruebas buscar");
        Contacto patron=new Contacto("Sira");
        for (Contacto y:agenda){
            if(patron.equals(y))
                System.out.println(y);
        }
        //borrar
        System.out.println("no puedes borrar");
        Contacto patron_borrado=new Contacto("Sira");
        agenda.remove(patron_borrado);
        for (Contacto z:agenda)
            System.out.println(z);


    }
}
