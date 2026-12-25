class Solution {

    public String encode(List<String> strs) {
        if(strs.size() == 0) return "";

        StringBuilder sb = new StringBuilder();

        for(String str : strs){
            sb.append(str.length()).append('#').append(str);
        }

        System.out.print(sb.toString());

    return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();

        int i = 0;

        while(i < str.length()){
            int delim = str.indexOf('#', i);
            int len = Integer.parseInt(str, i, delim, 10);
            int start = delim + 1;
            int end = start + len;

            res.add(str.substring(start, end));
            i = end;
        }

    return res;
    }
}
