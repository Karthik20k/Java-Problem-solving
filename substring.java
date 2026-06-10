class Substring {
    public static void main(String[] s) {
        String[] strs = {"flower","flow","flight"};
        String pre = strs[0];
        for(String word : strs){
            int i = 0, j = 0;
            while(i<pre.length() && j<word.length()){
                if(pre.charAt(i) == word.charAt(j)){
                    i++;
                    j++;
                }
                else{
                    break;
                }
            }  
            pre = pre.substring(0,j);
        }
        System.out.println(pre);
    }
}
