class MyHashMap {

    ArrayList<Integer> key = new ArrayList<>();
    ArrayList<Integer> value = new ArrayList<>();

    public MyHashMap() {

    }

    public void put(int k, int v) {
        int index = key.indexOf(k);

        if(index != -1) {
            value.set(index, v);
        }
        else {
            key.add(k);
            value.add(v);
        }
    }

    public int get(int k) {
        int index = key.indexOf(k);

        if(index != -1) {
            return value.get(index);
        }

        return -1;
    }

    public void remove(int k) {
        int index = key.indexOf(k);

        if(index != -1) {
            key.remove(index);
            value.remove(index);
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */