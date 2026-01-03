package br.com.mfre;

/**
 * @author matheus.fre
 */
public class Calculadora {

        private float num1;
        private float num2;
        private float num3;
        private float num4;
        private float media;

    public float getNum1() {
        return num1;
    }

    public void setNum1(float num1) {
        this.num1 = num1;
    }

    public float getNum2() {
        return num2;
    }

    public void setNum2(float num2) {
        this.num2 = num2;
    }

    public float getNum3() {
        return num3;
    }

    public void setNum3(float num3) {
        this.num3 = num3;
    }

    public float getNum4() {
        return num4;
    }

    public void setNum4(float num4) {
        this.num4 = num4;
    }

    public float getMedia() {
        return media;
    }

    public void setMedia(float media) {
        this.media = media;
    }

    public float calcMedia() {
        this.media = (num1 + num2 + num3 + num4) / 4;
        return media;
    }
}

