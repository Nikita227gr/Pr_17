package z3;

class FindRepeats {
    static int numberOfRepeats(String text, String substring) {
        int count = 0;
        // код метода
        StringBuilder sb = new StringBuilder(text);
        if(sb.indexOf(substring) != -1){
            count++;
            sb.delete(sb.indexOf(substring), sb.indexOf(substring) + substring.length());
        }
        return count;
    }
}