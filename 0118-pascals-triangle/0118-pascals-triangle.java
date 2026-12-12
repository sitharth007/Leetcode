class Solution {


    static List<Integer> ncr(int n){
        List<Integer> inner = new ArrayList<>(); 
        long num = 1;
        inner.add(1);
        for(int i = 0;i < n; i++){
            num = num * (n - i);
            num = num / (i+1);
            inner.add((int)num);
        }
        return inner;
    }

    public List<List<Integer>> generate(int n) {
        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0;i < n;i++){
            List<Integer> inner = new ArrayList<>();
            result.add(ncr(i));
        }
        return result;
    }
}