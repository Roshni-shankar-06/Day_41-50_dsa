class Solution {
    public int minSwapsCouples(int[] row) {
        int n = row.length;
        int swaps = 0;
        
        // pos[personId] stores the current seat index of that person
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[row[i]] = i;
        }
        
        // Iterate through the seats two at a time (each couch/pair)
        for (int i = 0; i < n; i += 2) {
            int firstPerson = row[i];
            // XOR with 1 finds the partner: even -> +1 (e.g., 0->1), odd -> -1 (e.g., 1->0)
            int expectedPartner = firstPerson ^ 1;
            
            // If the person sitting next to them isn't their partner, swap them in
            if (row[i + 1] != expectedPartner) {
                swaps++;
                
                int currentNeighbor = row[i + 1];
                int partnerSeat = pos[expectedPartner];
                
                // Swap the neighbor with the expected partner in the row
                row[partnerSeat] = currentNeighbor;
                row[i + 1] = expectedPartner;
                
                // Update their seat positions in the tracking array
                pos[currentNeighbor] = partnerSeat;
                pos[expectedPartner] = i + 1;
            }
        }
        
        return swaps;
    }
}
