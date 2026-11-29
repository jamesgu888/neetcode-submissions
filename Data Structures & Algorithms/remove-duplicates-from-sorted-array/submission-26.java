class Solution {
    public int removeDuplicates(int[] nums) {
        List<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        int k = 0;

        for (int num : nums) {
            if (!set.contains(num)) {
                k++;
                list.add(num);

            }
            
            set.add(num);
        }

        System.out.println(list);
        System.out.println(k);

        for (int i = 0; i < list.size(); i++) {
            nums[i] = list.get(i);
        }

        return k;
    }
}