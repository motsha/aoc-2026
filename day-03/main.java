

void main() throws IOException {



    List<List<Integer>> matrixList = Files.readAllLines(
            Path.of("/Users/niklasmeyer/projects/github/aoc-2026/day-03/input.txt")
    ).stream().map(l ->
        l.chars().boxed().map(character -> character == '#' ? 1: 0).toList()
    ).toList();

    int vertical = matrixList.size();
    int horizontal = matrixList.getFirst().size();


    // Convert to array for "cleaner" access in loop
    Integer[][] matrix = new Integer[vertical][];
    for (int i = 0; i < matrixList.size(); i++) {
        matrix[i] = matrixList.get(i).toArray(new Integer[0]);
    }

    int squares = 0;

    for (int i = 0; i < vertical; i++) {
        for (int j = 0; j < horizontal; j++) {
            if(matrix[i][j] == 0){
                continue;
            }
            // Find next corner to the right
            int stepsVertical = 0;
            for(int jj = j + 1; jj < horizontal; jj++){
                stepsVertical++;
                if(matrix[i][jj] == 0) {
                    continue;
                }
                // Found a corner, two "bottom" corner are needed

                // Breakout, bottom reached
                if((i + stepsVertical) >= vertical){
                    break;
                }

                if(matrix[i + stepsVertical][j] == 1 && matrix[i + stepsVertical][jj] == 1){
                    // Found a square
                    squares += 1;
                }


            }
        }
    }

    IO.println("Number of squares: " + squares);

}