public class KokoEatingBananas {
    
    public int minEatingSpeed(int[] piles, int totalHours) {
        
        int low = 1;
        int high = findMaximumPile(piles);
        
        while(low < high) {
            
            int mid = low + (high - low) / 2;
            
            if(canFinish(piles, totalHours, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        
        return low;
    }
    
    private boolean canFinish(int[] piles, int totalHours, int eatingSpeed) {
        
        int requiredHours = 0;
        
        for(int bananas : piles) {
            requiredHours += (bananas + eatingSpeed - 1) / eatingSpeed;  
            // ceiling division
        }
        
        return requiredHours <= totalHours;
    }
    
    private int findMaximumPile(int[] piles) {
        int maximum = 0;
        
        for(int bananas : piles) {
            maximum = Math.max(maximum, bananas);
        }
        
        return maximum;
    }
    
    public static void main(String[] args) {
        KokoEatingBananas obj = new KokoEatingBananas();
        
        int[] piles = {3, 6, 7, 11};
        int totalHours = 8;
        
        System.out.println(obj.minEatingSpeed(piles, totalHours));
    }
}
