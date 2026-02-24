public class prefixsumquery {
    public static void main(String[] args) {
        int[] arr = {3,1,4,1,5,9};
        int n = arr.length;

        int[] prefix = new int[n];
        prefix[0] = arr[0];

        for(int i = 1; i<n; i++){
            prefix[i]= prefix[i-1] + arr[i];
        }

        int[][] queries = {{1,3},{0,2},{2,5}};

        for(int i=0; i<queries.length; i++){
            int l =queries[i][0];
            int r =queries[i][1];

            int sum;

            if(l>0){
                sum = prefix[r] - prefix[l - 1];
            }
            else{
                sum=prefix[r];
            }
            System.out.println(sum);
        }
    }
}
