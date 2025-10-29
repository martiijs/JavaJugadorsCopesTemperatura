/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package acccd.ra2.pràctica.pkg2;

//imports a afegir
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ACCCDRA2Pràctica2 {

    public static void main(String[] args) throws IOException, Exception {
        menu();
        int opcio = 0;
        while (opcio != 5) {
            Scanner teclado = new Scanner(System.in); //Creem objecte de escáner o lectura
            System.out.println("");
            System.out.println("  --Escull opció: ");
            opcio = teclado.nextInt(); //cridem metode nextInt per llegar el numero i guardar a opcio.
            System.out.println("");
            Seleccio(opcio); //Executem exercici escollit.
        }
    }

    private static void exercici1() throws IOException, Exception {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println("Error al registrar el driver de PostgreSQL: " + ex);
        }

        Connection connection = null;
        connection = DriverManager.getConnection(
                "jdbc:postgresql://127.0.0.1:5432/clash",
                "postgres", "accedir");

        Statement stmt = connection.createStatement();

        // Consulta per obtenir jugadors i resultats de les seves partides
        String query = "SELECT j.name AS jugador, p.resultat "
                + "FROM jugadors j "
                + "JOIN partides p ON j.id = p.idjug1 OR j.id = p.idjug2 "
                + "ORDER BY j.name";

        ResultSet rs = stmt.executeQuery(query);

        // Per mantenir el seguiment de quin jugador estem processant
        String jugadorActual = "";
        int partidaCounter = 1;

        // Mostrem els resultats agrupats
        while (rs.next()) {
            String jugador = rs.getString("jugador");
            String resultat = rs.getString("resultat");

            if (!jugador.equals(jugadorActual)) {
                // Si trobem un nou jugador, canviem el context i reiniciem el comptador
                if (!jugadorActual.isEmpty()) {
                    System.out.println(); // Espai per separar jugadors
                }
                jugadorActual = jugador;
                partidaCounter = 1;
                System.out.println("Jugador " + jugadorActual + ":");
            }

            // Mostrem la informació de la partida
            System.out.println("   Partida " + partidaCounter + ": " + resultat);
            partidaCounter++;
        }

        // Tanquem la connexió
        connection.close();
    }

    private static void exercici2() throws IOException, Exception {
        Connection connection = null;

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println("Error al registrar el driver de PostgreSQL: " + ex);
        }
        
        // Connectem amb la base de dades
        connection = DriverManager.getConnection("jdbc:postgresql://127.0.0.1:5432/clash","postgres", "accedir");

        // Creem l'objecte Scanner per demanar dades a l'usuari
        Scanner entrada = new Scanner(System.in);

        // Demanem les dades del nou jugador
        System.out.println("Entra el nom del jugador: ");
        String nom = entrada.nextLine();
        System.out.println("Entra el nivell (1-14): ");
        int nivell = entrada.nextInt();
        System.out.println("Entra les copes: ");
        int copes = entrada.nextInt();
        System.out.println("Entra l'or: ");
        int oro = entrada.nextInt();
        System.out.println("Entra les gemes: ");
        int gemes = entrada.nextInt();
        System.out.println("Entra les estrelles: ");
        int estrelles = entrada.nextInt();
        // Obtenim l'últim ID existent i l'incrementem en 1
        int id = ultimId() + 1;

        // Preparem la consulta per inserir el nou jugador
        PreparedStatement insertJug = connection.prepareStatement ("INSERT INTO jugadors (id, name, copes, oro, gemes, estrelles) VALUES (?, ?, ?, ?, ?, ?)");

        insertJug.setInt(1, id);
        insertJug.setString(2, nom);
        insertJug.setInt(3, copes);
        insertJug.setInt(4, oro);
        insertJug.setInt(5, gemes);
        insertJug.setInt(6, estrelles);

        // Executem l'actualització
        int filesAfegides = insertJug.executeUpdate();

        if (filesAfegides > 0) {
            System.out.println("El jugador ha estat afegit correctament!");
        } else {
            System.out.println("No s'ha pogut afegir el jugador.");
        }
    }
  

    private static int ultimId() throws SQLException {
        int id = 0;
        Connection connection = null;
        // Database connect
        // Connectamos con la base de datos
        connection = DriverManager.getConnection(
                "jdbc:postgresql://127.0.0.1:5432/clash",
                "postgres", "accedir");
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM jugadors order by id ASC");
            while (rs.next()) {
                id = rs.getInt("id");
            }
        } catch (SQLException ex) {
            System.err.print("Excepció de SQL: ");
            System.err.println(ex.getMessage());
        }
        connection.close();
        return id;
    }

    private static void menu() { //Imprimeix una serie de linies de text que permeten a l'usuari saber les opcións a les que pot accedir
        System.out.println("***************************");
        System.out.println("************MENÚ***********");
        System.out.println("1.- Llistat de jugadors i dades");
        System.out.println("2.- Veure jugador amb més copes");
        System.out.println("3.- Veure temperatures màximes i mínimes del 2015, 2016 i 2017");
        System.out.println("4.- Sortir");
        System.out.println("Escull l'opció desitjada");
        System.out.println("***************************");
    }

    private static void Seleccio(int opcio) throws IOException, Exception {
        switch (opcio) {
            case 1:
                exercici1();
                break;
            case 2:
                exercici2();
                break;
            case 3:
                //exercici3();
                break;
            case 4:
                //exercici4();
                break;
        }
    }
}
