class Solution {

    public String encode(List<String> strs) {
        String res = "";
        for(String str : strs){
            res += str.length() + "#" + str;
        }
        return res;
    }

    public List<String> decode(String str) {
        int ind = 0;
        String curr = "";
        List<String> res = new ArrayList<>();
        while(ind < str.length()){
            if(str.charAt(ind) == '#') {
                int currNum = Integer.parseInt(curr);
                res.add(str.substring(ind+1, ind+currNum+1));
                ind += currNum;
                curr = "";
            }
            else{
                curr += str.charAt(ind);
            }
            ind++;
        }
        return res;
    }
}
