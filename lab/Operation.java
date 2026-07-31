class AddSub {
    int a = 10, b = 20;

    void add() {
        int Total = a + b;
        System.out.println("Addition = "+Total);
    }

    void subtract() {
        int sub = b - a;
        System.out.println("Subtraction = " + sub);
    }
}

class MulDiv extends AddSub {
    void mult() {
        int mul = a * b;
        System.out.println("Multiplication = " + mul);
    }

    void div() {
        float div = (float) b / a;
        System.out.println("Division = " + div);
    }
}

class Operation {
    public static void main(String[] args) {
        MulDiv ob = new MulDiv();
        
        ob.add();
        ob.subtract();
        ob.mult();
        ob.div();
    }
}
