public class MiddleArray{

    public static void main(String[] args) {
        middle(null);
    }
    public static int[] middle(int[] array){
        if(array.length<=2){
            return new int[0];
        }

        int[] middleArray = new int[array.length-2];
        int index=1;
        while(index<array.length){
            middleArray[index-1]=array[index];
            index++;
        }

        return middleArray;
    }
}