package pkgCirculo;


public class Circulo {
    private float raio;
    private static final float PI = 3.14f;

    public void setRaio(float raio)
    {
        this.raio = raio;
    }

    public float getRaio()
    {
        return this.raio;
    }

    public float calcCircunferencia()
    {
        float circunferencia;
        return circunferencia = 2 * PI * raio;
    }

    public float calcArea()
    {
        float area;
        return area = PI * raio * raio;
    }

    public String exibirCalculo()
    {
        return  "Raio: " + getRaio() +
                "\nCircuferência: " + calcCircunferencia() +
                "\nÁrea: " + calcArea();
    }
}

