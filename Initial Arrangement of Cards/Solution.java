import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        Deque<Integer> dq = new ArrayDeque<>();
        
        // Simulate the process in reverse from n down to 1
        for (int k = n; k >= 1; k--) {
            // 1. Place card k back at the front
            dq.addFirst(k);
            
            // 2. Undo the k front-to-back moves by moving from back to front
            int moves = k % dq.size();
            for (int i = 0; i < moves; i++) {
                dq.addFirst(dq.removeLast());
            }
        }
        
        return new ArrayList<>(dq);
    }
}
