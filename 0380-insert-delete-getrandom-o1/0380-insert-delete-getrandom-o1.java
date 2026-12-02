class RandomizedSet {
    private ArrayList<Integer> list;
    private HashMap<Integer,Integer> map;
    public RandomizedSet() {
        list = new ArrayList<>();
        map = new HashMap<>();
    }
    public boolean search(int val){
         return map.containsKey(val);
    }
    
    public boolean insert(int val) {
        if(search(val)) return false;
        list.add(val);
        map.put(val,list.size()-1);
        return true;
    }
    
    public boolean remove(int val) {
          if(!search(val)) return false;
          int ind = map.get(val); // gives the index of the element
          list.set(ind,list.get(list.size()-1)); //replacing the element with the last element in the list
          map.put(list.get(ind),ind);
           map.remove(val);
           list.remove(list.size()-1);
          return true;
    }
    
    public int getRandom() {
        Random rand = new Random();
        return list.get(rand.nextInt(list.size()));
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */