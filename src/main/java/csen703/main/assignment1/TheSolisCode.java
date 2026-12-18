package csen703.main.assignment1;

import java.util.ArrayList;

public class TheSolisCode {
	public static char ConvertNumbersToText(int x) {
		char f='1';
		switch(x) {
		case 1: f='a';break;
		case 2: f='b';break;
		case 3: f='c';break;
		case 4: f='d';break;
		case 5: f='e';break;
		case 6: f='f';break;
		case 7: f='g';break;
		case 8: f='h';break;
		case 9: f='i';break;
		case 10: f='j';break;
		case 11: f='k';break;
		case 12: f='l';break;
		case 13: f='m';break;
		case 14: f='n';break;
		case 15: f='o';break;
		case 16: f='p';break;
		case 17: f='q';break;
		case 18: f='r';break;
		case 19: f='s';break;
		case 20: f='t';break;
		case 21: f='u';break;
		case 22: f='v';break;
		case 23: f='w';break;
		case 24: f='x';break;
		case 25: f='y';break;
		case 26: f='z';break;

		}
		return f;
	}
	 
	public static Integer ifPasseddoubleZeros(String Code) {
	if(Code.isEmpty()) {
		return 1;
	}
	if(Code.equals("0")) {
		return 0;
	}
	if(Code.length()==1) {
		return 1;
	}
//	if(Code.length()==2&& Code.charAt(0)!='0'&&Code.charAt(1)=='0') {
//		return 1;
//	}
	String java = Code.substring(0,2);
	if(java.equals("00")) {
		return 0;
	}

	int anbar=Integer.parseInt(java);
	if(anbar<10&&java.charAt(0)=='0') {
		return ifPasseddoubleZeros(Code.substring(2));
	}
	if(anbar>26) {
		return ifPasseddoubleZeros(Code.substring(1));
	}
	else {
		return ifPasseddoubleZeros(Code.substring(1))+ifPasseddoubleZeros(Code.substring(2));
	}

	}
	public static Integer SolisDecodeDiv(String Code) {
		
//		 char lastIndex= Code.charAt(Code.length()-1);
//		 if(lastIndex=='0') {
//			 return 0;
//		 }
		 return ifPasseddoubleZeros(Code);
		
	 }
	 public static Integer SolisDecodeDP(String Code) {
		 if(Code.isEmpty()) {
			 return 1;
		 }
		 if(Code.length()==1&&Code.charAt(0)=='0') {
			 return 0;
		 }
		 if(Code.length()==1&&Code.charAt(0)!='0') {
			 return 1;
		 }
		 int z=Code.length();
		 int [] encryptionLength= new int[z+1];
		 encryptionLength[z]=1;
		 int loopVariant=z-1;
		 boolean flag=false;
		 while (loopVariant>=0) {
			 if(Code.charAt(loopVariant)!='0') {
				 encryptionLength[loopVariant]=encryptionLength[loopVariant]+encryptionLength[loopVariant+1];
			 }
			 if(loopVariant+1<z) {
				 flag=true;
			 }
			 if(flag) {
				 int java = Integer.parseInt(Code.substring(loopVariant, loopVariant + 2)); 
				 if(java>=1&&java<=26) {
					 encryptionLength[loopVariant]=encryptionLength[loopVariant]+encryptionLength[loopVariant+2];
				 }
			 }
			 loopVariant--;
			 
		 }
		 return encryptionLength[0];
	 }
	 public static ArrayList<String> SolisDecodedResults(String Code){
		    ArrayList<String> result = new ArrayList<String>();
		    if(Code.isBlank()) {
		        return result;
		    }
		    int length = Code.length();
		    ArrayList<ArrayList<String>> loopedArrayList = new ArrayList<>();
		    for (int i = 0; i <= length; i++) {
		        loopedArrayList.add(new ArrayList<String>());
		    }
		    loopedArrayList.get(0).add("");
		    
		    for (int i = 1; i <= length; i++) {
		        String j = "" + Code.charAt(i - 1);
		        int onebefore = Integer.parseInt(j);
		        if (onebefore >= 1 && onebefore <= 9) {
		            char letter = ConvertNumbersToText(onebefore);
		            ArrayList<String>  indexArray=loopedArrayList.get(i - 1);
		            ArrayList<String>  addedNewList=loopedArrayList.get(i );
		            for(int loop=0;loop<indexArray.size();loop++) {
		            	String old= indexArray.get(loop);
		            	String newbie=old+letter;
		            	addedNewList.add(newbie);
		            }

		        }
		        
		        if (i >= 2) {
		            String x1 = "" + Code.charAt(i - 2);
		            int x1final = Integer.parseInt(x1);
		            String x2 = "" + Code.charAt(i - 1);
		            int x2final = Integer.parseInt(x2);
		            int twoNumbersbefore = x1final * 10 + x2final;

		            if (twoNumbersbefore >= 1 && twoNumbersbefore <= 26) {
		                char letter = ConvertNumbersToText(twoNumbersbefore);
		                ArrayList<String>  indexArray=loopedArrayList.get(i - 2);
			            ArrayList<String>  addedNewList=loopedArrayList.get(i );
			            for(int loop=0;loop<indexArray.size();loop++) {
			            	String old= indexArray.get(loop);
			            	String newbie=old+letter;
			            	addedNewList.add(newbie);
			            }
		            }
		        }
		    }

		    return loopedArrayList.get(length);
		}
	 
	 public static void main(String[] args) {
      String x="111";
      int j =Integer.parseInt(x);
      System.out.print(SolisDecodeDiv(x));
	 }
}

