class RandomizedSet {

    // hashmap where (key, value) = (num val, id)
    // O(1) lookup and retrieval
    // arraylist: swap and pop for O(1) retrieval
    // swap the last val and current val -> then remove last val 

    private HashMap<Integer, Integer> map;
    private List<Integer> list;
    private Random rand;

    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
        rand = new Random();
    }
    
    public boolean insert(int val) {
        // if val already present return false
        if (map.containsKey(val)) return false;
        map.put(val, list.size());
        list.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        // if item not present return false
        if (!map.containsKey(val)) return false;

        int idx = map.get(val);
        int last = list.get(list.size() - 1);
        map.put(last, idx);
        list.set(idx, last); // swap both map & list

        map.remove(val);
        list.remove(list.size() - 1); // now remove last item

        return true;
    }
    
    public int getRandom() {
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