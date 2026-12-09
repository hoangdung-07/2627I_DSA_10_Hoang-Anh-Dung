import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class DijkstraShortestReach2 {

    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i = 0; i<=n ; i++){
            adj.add(new ArrayList<>());
        }
        for(List<Integer> edge : edges){
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);
            
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        
        boolean[] visited = new boolean[n+1];
        
        PriorityQueue<int[]> minPq = new PriorityQueue<>((a,b) -> Integer.compare(a[1], b[1]));
        minPq.add(new int[]{s,0});
        while(!minPq.isEmpty()){
            int[] cur = minPq.poll();
            int u = cur[0];
            int d = cur[1];
            
            if(visited[u]){
                continue;
            }
            visited[u] = true;
            
            for(int[] lk : adj.get(u)){
                int v = lk[0];
                int w = lk[1];
            
                if(!visited[v] && dist[u] + w < dist[v]){
                    dist[v] = dist[u] + w;
                    minPq.add(new int[]{v, dist[v]});
                }
            }
        }
        List<Integer> result = new ArrayList<>();
        for(int i = 1; i<=n; i++){
            if(i == s) continue;
            if(dist[i] ==Integer.MAX_VALUE){
                result.add(-1);
            }else{
                result.add(dist[i]);
            }
        }
        
        return result;

    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int n = Integer.parseInt(firstMultipleInput[0]);

                int m = Integer.parseInt(firstMultipleInput[1]);

                List<List<Integer>> edges = new ArrayList<>();

                IntStream.range(0, m).forEach(i -> {
                    try {
                        edges.add(
                            Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                        );
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                });

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = DijkstraShortestReach2.shortestReach(n, edges, s);

                bufferedWriter.write(
                    result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                    + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
