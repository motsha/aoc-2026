import module java.base;

void main() throws Exception{
    var queue = new PriorityQueue<Map.Entry<Integer, Long>>(Comparator.comparingLong(entry -> Long.MAX_VALUE - entry.getValue()));

    Files.readAllLines(Path.of("./input.txt"))
            .stream()
            .map(Integer::parseInt)
            .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
            .entrySet()
            .forEach(queue::offer);


    var orderedListOfFrequencies = new ArrayList<Integer>();

    var polled = queue.poll();
    do{
        orderedListOfFrequencies.add(polled.getKey());
    }while ((polled = queue.poll()) != null);

    int mostFrequent =
            orderedListOfFrequencies.get(0)
            *orderedListOfFrequencies.get(1)
            *orderedListOfFrequencies.get(2);
    IO.println("Most Frequent: "+mostFrequent);


    int size = orderedListOfFrequencies.size();

    int leastFrequent =
            orderedListOfFrequencies.get(size - 1 )
                    *orderedListOfFrequencies.get(size - 2)
                    *orderedListOfFrequencies.get(size - 3);
    IO.println("Most Frequent: "+leastFrequent);

}


