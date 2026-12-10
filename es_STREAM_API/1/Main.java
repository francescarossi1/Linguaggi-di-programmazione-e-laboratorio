import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<VideoGame> games = Arrays.asList(
                new VideoGame("The Witcher 3", "CD Projekt Red", "RPG", 29.99, 100),
                new VideoGame("Cyberpunk 2077", "CD Projekt Red", "RPG", 39.99, 60),
                new VideoGame("Hollow Knight", "Team Cherry", "Metroidvania", 14.99, 30),
                new VideoGame("Elden Ring", "FromSoftware", "RPG", 59.99, 120),
                new VideoGame("Ori and the Blind Forest", "Moon Studios", "Metroidvania", 19.99, 12),
                new VideoGame("Hades", "Supergiant Games", "Roguelike", 24.99, 25),
                new VideoGame("Dead Cells", "Motion Twin", "Roguelike", 24.99, 20));

        // TODO Calcola e stampa il totale delle ore di gioco stimate per ogni genere

        Map<String, Integer> ore_tot_pergenere = games.stream()
                .collect(Collectors.groupingBy(
                        VideoGame::getGenre,
                        Collectors.summingInt(VideoGame::getEstimatedHours)));

        System.out.println("Ore totali di gioco per genere");
        ore_tot_pergenere.forEach((genre, totalHours) -> System.out.println(genre + ": " + totalHours + " ore"));

        // prezzo medio giochi di genere RPG
        double media = games.stream()
                .filter(g -> "RPG".equals(g.getGenre()))
                .mapToDouble(VideoGame::getPrice)
                .average()
                .orElse(0.0);

        System.out.println("Prezzo medio dei giochi RPG: "+ media);
    }
}
