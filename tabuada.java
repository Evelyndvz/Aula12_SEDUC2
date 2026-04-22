import  static java.lang.IO.*;
void main() {
    int número = Integer.parseInt(readln("Digite o número da tabuada:"));
    for (int i = 1; i <= 10; i ++) {
        IO.println(i + "x " + número + "=" + (i * número));

    }
}
