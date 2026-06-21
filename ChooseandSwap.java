//GFG problem of the day
//Language:Java
class Solution {
    public String chooseSwap(String s) {
        // code here
        char[] arr = s.toCharArray();

        int[] pos = new int[26];

        for(int i = 0; i < 26; i++) {
            pos[i] = -1;
        }

        for(int i = 0; i < arr.length; i++) {
            if(pos[arr[i] - 'a'] == -1) {
                pos[arr[i] - 'a'] = i;
            }
        }

        for(int i = 0; i < arr.length; i++) {

            for(char ch = 'a'; ch < arr[i]; ch++) {

                if(pos[ch - 'a'] > i) {

                    char c1 = arr[i];
                    char c2 = ch;

                    for(int j = 0; j < arr.length; j++) {

                        if(arr[j] == c1)
                            arr[j] = c2;

                        else if(arr[j] == c2)
                            arr[j] = c1;
                    }

                    return new String(arr);
                }
            }
        }

        return s;
    
    }
}
