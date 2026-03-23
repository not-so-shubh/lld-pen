class FountainInk implements InkWriteBehavior {
    int inkLevel;
    public FountainInk() {
        this.inkLevel = 10000; // Assuming a new pen starts with 10000 units of ink
    }
    public void write(String text) {
        for(int i = 0; i < text.length(); i++ ){
            if(inkLevel <= 0) {
                System.out.println("No ink left. Please refill.");
                return;
            }
            System.out.print(text.charAt(i));
            inkLevel = inkLevel - 3; // Assuming fountain pen uses 3 units of ink per character 
        }
        System.out.println();
        System.out.println("Written by fountain pen.");

    }

    public void refill(String color) {
        this.inkLevel = 10000;
        System.out.println("Refilling fountain pen with color: " + color);
    }
}