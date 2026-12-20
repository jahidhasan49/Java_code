package Lab_final_code.movie_sorting_1_a;

import java.util.*;

public class Collection {
    public static void main(String[] args) {

        // Actor List
        List<String> actors = Arrays.asList(
                "Leonardo DiCaprio",
                "Tom Cruise",
                "Robert Downey Jr.",
                "Leonardo DiCaprio",
                "Keanu Reeves",
                "Tom Cruise",
                "Keanu Reeves",
                "Cillian Murphy",
                "Robert Downey Jr.",
                "Leonardo DiCaprio",
                "Cillian Murphy",
                "Tom Cruise"
        );

        // Identify distinct actors using Set
        Set<String> uniqueActors = new HashSet<>(actors);

        // Create Map
        Map<String, Integer> actorMap = new HashMap<>();

        // Count each actor using Collections.frequency()
        for (String actor : uniqueActors) {

            int count = Collections.frequency(actors, actor);

            actorMap.put(actor, count);
        }

        // Display Result
        System.out.println("Actor and Total Movies:");

        for (Map.Entry<String, Integer> entry : actorMap.entrySet()) {
            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );
        }
    }
}
