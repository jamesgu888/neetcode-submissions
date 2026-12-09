class Solution {
    public boolean canChange(String start, String target) {
        int start_ptr = 0;
        int target_ptr = 0;

        while (target_ptr < target.length()) {
            if (target.charAt(target_ptr) == '_') {
                target_ptr++;
                continue;
            }

            while (start_ptr < start.length() && start.charAt(start_ptr) == '_') {
                start_ptr++;
            }

            if (start_ptr == start.length()) return false;

            if (target.charAt(target_ptr) != start.charAt(start_ptr)) return false;

            if (target.charAt(target_ptr) == 'L' && start_ptr < target_ptr) return false;

            if (target.charAt(target_ptr) == 'R' && start_ptr > target_ptr) return false;
            
            target_ptr++;
            start_ptr++;
        }

        while (start_ptr < start.length() && start.charAt(start_ptr) == '_') {
            start_ptr++;
        }

        return start_ptr == start.length();
    }
}
