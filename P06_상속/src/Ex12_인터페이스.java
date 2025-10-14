interface CopyMachine{ // interface 안에는 오직 미완성 메서드만 들어갈 수 있음
    void copy();
    int age = 30; // static final이 자동으로 붙음
}

interface PrintMachine{
    void print();
}

class Compound implements CopyMachine, PrintMachine{ // interface를 상속 받을 때 implements
    void a() {

    }

@Override
public void copy() {
    System.out.println("복사한다");
}

@Override
public void print() {
    System.out.println("프린트한다");
}
}
public class Ex12_인터페이스 {
    public static void main(String[] args) {
        Compound c = new Compound();
        c.copy();
        c.print();
        
        // static
        System.out.println(c.age);
        System.out.println(Compound.age);
//        c.age=99; //final 때문에 변경불가
        
        //업캐스팅 : 부모 = (부모)자식 
        CopyMachine c2 = new Compound(); // 업캐스팅
        c2.copy();
//      c2.print(); // 부모에 메소드가 없어서 오류
        
        PrintMachine c3 = new Compound();
        c3.print(); // 프린트를 하려면 Compound을 PrintMachine로 업캐스팅
        
        
    }
}