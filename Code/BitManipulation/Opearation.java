public class Opearation {
    private static void getIthBit(int n ,int i){
        int bitMask = 1 << i;
        if ((n & bitMask) == 0) {
            System.out.println("Bit at position " + i + " is 0");
        } else {
            System.out.println("Bit at position " + i + " is 1");
        }
    }
    private static int  setIthBit(int n ,int i){
        int bitMask = 1 << i;
        return n | bitMask;
    }
    private static int  clearIthBit(int n ,int i){
        int bitMask = ~(1 << i);
        return n & bitMask;
    }
    private static int  updateIthBit(int n ,int i, int newBit){
        int bitMask = 1 << i;
        if (newBit == 0) {
            return n & ~bitMask; // Clear the bit
        } else {
            return n | bitMask; // Set the bit
        }
    }
    private static int clearLstIbits(int n, int i) {
        int bitMask = ((~0)<<i); // Create a mask for the last i bits
        return n & bitMask; // Clear the last i bits
    }
    private static int clearRangebits(int n, int i, int j) {
        int a = (~0) << (j + 1); // Create a mask for the left part
        int b = (1 << i) - 1; // Create a mask for the right part
        int bitMask = a | b; // Combine both masks
        return n & bitMask; // Clear bits from i to j
    }
    public static void main(String[] args) {
        getIthBit(5, 0); // Should print 1
        getIthBit(5, 1); // Should print 0
        getIthBit(5, 2); // Should print 1
        System.out.println("Setting bit at position 2 in number 10:"+setIthBit(10, 2)); // Should print 14
        System.out.println("Clearing bit at position 1 in number 10:"+clearIthBit(10, 1)); // Should print 8  
    }
}
