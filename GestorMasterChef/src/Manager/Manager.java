package Manager;

import Model.Participant;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Manager {
    public static List<Participant> loadParticipantsBlue(){
        List<Participant> participants = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(
                new FileReader("files/cocina_azul.txt")
        )){
            String line;

            while ((line = bufferedReader.readLine()) != null){
                participants.add(new Participant(line));
            }

            System.out.println("Participantes de Cocina Azul cargados: "+ participants.size());
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error: El fichero cocina_azul.txt no se ha encontrado \n" +
                    "Asegúrate de que el fichero se encuentra en la carpeta files.");
        }
        return participants;
    }

    public static List<Participant> loadParticipantsRed(){
        List<Participant> participants = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(
                new FileReader("files/cocina_roja.txt")
        )){
            String line;

            while ((line = bufferedReader.readLine()) != null){
                participants.add(new Participant(line));
            }
            System.out.println("Participantes de Cocina Roja cargados: "+ participants.size());
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error: El fichero cocina_roja.txt no se ha encontrado. \n" +
                    "Asegúrate de que el fichero se encuentra en la carpeta files.");
        }
        return participants;
    }


    public static void createFile(List<Participant> participants){
        File directory = new File("files");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        try (BufferedWriter bufferedWriter = new BufferedWriter(
                new FileWriter("files/participantes.txt")
        )){
            for (Participant participant: participants){
                bufferedWriter.write(participant.toString());
                bufferedWriter.newLine();
            }
            System.out.println("Fichero 'participantes.txt' generado con "+ participants.size() +" participantes ordenados " +
                    "alfabéticamente. ");
            System.out.println();

        } catch (IOException e) {
            System.out.println("Error al generar el fichero participantes.txt");
        }
    }
}
