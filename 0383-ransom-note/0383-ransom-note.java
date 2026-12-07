class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
       Map<Character, Integer> map = new HashMap<>();

    // 1. Add all available letters from magazine
    for (char x : magazine.toCharArray()) {
        map.put(x, map.getOrDefault(x, 0) + 1);
    }

    // 2. Subtract letters needed for ransomNote
    for (char x : ransomNote.toCharArray()) {
        int currentCount = map.getOrDefault(x, 0);
        if (currentCount == 0) {
            return false; // Not enough of this letter in magazine
        }
        map.put(x, currentCount - 1);
    }

    return true;
    }
}