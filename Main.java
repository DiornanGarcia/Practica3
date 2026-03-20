//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));


}

public static long factorial(int n) {
    int num = 1;
    for(int i = n; i > 1; i--){
        num = i*num;
    }
    return num;
}

public static long factoriaCOla(int n) {
    return factorialTail(n, 1);
}

private static long factorialTail(int n, long acc) {
    if (n <= 1) {
        return acc;
    }
    return factorialTail(n - 1, n * acc);
}