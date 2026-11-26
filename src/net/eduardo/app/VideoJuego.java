package net.eduardo.app;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

/**
 * @author manana
 **/
public class VideoJuego implements Comparable <VideoJuego>, Serializable {
    private String title, autor;
    private Genero genero;
    private int pag;
    private  transient LocalDate fecha;
    private double ranking;



    public VideoJuego(String title, String autor, Genero genero, int pag, LocalDate fecha, double ranking) {
        this.title = title;
        this.autor = autor;
        this.genero = genero;
        this.pag = pag;
        this.fecha = fecha;
        this.ranking = ranking;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public int getPag() {
        return pag;
    }

    public void setPag(int pag) {
        this.pag = pag;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getRanking() {
        return ranking;
    }

    public void setRanking(double ranking) {
        this.ranking = ranking;
    }

    @Override
    public String toString() {
        return "VideoJuego{" +
                "title='" + title + '\'' +
                ", autor='" + autor + '\'' +
                ", genero=" + genero +
                ", pag=" + pag +
                ", fecha=" + fecha +
                ", ranking=" + ranking +
                '}';
    }


    public String getCSV(){
        return title + ";" + autor + ";" + genero + ";" + pag + ";" + fecha + ";" + ranking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o ) return true;
        if(o instanceof  VideoJuego juego){

            return Objects.equals(title, juego.title) && Objects.equals(autor, juego.autor) && genero == juego.genero && Objects.equals(fecha, juego.fecha);
        }
        return false;

    }

    @Override
    public int hashCode() {
        return Objects.hash(title, autor, genero, fecha);
    }


//    @Override
//    public int compareTo(VideoJuego o){
//        return  (this.getTitle().compareTo(o.getTitle()) ==o)) ?
//                (this.getAutor().compareTo(o.getAutor())!=o)  ?
//                        this.getAutor().compareTo(o.getAutor()):
//                        this.getFecha().getYear() - o.getFecha().getYear() :
//                    this.getTitle().compareTo(o.getTitle());
//    }


    @Override
    public int compareTo(VideoJuego o){
        return  (this.getTitle().compareTo(o.getTitle()) ==0) ?
                (this.getAutor().compareTo(o.getAutor()) !=0)  ?
                        o.getAutor().compareTo(o.getAutor()):
                        o.getFecha().getYear() - o.getFecha().getYear() :
                    this.getTitle().compareTo(o.getTitle());
    }

}
