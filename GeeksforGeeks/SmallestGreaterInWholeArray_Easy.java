// https://www.geeksforgeeks.org/problems/smallest-greater-elements-in-whole-array2751/1

class Solution {

    public ArrayList<Integer> greaterElement(int[] arr) {
        // code here
        int[] brr=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            brr[i]=arr[i];
        }
        Arrays.sort(brr);
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length-1;i++){
            map.put(brr[i],brr[i+1]);
        }
        map.put(brr[brr.length-1],-10000000);
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            list.add(map.get(arr[i]));
        }
        return list;
    }
}
