class Solution {

    public String encode(List<String> strs) {
        StringBuffer buffer = new StringBuffer();
        for(String s : strs){
            buffer.append(s.length()).append('#').append(s);
        }
        return buffer.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int hash = str.indexOf('#' , i);
            int len = Integer.parseInt(str.substring(i , hash));
            int start = hash + 1;
            list.add(str.substring(start , start + len));
            i = start + len;
        }
        return list;
    }
}
