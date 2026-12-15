class TimeMap {
    class Pair {
        String value;
        int timestamp;
        public Pair(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }
    HashMap<String, List<Pair>> hm;
    public TimeMap() {
        hm = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        hm.computeIfAbsent(key,k-> new ArrayList<>()).add(new Pair(value, timestamp));
    }

    public String get(String key, int timestamp) {
        if (!hm.containsKey(key)) {
            return "";
        }

        List<Pair> list = new ArrayList<>(hm.get(key));
        int l = 0;
        int r = list.size() - 1;
        String result = "";
        while (l <= r) {
            int mid = l + (r - l) / 2;
            Pair pair = list.get(mid);
            if (pair.timestamp == timestamp) {
                return pair.value;
            } else if (pair.timestamp < timestamp) {
                result = pair.value;
                l = mid + 1;
            } else if (pair.timestamp > timestamp) {
                r = mid - 1;
            }
        }
        return result;
    }
}
