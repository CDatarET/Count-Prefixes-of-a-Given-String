public class Solution {
    public int CountPrefixes(string[] words, string s) {
        int p = 0;
        foreach(string w in words){
            if (s.StartsWith(w)) p++;
        }

        return(p);
    }
}
