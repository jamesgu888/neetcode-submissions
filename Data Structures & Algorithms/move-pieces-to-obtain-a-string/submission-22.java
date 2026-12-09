class Solution {
    public boolean canChange(String start, String target) {
        int n = start.length();
        int i = 0;

        for (int j = 0; j < n; j++) {
            char piece = target.charAt(j);
            if (piece == '_') continue;

            while (i < n && start.charAt(i) == '_') i++;

            if (i == n || start.charAt(i) != piece) return false;
            if (piece == 'L' && i < j) return false;
            if (piece == 'R' && i > j) return false;
            i++;
        }

        while (i < n && start.charAt(i) == '_') i++;
        return i == n;
    }
}