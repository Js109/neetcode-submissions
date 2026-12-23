class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for(String str: strs) {
            encoded.append(str.length()).append('#');
            encoded.append(str);
        }

        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int index = 0;

        while(index < str.length()) {
            int delimiterIndex = str.indexOf('#', index);
            int length = Integer.parseInt(str.substring(index, delimiterIndex));
            index = delimiterIndex + 1;

            String decodedString = str.substring(index, index + length);
            result.add(decodedString);
            index = index + length;
        }

        return result;
    }
}
