class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int c=0;
        for(int i=0;i<n;i++)
        {
            freq[s.charAt(i)-'a']++;
        }
        List<Integer> ls = new ArrayList<>();
        for(int i=0;i<26;i++)
        {
            if(freq[i]>0)
            {
                c++;
                ls.add(freq[i]);
            }
        }
        Collections.sort(ls);
        int ans=0;
        int j=0;
        while(c>k)
        {
            ans+=ls.get(j);j++;c--;
        }
        return ans;
    }
}