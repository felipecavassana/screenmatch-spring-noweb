package com.fcarvalho.screenmatch.service;

import com.fcarvalho.screenmatch.model.Episode;
import com.fcarvalho.screenmatch.model.EpisodeDTO;
import com.fcarvalho.screenmatch.model.SeasonDTO;
import com.fcarvalho.screenmatch.model.SerieDTO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class SerieService {
    private final String URL = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=dba06b5e";

    public Scanner lecture = new Scanner(System.in);
    public RestApiService restApiService = new RestApiService();
    public ConversorDTO conversorDTO = new ConversorDTO();

    public void showMenu() {
        System.out.printf("Digite o nome de uma série: ");
        String title = lecture.nextLine();

        var json = restApiService.get(URL + title.replace(" ", "+") + API_KEY);

        SerieDTO serieByTitle = conversorDTO.mapperJson(json, SerieDTO.class);
        System.out.println(serieByTitle);

        List<SeasonDTO> seasonDTOList = new ArrayList<>();
        for (int i = 1; i <= serieByTitle.totalSeasons(); i++) {
            json = restApiService.get(URL + title.replace(" ", "+") +"&season=" + i + API_KEY);
            SeasonDTO lostSeason = conversorDTO.mapperJson(json, SeasonDTO.class);
            seasonDTOList.add(lostSeason);
        }
        seasonDTOList.forEach(System.out::println);

//        seasonDTOList.forEach(t -> {
//            t.episodes().forEach(e -> {
//                System.out.println(e.title());
//            });
//        });

//        List<EpisodeDTO> allEpisodes = seasonDTOList.stream()
//                .flatMap(e -> e.episodes().stream())
//                .collect(Collectors.toList());
//
//        allEpisodes.stream()
//                .filter(e -> !e.rating().equalsIgnoreCase("N/A"))
//                .sorted(Comparator.comparing(EpisodeDTO::rating).reversed())
//                .limit(5)
//                .forEach(System.out::println);

        List<Episode> listEpisode = seasonDTOList.stream()
                .flatMap(s -> s.episodes().stream()
                        .map(edto -> new Episode(s.season(), edto))
                ).collect(Collectors.toList());

        listEpisode.stream()
                .sorted(Comparator.comparing(Episode::getRating).reversed())
                .limit(5)
                .forEach(System.out::println);

        System.out.printf("A partir de que ano voce deseja ver os episodios?: ");
        var searchYear = lecture.nextInt();
        lecture.nextLine();

        LocalDate searchDate = LocalDate.of(searchYear, 1, 1);
        listEpisode.stream()
                .filter(e -> e.getReleased()!=null && e.getReleased().isAfter(searchDate))
                .forEach(e -> System.out.println(
                        "Season: "+ e.getSeason() +
                                ", Episose: "+ e.getEpisode() +
                                ", Title: "+ e.getTitle() +
                                ", Data: "+ e.getReleased().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                ));

        System.out.printf("Digite um trecho do nome do episodio: ");
        var partTitle = lecture.nextLine();
        Optional<Episode> firstTitle = listEpisode.stream()
                .filter(p -> p.getTitle().toUpperCase().contains(partTitle.toUpperCase()))
                .findFirst();

        if (firstTitle.isPresent()){
            System.out.println("Episode founded! Season: "+ firstTitle.get().getSeason());
        } else {
            System.out.println("Episode not found");
        }
        firstTitle.ifPresent(System.out::println);

        Map<Integer, Double> ratingPerSeason = listEpisode.stream()
                .filter(p -> p.getRating() != 0.0)
                .collect(Collectors.groupingBy(Episode::getSeason, Collectors.averagingDouble(Episode::getRating)));
        System.out.println("Rating per season: "+ ratingPerSeason);

        DoubleSummaryStatistics est = listEpisode.stream()
                .filter(p -> p.getRating() != 0.0)
                .collect(Collectors.summarizingDouble(Episode::getRating));
        System.out.println("Statistics: "+ est);
    }
}
