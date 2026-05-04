public class App {
    public static void main(String[] args) throws Exception {
        int size = 100;
        int [] arreglo = generate (size);
        
    }

    public int [] generate (int size){
        int [] array = new int [size];
        for(int i= 0;1<size; i++){
            int numero = (int) (Math.random()*10000);
            array [i] = numero;
        }
        return array;
    }

}
