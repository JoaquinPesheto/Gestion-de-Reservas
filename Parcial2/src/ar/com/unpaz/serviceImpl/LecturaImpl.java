package ar.com.unpaz.serviceImpl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;

import ar.com.unpaz.model.Reserva;
import ar.com.unpaz.model.ReservaPremium;
import ar.com.unpaz.model.ReservaSimple;
import ar.com.unpaz.service.Lectura;

public class LecturaImpl implements Lectura {

    @Override
    public HashMap<Integer, Reserva> leerArchivo() {

        HashMap<Integer, Reserva> reserva = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader("reserva.txt"));

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] array = linea.split(",");

                String tipo = array[0];
                int codigo = Integer.parseInt(array[1]);
                String cliente = array[2];
                int cantidadNoches = Integer.parseInt(array[3]);
                double precioXnoche = Double.parseDouble(array[4]);

                Reserva reser = null;

                if (tipo.equalsIgnoreCase("P")) {

                    String servicioExtra = array[5];

                    reser = new ReservaPremium(
                            tipo,
                            codigo,
                            cliente,
                            cantidadNoches,
                            precioXnoche,
                            servicioExtra);

                } else {

                    reser = new ReservaSimple(
                            tipo,
                            codigo,
                            cliente,
                            cantidadNoches,
                            precioXnoche);
                }

                reserva.put(codigo, reser);
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return reserva;
    }
}
			
	