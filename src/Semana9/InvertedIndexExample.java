package Semana9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class InvertedIndexExample {

    public static void main(String[] args) {
        // Sample documents
        List<String> documents = Arrays.asList(
                "El veloz zorro marrón saltó sobre el perro perezoso.",
                "El perro perezoso durmió al sol."
        );

        // Build the inverted index
        Map<String, Set<Integer>> invertedIndex = buildInvertedIndex(documents);

        // Print the inverted index
        System.out.println("Inverted Index:");
        for (Map.Entry<String, Set<Integer>> entry : invertedIndex.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // Perform a search query
        String query = "marron";
        System.out.println("\nSearching for: \"" + query + "\"");
        Set<Integer> searchResults = search(query, invertedIndex);
        System.out.println("Documents containing \"" + query + "\": " + searchResults);
    }

    public static Map<String, Set<Integer>> buildInvertedIndex(List<String> documents) {
        Map<String, Set<Integer>> invertedIndex = new HashMap<>();

        for (int docId = 0; docId < documents.size(); docId++) {
            String document = documents.get(docId);
            // Tokenize the document into words, normalize (lowercase), and remove punctuation
            String[] words = document.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

            for (String word : words) {
                if (!word.isEmpty()) {
                    invertedIndex.computeIfAbsent(word, k -> new HashSet<>()).add(docId);
                }
            }
        }
        return invertedIndex;
    }

    public static Set<Integer> search(String query, Map<String, Set<Integer>> invertedIndex) {
        Set<Integer> resultSet = new HashSet<>();
        boolean firstTerm = true;

        // Tokenize the query
        String[] queryTerms = query.toLowerCase().replaceAll("[^a-zA-Z ]", "").split("\\s+");

        for (String term : queryTerms) {
            if (!term.isEmpty()) {
                Set<Integer> documentsForTerm = invertedIndex.get(term);
                if (documentsForTerm == null) {
                    // If any term is not found, no document matches the entire query
                    return new HashSet<>();
                }
                if (firstTerm) {
                    resultSet.addAll(documentsForTerm);
                    firstTerm = false;
                } else {
                    // For subsequent terms, intersect with the current result set
                    resultSet.retainAll(documentsForTerm);
                }
            }
        }
        return resultSet;
    }
}