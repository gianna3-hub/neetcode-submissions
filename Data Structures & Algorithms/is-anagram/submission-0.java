class Solution {
    public boolean isAnagram(String s, String t) {

    if(s.length() != t.length()){
        return false;
    }

    //key = Char, val = frequency
    HashMap<Character, Integer> isValid = new HashMap<>();
    for (int i = 0; i < s.length(); i++){
        if(isValid.containsKey(s.charAt(i))){
            int currFreq = isValid.get(s.charAt(i));
            isValid.put(s.charAt(i), currFreq + 1);
        } else {
            isValid.put(s.charAt(i), 1);
        }
    }

    for(int i = 0; i < t.length(); i++){
        if(!isValid.containsKey(t.charAt(i))){
            return false;
        } else {
            if(isValid.containsKey(t.charAt(i))){
                int currFreq = isValid.get(t.charAt(i));
                if ((currFreq - 1) < 0){
                    return false; 
                }
                isValid.put(t.charAt(i), currFreq - 1);
            }
        }
    }

    return true;
    }
}
