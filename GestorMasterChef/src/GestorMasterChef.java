import Model.Participant;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

import static Manager.Manager.*;

public class GestorMasterChef {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        List<Participant> participantsRed = new ArrayList<>();
        List<Participant> participantsBlue = new ArrayList<>();
        List<Participant> participantsOrden = null;
        String option = "";

        do {
            menu();

            option = bufferedReader.readLine();
            System.out.println("Tu elección: " + option);

            switch (option.toUpperCase()) {
                case "1" -> {
                    participantsRed = loadParticipantsRed();
                    participantsBlue = loadParticipantsBlue();
                    participantsOrden = ordenarParticipantesNombre(participantsRed, participantsBlue);
                }
                case "2", "3", "4", "5" -> {
                    if (participantsOrden == null) {
                        System.out.println("Los ficheros aun no han sido cargados.\n");
                    } else {
                        switch (option) {
                            case "2" -> {
                                mostarParticipantes(participantsOrden);
                                System.out.println();
                            }
                            case "3" -> buscarParticipante(bufferedReader, participantsRed, participantsBlue);
                            case "4" -> createFile(participantsOrden);
                            case "5" -> estadisticas(participantsRed, participantsBlue, participantsOrden);
                        }
                    }
                }
                case "FIN" -> System.out.println("Saliendo del programa. ¡Hasta pronto! ");
                default -> System.out.println("Opción no encontrada \n");
            }
        } while (!option.equalsIgnoreCase("FIN"));
    }

    private static void menu() {
        System.out.println("--- MENÚ MASTERCHEF ---");
        System.out.println("1. Cargar ficheros de participantes");
        System.out.println("2. Mostrar todos los participantes");
        System.out.println("3. Buscar participante por nombre");
        System.out.println("4. Generar figero participantes.txt");
        System.out.println("5. Mostrar estadísticas");
        System.out.println("Escribe 'FIN' para salir");
    }

    private static void buscarParticipante(BufferedReader bufferedReader, List<Participant> participantsRed, List<Participant> participantsBlue) throws IOException {
        System.out.println("Escribe el nombre del participante: ");
        String name = bufferedReader.readLine();
        boolean found = false;
        for (Participant participant: participantsRed){
            if (name.equalsIgnoreCase(participant.getName())){
                System.out.println("El participante "+ participant +" pertenece al equipo Rojo.");
                found = true;
            }
        }
        for (Participant participant: participantsBlue){
            if (name.equalsIgnoreCase(participant.getName())){
                System.out.println("El participante "+ participant +" pertenece al equipo Azul.");
                found = true;
            }
        }
        if (!found){
            System.out.println("El participante "+ name +" no esta en la lista.");
        }
        System.out.println();
    }

    private static void estadisticas(List<Participant> participantsRed, List<Participant> participantsBlue, List<Participant> participantsOrden) {
        System.out.println("--- ESTADÍSTICAS ---");
        System.out.println("Participantes en Cocina Roja : "+ participantsRed.size());
        System.out.println("Participantes en Cocina Azul : "+ participantsBlue.size());
        System.out.println("Total de participantes       : "+ participantsOrden.size());
        System.out.println();
    }

    private static List<Participant> ordenarParticipantesNombre(List<Participant> participantsRed, List<Participant> participantsBlue){
        List<Participant> participants = new ArrayList<>();
        participants.addAll(participantsRed);
        participants.addAll(participantsBlue);
        participants.sort(Comparator.comparing(Participant::getName));
        return participants;
    }

    private static void mostarParticipantes(List<Participant> participants) {
        for (Participant participant: participants){
            System.out.println(participant);
        }
    }
}
