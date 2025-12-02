public class large{ 
	public String letter(String str){	
StringBuilder output = new StringBuilder();
	for(int i = 0; i<str.length(); i++){
		int val = 1;
		while(i != str.length()-1 && str.charAt(i) == str.charAt(i+1)){
			i++;
			val++;
		}
		output.append(str.charAt(i));
		
		String st = String.valueOf(val);
		for(int k = 0;k<st.length();k++){
			output.append(st.charAt(k));

		}
	}
		return output.toString();}
} 
 public static void main(String arags[])
 {
	String word ="abababbba";
	large ob = new large();
	String a = ob.letter(word);
	System.out.println(word);
 }