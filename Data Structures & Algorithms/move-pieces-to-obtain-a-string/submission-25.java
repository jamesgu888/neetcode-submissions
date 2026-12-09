class Solution {
    public boolean canChange(String start, String target) {
        if (start.equals(target)) return true;

        int n = start.length();
        int i = 0;
        int j = 0;

        while (j < n) {
            if (i == j) {
                while (j < n && start.charAt(j) == target.charAt(j)) j++;
                if (j == n) return true;
                i = j;
            }

            char piece = target.charAt(j++);
            if (piece == '_') continue;

            char source;
            do {
                if (i == n) return false;
                source = start.charAt(i++);
            } while (source == '_');

            if (source != piece) return false;

            if (piece == 'L' ? i < j : i > j) return false;
        }

        while (i < n && start.charAt(i) == '_') i++;
        return i == n;
    }
}