class BallpointInk implements InkWriteBehavior {
    int inkLevel;
    public BallpointInk() {
        this.inkLevel = 10000; // Assuming a new pen starts with 100 units of ink
    }
    public void write(String text) {
        for(int i = 0; i < text.length(); i++ ){
            if(inkLevel <= 0) {
                System.out.println("No ink left. Please refill.");
                return;
            }
            System.out.print(text.charAt(i));
            inkLevel = inkLevel - 1; // Assuming ballpoint pen uses 1 unit of ink per character
        }
        System.out.println();
        System.out.println("Written by ballpoint pen.");
    }
    public void refill(String color) {
        this.inkLevel = 10000;
        System.out.println("Refilling ballpoint pen with color: " + color);
    }
}