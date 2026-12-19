class Solution {
    public boolean isAnagram(String s, String t) {

Map<Character, Integer> cntS = new HashMap<>();
Map<Character, Integer> cntT = new HashMap<>();

for (char c : s.toCharArray()) {
    cntS.put(c, cntS.getOrDefault(c, 0) + 1);
}

for (char c : t.toCharArray()) {
    cntT.put(c, cntT.getOrDefault(c, 0) + 1);
}

 return cntS.equals(cntT);
    }
}
