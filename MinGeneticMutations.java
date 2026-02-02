import java.util.*;
public class MinGeneticMutations {
    public static int minGenetic(String startGene, String endGene, String[] bank){
        Set<String> bankSet = new HashSet<>();
        for(String s : bank){
            bankSet.add(s);
        }
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(startGene);
        visited.add(startGene);
        if(!bankSet.contains(endGene))return -1;
        int level = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            while(size -- > 0){
                String curr = queue.poll();
                if(curr.equals(endGene))return level;
                char[] currArray = curr.toCharArray();
                for(int i = 0; i < currArray.length; i++){
                    char original = currArray[i];
                    for(char ch : "ACGT".toCharArray()){
                        if(ch == original)continue;

                        currArray[i] = ch;
                        String neighbour = new String(currArray);
                        if(bankSet.contains(neighbour) && !visited.contains(neighbour)){
                            queue.add(neighbour);
                            visited.add(neighbour);
                        }

                    }
                    currArray[i] = original;
                }
            }
            level++;
        }
        return -1;
    }

    public static void main(String[] args){
        String startGene = "AAACCC";
        String endGene = "AACCCC";
        String[] bank = {"ACCCCC", "AACCCC", "AAAACC", "AAAAAC"};
        System.out.println(minGenetic(startGene, endGene, bank));
    }
}
