class TimeMap {
    HashMap<String, TreeMap<Integer, String>> map;

    public TimeMap() {
        // time-based (key, value) data structure that can store multiple values
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        // stores (String) key with (String) value @ given (int) timestamp
        map.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        // return val s.t. set was called previously w/ /timestamp_prev <= timestamp
        TreeMap<Integer, String> vals = map.get(key);
        if (vals == null) return "";

        Map.Entry<Integer, String> entry = vals.floorEntry(timestamp);
        
        return entry == null? "" : entry.getValue();

    }
}
