class Solution {
    public boolean isHappy(int n) {
        // Firstly, find a way to calculate the squares of its digits


        // Create a HashSet to stored the value
        HashSet<Integer> set = new HashSet<>();

        while (n != 1) {

            // Create a variable to store the sum
            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n = n / 10;
            }

            n = sum;

            if (set.contains(n)) {
                return false;
            }

            set.add(n);

        }

        return true;
    }

}
