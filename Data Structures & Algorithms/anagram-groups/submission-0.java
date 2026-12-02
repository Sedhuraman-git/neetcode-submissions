class Solution {
    private static String SortheArray(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String val = new String(chars);
        return val;
    } 
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> map = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            String str = strs[i];
            String sorted = SortheArray(str);

            if(map.containsKey(sorted)){ 
                map.get(sorted).add(str);
            }else{
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(sorted , list);
            }
        }
        List<List<String>> result = new ArrayList<>();
        for (List<String> value : map.values()) {
            result.add(value);
        }
        return result;
    }
}
