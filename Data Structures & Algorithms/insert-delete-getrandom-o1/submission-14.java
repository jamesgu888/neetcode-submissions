class RandomizedSet {
    private Map<Integer, Integer> map; // val -> idx
    private List<Integer> list;

    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
    }
    
    public boolean insert(int val) {
        if (!map.containsKey(val)) {
            map.put(val, list.size());
            list.add(val);
            return true;
        }
        
        return false;
    }
    
    public boolean remove(int val) {
        if (map.containsKey(val)) {
            int idx = map.get(val);
            int lastElement = list.get(list.size() - 1);
            list.set(idx, lastElement);
            map.put(lastElement, idx);
            list.remove(list.size() - 1);
            map.remove(val);
            return true;
        }

        return false;
    }
    
    public int getRandom() {
        int random = (int) Math.floor(Math.random() * list.size());
        return list.get(random);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */