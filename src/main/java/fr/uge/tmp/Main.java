package fr.uge.tmp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public int choice(int int_num){
        if (int_num > 5){
            int_num++; int_num--;
            IO.println(int_num);
            return int_num;
        }else{
            IO.println(5 - int_num);
            return 5 - int_num;
        }
    }

    static void main() {
        var intNum = Integer.parseInt(IO.readln("Enter a number: "));

        var main = new Main();
        main.choice(intNum);
    }
}
