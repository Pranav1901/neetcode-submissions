class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while(columnNumber > 26){
            sb.append((char)('A'+(columnNumber%26)-1));
            if(columnNumber > 26) columnNumber /= 26;
        }
        System.out.println(columnNumber);
        sb.append((char)('A'+(columnNumber-1)));
        return sb.reverse().toString();
    }
}