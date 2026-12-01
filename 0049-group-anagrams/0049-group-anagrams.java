class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> freq = new HashMap<>();
        for(int i = 0 ; i<strs.length ; i++){
            String s = strs[i];
            int[] num =new int[26];
            for(int j = 0; j<s.length();j++){
                char c = s.charAt(j);
                num[c-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int k =0 ; k<num.length ; k++){
                sb.append('#');
                sb.append(num[k]);
            }
            String str = sb.toString();
            if(!freq.containsKey(str)){
                freq.put(str ,new ArrayList<String>());
            }
            freq.get(str).add(s);
        }
        return new ArrayList(freq.values());
    }
}

// Approach: Frequency Array + HashMap
// Time: O(n * k)
// Space: O(n * k)

// Mistakes / Learnings:
// 1. ArrayList syntax: new ArrayList<>() (not ArrayList<>()).in hashmap line 18
// 2. freq.put(key, list) creates/stores a list.
// 3. freq.get(key).add(s) adds to an existing list. (in line 20 not neet to use .put just get and add new str)
// 4. Use '#' between frequencies to avoid ambiguous keys.
// 5. use `new ArrayList(freq.values());`