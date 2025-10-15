package samplepackage;

public class VotingList {

	public static boolean voterCheck(int z) {
		boolean a;
		if (z>18)
		{
			 a=true;
		}
		else
		{
			a=false;
			
		}
		return a;
	}
	public static void main(String[] args) {
		System.out.println(VotingList.voterCheck(22)); 
		
	}

}
