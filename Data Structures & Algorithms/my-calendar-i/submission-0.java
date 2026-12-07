class MyCalendar {
    private TreeMap<Integer, Integer> bookings;

    public MyCalendar() {
        // double booking
        bookings = new TreeMap<>();
    }
    
    public boolean book(int startTime, int endTime) {
        // double booking - 2 events have nonempty intersection
        Map.Entry<Integer, Integer> prev = bookings.floorEntry(startTime);
        Map.Entry<Integer, Integer> next = bookings.ceilingEntry(startTime);

        if (prev != null && prev.getValue() > startTime) return false;
        if (next != null && next.getKey() < endTime) return false;

        bookings.put(startTime, endTime);

        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */