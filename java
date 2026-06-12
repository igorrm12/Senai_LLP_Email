class Solution {
    public int numUniqueEmails(String[] emails) {
        java.util.Set<String> unique = new java.util.HashSet<>();
        for (String email : emails) {
            int atIndex = email.indexOf('@');
            String local = email.substring(0, atIndex);
            String domain = email.substring(atIndex + 1);
            int plusIndex = local.indexOf('+');
            if (plusIndex != -1) {
                local = local.substring(0, plusIndex);
            }
            local = local.replace(".", "");
            unique.add(local + "@" + domain);
        }
        return unique.size();
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] emails1 = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob.cathy@leetcode.com",
            "testemail+david@lee.tcode.com"
        };
        System.out.println(solution.numUniqueEmails(emails1));

        String[] emails2 = {"a@leetcode.com", "b@leetcode.com", "c@leetcode.com"};
        System.out.println(solution.numUniqueEmails(emails2));
    }
}
