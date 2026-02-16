class Solution {
    public int countPrefixes(String[] words, String s) {
        int p = 0;
        for (String w : words){
            if (s.startsWith(w)){
                p++;
            }
        }

        return(p);
    }
}

/*extend the byte count a little bit
  a little haiku-
  Empty soda can
  It sit by the side of road
  It contained Pepsi
*/
