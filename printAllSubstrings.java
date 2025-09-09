//Question: Print all substrings of a string. 
package strings;

public class printAllSubstrings {
    public static void main(String[] args) {
        String s="abcde";
        for(int i=0; i<=s.length(); i++){
            for (int j = i+1; j <= s.length(); j++) {
                System.out.print(s.substring(i,j)+" ");  // It will print from index i to index  j-1
            }
            System.out.println();
        }
    }
}
