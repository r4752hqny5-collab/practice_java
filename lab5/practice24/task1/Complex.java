package practice24.task1;

public class Complex {
    private int real;
    private int imaginary;

    public Complex() {
        this(0, 0);
    }

    public Complex(int real, int imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public int getReal() {
        return real;
    }

    public int getImaginary() {
        return imaginary;
    }

    @Override
    public String toString() {
        if (imaginary < 0) {
            return real + " - " + Math.abs((long) imaginary) + "i";
        }
        return real + " + " + imaginary + "i";
    }
}
