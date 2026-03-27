package Ycolecoes.domain;

public class Smartphone {
    private String serialNumber;
    private String marca;

    public Smartphone(String serialNumber, String marca) {
        this.serialNumber = serialNumber;
        this.marca = marca;
    }
// Reflexivo : x.equals(x) tem que ser true
// Simétrico : se x.equals(y) é true, y.equals(x) também tem que ser true
// Transitivo : se x.equals(y) é true e y.equals(z) é true, então x.equals(z) também tem que ser true
// Consistente : o resultado de x.equals(y) tem que ser o mesmo em múltiplas chamadas, desde que os objetos não sejam modificados
// Para qualquer referência não nula x, x.equals(null) deve retornar false
    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(this == obj) return true;
        if(this.getClass()  != obj.getClass()) return false;
        Smartphone smartphone = (Smartphone) obj;
        return serialNumber != null && serialNumber.equals(smartphone.serialNumber);


    }

    public String getSerialNumber() {
        return serialNumber;
    }
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }


}
