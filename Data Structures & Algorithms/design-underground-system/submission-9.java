class UndergroundSystem {
    class Customer {
        String station;
        int time;

        Customer(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    private Map<Integer, Customer> customerMap; // customer -> [startStation, initialTime]
    private Map<String, List<Long>> durationMap; // trip -> [totalTime, count]

    public UndergroundSystem() {
        customerMap = new HashMap<>();
        durationMap = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        customerMap.put(id, new Customer(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        String startStation = customerMap.get(id).station;
        int time = t - customerMap.get(id).time;
        String key = startStation + "," + stationName;
        customerMap.remove(id);

        if (!durationMap.containsKey(key)) {
            List<Long> list = new ArrayList<>();
            list.add((long) time);
            list.add((long) 1);
            durationMap.put(key, list);
        } else {
            durationMap.get(key).set(0, durationMap.get(key).get(0) + time);
            durationMap.get(key).set(1, durationMap.get(key).get(1) + 1);
        }
    }

    public double getAverageTime(String startStation, String endStation) {
        String key = startStation + "," + endStation;
        return (double) durationMap.get(key).get(0) / durationMap.get(key).get(1);
    }
}
