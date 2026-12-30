class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] state=new boolean[101];
        ArrayList<Integer> list=new ArrayList<>();
        for(int bulb:bulbs){
            state[bulb]=!state[bulb];
        }
        for(int i=0;i<=100;i++){
            if(state[i]){
                list.add(i);
            }
        }
        return list;
    }
}