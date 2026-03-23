class GellInk implements InkWriteBehavior {
    int inkLevel;
    public GellInk() {
        this.inkLevel = 10000; // Assuming a new pen starts with 10000 units of ink
    }
    public void write(String text) {
        for(int i = 0; i < text.length(); i++ ){
            if(inkLevel <= 0) {
                System.out.println("No ink left. Please refill.");
                return;
            }
            System.out.print(text.charAt(i));
            inkLevel = inkLevel - 2; // Assuming gel pen uses 2 units of ink per character
        }
        System.out.println();
        System.out.println("Written by gel pen.");
    }

    public void refill(String color) {
        this.inkLevel = 10000;
        System.out.println("Refilling gel pen with color: " + color);
    }
}