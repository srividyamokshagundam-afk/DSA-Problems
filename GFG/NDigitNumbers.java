class Solution {
    public static ArrayList<Integer> increasingNumbers(int n) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        
        if (n == 1) {
            ans.add(0);
        }
        
        generate(n, 0, 1, ans);
        return ans;
    }
    
    static void generate(int n, int num, int start, ArrayList<Integer> ans) {
        if (n == 0) {
            ans.add(num);
            return;
        }
        
        for (int d = start; d <= 9; d++) {
            generate(n - 1, num * 10 + d, d + 1, ans);
        }
    }
}
