class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int i=0;
        List<String>strList=new ArrayList<>();
        while(i<str.length()){
            int j=str.indexOf("#",i);
            int size=Integer.parseInt(str.substring(i,j));
            int k=j+1;
            strList.add(str.substring(k,k+size));
            i=k+size;
        }
        return strList;
    }
}
