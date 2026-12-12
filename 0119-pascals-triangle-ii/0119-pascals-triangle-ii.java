class Solution {
    public List<Integer> getRow(int r) {
        List<Integer> result = new ArrayList<>();

        for(int i = 0;i <= r;i++){
            result.add(ncr(r , i));
        }
        return result;
    }

    static int ncr(int n , int r){
        long num = 1;
        for(int i = 0;i < r;i++){
            num = (num)* (n - i);
            num = (num) / (i + 1);
        }
        return (int)num;
    }
}