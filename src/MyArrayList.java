import java.util.Objects;

public class MyArrayList {
    private boolean listState = true;
    private String[] myArray =  new String[5];
    private int myListLength;

    public boolean IsEmpty() {
        return listState;
    }

    public boolean add(String element) {
        listState = false;
        if(myListLength == myArray.length) {
            increaseArray(myArray.length);
        }
       this. myArray[myListLength] = element;
       myListLength++;
       return listState;
    }
    private void increaseArray(int index){
        int count = 0;
        int newSize = index;
        String[] newArray = new String[newSize*2];
        for(String content:myArray){
            newArray[count++] = content;
        }
        myArray = newArray;
    }
    public void add(int index, String element) {
        listState = false;
        if(index > myArray.length){
            increaseArray(index);

        }

        this. myArray[index] = element;
        myListLength=index+1;
    }

    public int size() {
        return myListLength;
    }

    public void clear() {
        for(int index=0;index<myListLength;index++){
            myArray[index] = null;
        }
        myListLength = 0;
    }

    public boolean contain(String element) {
        for(String content:myArray){
            if(Objects.equals(content, element)){
                return true;
            }
        }
        return false;
    }

    public String get(int number) {
        return myArray[number];
    }

    public int indexOf(String element) {
        int count = 0;
        for(String content:myArray){
            if(Objects.equals(content, element)){
                return count;
            }
            count++;
        }
        return -1;
    }

    public String remove(int index) {
        String element = myArray[index];
        myArray[index] = null;
        return element;
    }

    public String set(int index, String elements) {
        String element = myArray[index];
        myArray[index] = elements;
        return element;
    }

    public Object cloned() {
        int count = 0;
        String [] newArray = new String[myListLength];
        for (int i = 0; i < myListLength; i++) {
            newArray[count] = myArray[i];
            count++;
        }
        return newArray;
    }
}
