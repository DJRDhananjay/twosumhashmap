public class Main
{
	public static void main(String[] args) {
		int arr[]={2,7,11,15};
		int target=9;
		int left=0;
		int right=arr.length-1;
		while(left<right){
		    int sum=arr[left]+arr[right];
		    if(sum<target){
		        left++;
		    }else if(sum>target){
		        right--;
		    }else{
		        int result[]=new int[]{left+1,right+1};
		        System.out.print(result[0]+" "+result[1]);
		        break;
		    }
		}
		
	}
}
