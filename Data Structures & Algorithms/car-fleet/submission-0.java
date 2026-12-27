class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
        int n=position.length;
        for(int i=0;i<n;i++){
           map.put(position[i],speed[i]);
        }
        Stack<Double>stack=new Stack<>();
        for(int pos: map.descendingKeySet()){
            double time=(double)(target-pos)/map.get(pos);
            if(stack.isEmpty() || time>stack.peek()){
            stack.push(time);
        }
        }
        return stack.size();
    }
}
