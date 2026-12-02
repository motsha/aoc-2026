import module java.base;


// red (r), orange (o), yellow (y), green (g), blue (b), and violet
enum Color {

    RED(114,0),
    ORANGE(111,1),
    YELLOW(121,2),
    GREEN(103,3),
    BLUE(98,4),
    VIOLET(118,5);

    public int code;
    public int index;

    Color(int code, int index) {
        this.code = code;
        this.index = index;
    }

    public static  Color fromCharacter(int c) throws IllegalArgumentException{
        return switch (c){
            case 'r' -> RED;
            case 'o' -> ORANGE;
            case 'y' -> YELLOW;
            case 'g' -> GREEN;
            case 'b' -> BLUE;
            case 'v' -> VIOLET;
            default -> throw new IllegalArgumentException("Unexpected Argument of Chracter "+c);
        };
    }


}

void main() {
    String input = "ygrvvrygryygggroogvyvygyryvvrygyvorooovggrovvyggyooggyvygrygyryoyygryryrygogrorygyrgygogvrggrogyyvgorggoggrryrrgrgyyrrogyrygryyvyyrygvoroyyrrygryyooyrygyyryoyvgyyrvgvrygggvyoggvgyogrvgyyvvgoygyggvrgvvrryyyggyryvyvovyggroyryyyogrryygygyrgyyvgvggggrvyorrrvyyygoryrgogyyyrryyoyoyvryoyooyrgyoorrggyggyyoggyoggogvyggrgoovyygyrygoygygyvvrgrrvrgrgrvgvyoyygrogovryygoygygvyggggrvyrgrgggyyryryyyyryvygrgrrorgoyyrorvgygggoryyoyrryrggyvoggrrgyyoyggoyyyyorrgoygoogyryrvryvggygrgrrggyyrrgorygrgyyyyvyvrryrogyvgrvvryggvgyogryyvoggvyyryrgorrorryrgrrgvygorrrvyrgyyoyyogyyoggvyvgrgoovrryrrrroyoygyygvvgrvyorrgvgyvyvgyrrrryrgyogyogyoyryvyoyvyryyggorryrrvygyvyyygroygrvggyrrgyvyyrrrgvrrggyyvggvgrorrryorvrgrgyvryoorygoygoyyrvvgryyyryyryggvvvrrvgogyryorogrgrrrrryoygyyyrrgrryyyvvgvrorgyvgyvyogryryyrvgyyrgyovygyvrgryggggyggyyrgggggoyyyygrrgryryyyvryorygyvvgrgrgvgogyygyvyryryyogggryyrrygygyygvgrryvorryoygyooryorrrgoyyyvoyyvgvryygrygvoygvyryyvyygggyvoorgogygyrorvvrrrryryggyyogrvvr";

    Map<Integer, Long> characterCounts = input.chars().boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

    String newInput = "";

    // We start at RED, so first we get all the reds

    long redCount = characterCounts.remove(Color.RED.code);
    for (int i = 0; i < redCount; i++) {
        newInput += (char)Color.RED.code;
    }

    Color current = Color.RED;
    while (!characterCounts.isEmpty()){
        current = findNextBiggestColor(current);
        if(!characterCounts.containsKey(current.code)){
            continue;
        }
        long count = characterCounts.remove(current.code);
        for (int i = 0; i < count; i++) {
            newInput += (char) current.code;
        }
    }


    int steps = getStepsOfString(input);

    IO.println("Steps for original Input: "+steps);

    steps = getStepsOfString(newInput);
    IO.println("Steps for longest Input: "+steps);



}


Color findNextBiggestColor(Color current){
    int currentBiggest = -1;
    Color currentColor = null;
    for (Color nextMove : Color.values()) {
        int nextSteps  = (Color.values().length + (nextMove.index - current.index)) %  Color.values().length;
        if(currentBiggest < nextSteps){
            currentBiggest = nextSteps;
            currentColor = nextMove;
        }
    }
    return currentColor;
}

int getStepsOfString(String input){
    Color currentPos = Color.RED;
    int steps = 0;
    for (int i = 0; i < input.length(); i++) {
        int character = input.codePointAt(i);
        Color nextMove = Color.fromCharacter(character);

        int stepsToTake = (Color.values().length + (nextMove.index - currentPos.index)) %  Color.values().length;
        // Special Case when same color. We have to move a full cycle
        if(stepsToTake == 0){
            stepsToTake += Color.values().length;
        }

        steps += stepsToTake;

        currentPos = nextMove;
    }
    return steps;
}