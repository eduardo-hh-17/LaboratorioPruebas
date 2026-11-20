package net.eduardo.app;

/**
 * @author manana
 **/
public class Gato implements EmitirSonido{

    public String name;
    public int age;

    public Gato (String name, int age){
        this.name = name;
        this.age = age;
    }


    public void maullar(EmitirSonido sonido){
        sonido.mau(1, 'm');
    }

    @Override
    public String mau(int en, char x) {
        return "";
    }


}
