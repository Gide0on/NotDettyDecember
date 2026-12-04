import java.util.Arrays;
public class WordToArray{
	public static char [] wordsToArray(String word){
		return word.toCharArray();
	
	} 
	
	public static void main(String[] args){
		System.out.println(Arrays.toString(wordsToArray("I am a Software Developer")));
	
	}
}
