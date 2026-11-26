package net.eduardo.app;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author manana
 **/
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static List<VideoJuego> videojuegoList = new ArrayList<>();
    static Set<VideoJuego> videojuegoSet = new TreeSet<>();



    final class Prueba /*extends Main*/{ //Se puede hacer el extends Main, pero en este caso no es necesario

    }


    static class PruebaEstatica{
        static  Set<VideoJuego> videojuego = new TreeSet<>();

        void m(){
            final int n = 0;
            class mAnidada {

                {
                System.out.println(n);
                }
            }
        }
    }



    public static void main(String[] args) {


        //=========================PRUEBA FICHEROS IO JAVA ========================================
//        myWrite("Rojo","Azul","Amarillo");
//        String text = myReader("C:\\Users\\manana\\Desktop\\Prueba\\colores.txt");
//        System.out.println(text);


        //=================================PRUEBA PATH Y PATHS NIO JAVA ===============================
        System.out.println(Arrays.toString(videojuegoList.getFirst().toString().split("Book")));

        Path p = Path.of("C:\\Users\\manana\\Desktop\\Pruebas\\Test\\books.csv");

        if(outputVideoJuego(videojuegoList, p)){
            inputVideoJuego(p).forEach(System.out::println);
        }




        Gato miGato = new Gato("Machete", 8);
        Gato otroGato = new Gato("GatonConBotas", 2);
//        miGato.meow();


//        miGato.maullar(new EmitirSonido() {
//            @Override
//            public void meow() {
//                System.out.println("Wof Wof " + miGato.age);
//            }
//        });
        otroGato.maullar(( hola,  b) -> "Meow" + hola + b);


//        Main.Prueba obj1 = new Main().new Prueba();
//        Main.PruebaEstatica obj4 = new Main.PruebaEstatica();
//        Main obj2 = new Main();
//        Main.Prueba obj3 = obj2.new Prueba();


//        VideoJuego v1 = new VideoJuego("GTA VI", "Rockstar", Genero.RPG, 50, LocalDate.of(2020, 10, 12), 10);
//        serializeVideoJuego("C:\\Users\\manana\\Desktop\\Prueba\\videoJuego.ser", v1);
//        System.out.println(deserializeVideoJuego("C:\\Users\\manana\\Desktop\\Prueba\\videoJuego.ser"));



//        VideoJuego v2 = new VideoJuego("Cyberpunk 2077", "CD Projekt Red", Genero.RPG, 60, LocalDate.of(2024, 10, 12), 7.8);
//        VideoJuego v3 = new VideoJuego("Cyberpunk 2077", "CD Projekt Red", Genero.RPG, 68, LocalDate.of(2026, 10, 12), 7.8);
//        VideoJuego v4 = new VideoJuego("Cyberpunk 2077", "CD Projekt (pero evil)", Genero.RPG, 68, LocalDate.of(2026, 10, 12), 7.8);
//
//        videojuegoList.sort(new Comparator<VideoJuego>() {
//            @Override
//            public int compare(VideoJuego o1, VideoJuego o2) {
//                return (int) (o2.getRanking() * 10) - (int) (o1.getRanking() * 10);
//            }
//        });
//
//        videojuegoList.forEach(System.out::println);
    //    juegosList.stream()
    //    .limit(10)
    //    .forEach(videjuego -> system.out.println(videojuego.getTittle()));
        //        videogameSet.add(v1);
//        videjuegoSet.add(v2);
//        videogameSet.add(v3);
//        List<VideoJuego> videojuegoListSet = new ArrayList<>();
//        videojuegoListSet.addAll(videojuegoSet);
//        videojuegoListSet.add(v4);
//
        //Collections.sort(videojuegoListSet);
//
//        videojuegoListSet.sort(Comparator.comparing((VideoJuego v) -> v.getEspacio()).reversed());
//
//        videojuegoListSet.forEach(videojuego -> System.out.println(videojuego.toString()));

//        videojuegoSet.stream()
//                .forEach(videojuego -> System.out.println(videojuego.getTitle() + " " + videojuego.hashCode()));

//        for (VideoJuego videojuego: videojuegoList){
//            if (videojuego.getTitle().equals("GTA VI")){
//                videojuegoList.remove(videojuego);
//            }
//        }

        Iterator<VideoJuego> it = videojuegoList.iterator();
        while (it.hasNext()){
            VideoJuego v = it.next();
            if (v.getTitle().equals("GTA VI")){
                it.remove();
                break;
            }
        }

//        System.out.println(videojuegoList.get(0));

        for( int i = 0, j = 10; i < 1 && j > 0; i++, j--){ //Esto es un bucle infinito (si quitas un ; devuelve ERROR)
            System.out.println(i+" "+j);
        }



    }


    public static String myReader (String file){
        StringBuilder sb = new StringBuilder();
        try (FileReader fr = new FileReader("C:\\Users\\manana\\Desktop\\Prueba\\colores.txt");
             BufferedReader br = new BufferedReader (fr)){

            String line;
            while ((line = br.readLine())!=null){
                sb.append(line+"\n");
            }

            System.out.println(sb);

        }
        catch (IOException e) {
//            throw new RuntimeException(e);
            System.err.println("Se ha producido un error IO");
            e.printStackTrace();
        }
        return sb.toString();
    }


    //========================ESCRITURA=================================
//    public static void myWrite (String... colores){
//        myWrite(false,colores);
//    }

    public static void myWrite (String file, String... colores){
        myWrite(false, file,colores);
    }


    public static void myWrite (boolean mode, String file, String... colores)  {

        File realFile = new File(file);
        if(realFile.exists()){
            try (FileWriter fw = new FileWriter(file,mode);
                 BufferedWriter bw = new BufferedWriter (fw)){

                String txt = Arrays.stream(colores)
                        .parallel()
                        .collect(Collectors.joining("\n"));

                if (realFile.isHidden()){
                    bw.write(txt);
                    realFile.setReadOnly();
                }


            }
            catch (IOException ex) {
//            throw new RuntimeException(e);
                System.err.println(ex);

            }

        }
        else{
            System.out.println("La ruta que esta facilitando no existe. \n Procedo a crearlo....");
            realFile.getParentFile().mkdirs();


            try {
                realFile.createNewFile();
                Files.setAttribute(realFile.toPath(), "dos:hidden", true);

            } catch (IOException e) {
                System.err.println("Hola");
            }
            myWrite(false,file,colores);
        }

    }

    public static void serializeVideoJuego (String filePath, VideoJuego videoJuego){
        try (FileOutputStream fos =  new FileOutputStream (filePath);
            ObjectOutputStream oos = new ObjectOutputStream(fos))
        {

           oos.writeObject(videoJuego);

        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static VideoJuego deserializeVideoJuego (String filePath) {
        VideoJuego videojuego = null;

        try (FileInputStream fis = new FileInputStream(filePath);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            videojuego = (VideoJuego) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return videojuego;
    }




    public static boolean outputVideoJuego (List<VideoJuego> videojuego, Path p){
        StandardOpenOption option = (p.toFile().exists()) ? StandardOpenOption.APPEND : StandardOpenOption.CREATE;

        try {
            Files.write(p, videojuego.stream().map(b->b.toString()).toList(), StandardCharsets.UTF_8, option);
        } catch (IOException e) {
            System.err.println(e);
            return false;
        }
        return true;
    }

    public static List <VideoJuego> inputVideoJuego (Path p){

        String filename = p.getFileName().toString();
        List <VideoJuego> miLista = new ArrayList<>();

        if(filename.substring(filename.lastIndexOf('.')).equals("cvs")){

            try {
                miLista = Files.lines(p, StandardCharsets.UTF_8)
                        .map(b -> b.split(","))
                          .map(a -> new VideoJuego(a[0]
                                                                ,a[1]
                                                                ,Genero.METROIDVANIA.valueOf(a[2])
                                                                ,Integer.parseInt(a[3])
                                                                ,LocalDate.parse(a[4])
                                                                ,Double.parseDouble(a[5])))
                                            .collect(Collectors.toList());
            }
            catch (IOException e) {
                System.err.println(e);
            }

        }else System.err.println("a");
        return miLista;

    }







    static {
        VideoJuego v1 = new VideoJuego("Cyberpunk 2077", "CD Projekt Red", Genero.RPG, 60, LocalDate.of(2020, 10, 12), 7.8);
        VideoJuego v2 = new VideoJuego("Captain Tsubasa: World Fighters", "Bandai", Genero.FOOTBALL, 50, LocalDate.of(2026, 8, 20), 6.7);
        VideoJuego v3 = new VideoJuego("Castlevania Belmont Curse", "KONAMI", Genero.METROIDVANIA, 28, LocalDate.of(2026, 10, 19), 8.1);
        VideoJuego v4 = new VideoJuego("Inazuma eleven Go", "Level5", Genero.FOOTBALL, 3, LocalDate.of(2012, 7, 14), 8.3);
        VideoJuego v5 = new VideoJuego("Devil May Cry", "Capcom", Genero.HACK_AND_SLASH, 7, LocalDate.of(2002, 4, 17), 7.9);
        VideoJuego v6 = new VideoJuego("Devil May Cry 3", "Capcom", Genero.HACK_AND_SLASH, 12, LocalDate.of(2005, 2, 4), 8.4);
        VideoJuego v7 = new VideoJuego("Devil May Cry 5", "Capcom", Genero.HACK_AND_SLASH, 33, LocalDate.of(2018, 8, 21), 8.7);
        VideoJuego v8 = new VideoJuego("Super Mario Odyssey", "Nintendo", Genero.PLATFORMS, 25, LocalDate.of(2018, 9, 5), 9);
        VideoJuego v9 = new VideoJuego("Metaphor", "Atlus", Genero.RPG, 41, LocalDate.of(2024, 3, 14), 7.8);

        // Roguelike
        VideoJuego v10 = new VideoJuego("Hades", "Supergiant Games", Genero.ROGUELIKE, 15, LocalDate.of(2020, 9, 17), 9.3);
        VideoJuego v11 = new VideoJuego("The Binding of Isaac: Rebirth", "Nicalis", Genero.ROGUELIKE, 1, LocalDate.of(2014, 11, 4), 8.6);
        VideoJuego v12 = new VideoJuego("Dead Cells", "Motion Twin", Genero.ROGUELIKE, 1, LocalDate.of(2018, 8, 7), 8.2);
        VideoJuego v13 = new VideoJuego("Slay the Spire", "Mega Crit", Genero.ROGUELIKE, 1, LocalDate.of(2019, 1, 23), 8.9);
        VideoJuego v14 = new VideoJuego("Enter the Gungeon", "Dodge Roll", Genero.ROGUELIKE, 3, LocalDate.of(2016, 4, 5), 7.4);
        VideoJuego v15 = new VideoJuego("Returnal", "Housemarque", Genero.ROGUELIKE, 60, LocalDate.of(2021, 4, 30), 7.1);
        VideoJuego v16 = new VideoJuego("Risk of Rain 2", "Hopoo Games", Genero.ROGUELIKE, 4, LocalDate.of(2020, 8, 11), 6.8);
        VideoJuego v17 = new VideoJuego("Hades II", "Supergiant Games", Genero.ROGUELIKE, 20, LocalDate.of(2025, 9, 25), 9.1);

        // Hack and Slash
        VideoJuego v18 = new VideoJuego("Bayonetta", "PlatinumGames", Genero.HACK_AND_SLASH, 9, LocalDate.of(2009, 10, 29), 8.5);
        VideoJuego v19 = new VideoJuego("God of War", "Santa Monica Studio", Genero.HACK_AND_SLASH, 45, LocalDate.of(2018, 4, 20), 9.4);
        VideoJuego v20 = new VideoJuego("Metal Gear Rising: Revengeance", "PlatinumGames", Genero.HACK_AND_SLASH, 25, LocalDate.of(2013, 2, 19), 7.6);
        VideoJuego v21 = new VideoJuego("Ninja Gaiden II", "Team Ninja", Genero.HACK_AND_SLASH, 7, LocalDate.of(2008, 6, 3), 6.2);
        VideoJuego v22 = new VideoJuego("Diablo IV", "Blizzard Entertainment", Genero.HACK_AND_SLASH, 90, LocalDate.of(2023, 6, 6), 5.4);
        VideoJuego v23 = new VideoJuego("Dynasty Warriors 9", "Omega Force", Genero.HACK_AND_SLASH, 40, LocalDate.of(2018, 2, 8), 3.2);
        VideoJuego v24 = new VideoJuego("Bayonetta 3", "PlatinumGames", Genero.HACK_AND_SLASH, 15, LocalDate.of(2022, 10, 28), 7.0);

        // Metroidvania
        VideoJuego v25 = new VideoJuego("Hollow Knight", "Team Cherry", Genero.METROIDVANIA, 9, LocalDate.of(2017, 2, 24), 9.5);
        VideoJuego v26 = new VideoJuego("Castlevania: Symphony of the Night", "Konami", Genero.METROIDVANIA, 1, LocalDate.of(1997, 3, 20), 9.2);
        VideoJuego v27 = new VideoJuego("Metroid Dread", "MercurySteam", Genero.METROIDVANIA, 4, LocalDate.of(2021, 10, 8), 8.7);
        VideoJuego v28 = new VideoJuego("Ori and the Blind Forest", "Moon Studios", Genero.METROIDVANIA, 11, LocalDate.of(2015, 3, 11), 8.1);
        VideoJuego v29 = new VideoJuego("Ori and the Will of the Wisps", "Moon Studios", Genero.METROIDVANIA, 20, LocalDate.of(2020, 3, 11), 8.8);
        VideoJuego v30 = new VideoJuego("Blasphemous", "The Game Kitchen", Genero.METROIDVANIA, 5, LocalDate.of(2019, 9, 10), 7.3);
        VideoJuego v31 = new VideoJuego("Hollow Knight: Silksong", "Team Cherry", Genero.METROIDVANIA, 8, LocalDate.of(2025, 9, 4), 8.9);
        VideoJuego v32 = new VideoJuego("Bloodstained: Ritual of the Night", "ArtPlay", Genero.METROIDVANIA, 10, LocalDate.of(2019, 6, 18), 6.5);

        // Arcade
        VideoJuego v33 = new VideoJuego("Pac-Man", "Namco", Genero.ARCADE, 1, LocalDate.of(1980, 5, 22), 7.7);
        VideoJuego v34 = new VideoJuego("Street Fighter II", "Capcom", Genero.ARCADE, 1, LocalDate.of(1991, 2, 6), 8.4);
        VideoJuego v35 = new VideoJuego("Space Invaders", "Taito", Genero.ARCADE, 1, LocalDate.of(1978, 6, 1), 6.9);
        VideoJuego v36 = new VideoJuego("Galaga", "Namco", Genero.ARCADE, 1, LocalDate.of(1981, 9, 1), 5.8);
        VideoJuego v37 = new VideoJuego("Metal Slug", "SNK", Genero.ARCADE, 1, LocalDate.of(1996, 4, 19), 8.0);
        VideoJuego v38 = new VideoJuego("Tetris Effect", "Resonair", Genero.ARCADE, 4, LocalDate.of(2018, 11, 9), 4.6);
        VideoJuego v39 = new VideoJuego("Pac-Man 99", "Namco", Genero.ARCADE, 1, LocalDate.of(2021, 4, 7), 2.9);

        // Football
        VideoJuego v40 = new VideoJuego("EA Sports FC 25", "EA Sports", Genero.FOOTBALL, 50, LocalDate.of(2024, 9, 27), 4.1);
        VideoJuego v41 = new VideoJuego("FIFA 23", "EA Sports", Genero.FOOTBALL, 50, LocalDate.of(2022, 9, 30), 3.8);
        VideoJuego v42 = new VideoJuego("Pro Evolution Soccer 6", "Konami", Genero.FOOTBALL, 4, LocalDate.of(2006, 10, 26), 9.0);
        VideoJuego v43 = new VideoJuego("eFootball 2022", "Konami", Genero.FOOTBALL, 50, LocalDate.of(2021, 9, 30), 1.2);
        VideoJuego v44 = new VideoJuego("Mario Strikers: Battle League", "Next Level Games", Genero.FOOTBALL, 3, LocalDate.of(2022, 6, 10), 5.0);
        VideoJuego v45 = new VideoJuego("Rocket League", "Psyonix", Genero.FOOTBALL, 25, LocalDate.of(2015, 7, 7), 8.3);
        VideoJuego v46 = new VideoJuego("Inazuma Eleven: Victory Road", "Level-5", Genero.FOOTBALL, 20, LocalDate.of(2025, 11, 13), 7.2);
        VideoJuego v47 = new VideoJuego("Football Manager 2024", "Sports Interactive", Genero.FOOTBALL, 8, LocalDate.of(2023, 11, 6), 7.9);

        // RPG
        VideoJuego v48 = new VideoJuego("The Witcher 3: Wild Hunt", "CD Projekt Red", Genero.RPG, 50, LocalDate.of(2015, 5, 19), 9.6);
        VideoJuego v49 = new VideoJuego("Elden Ring", "FromSoftware", Genero.RPG, 60, LocalDate.of(2022, 2, 25), 9.4);
        VideoJuego v50 = new VideoJuego("Final Fantasy VII", "Square", Genero.RPG, 2, LocalDate.of(1997, 1, 31), 9.0);
        VideoJuego v51 = new VideoJuego("Persona 5 Royal", "Atlus", Genero.RPG, 41, LocalDate.of(2019, 10, 31), 9.1);
        VideoJuego v52 = new VideoJuego("Baldur's Gate 3", "Larian Studios", Genero.RPG, 150, LocalDate.of(2023, 8, 3), 9.7);
        VideoJuego v53 = new VideoJuego("Starfield", "Bethesda Game Studios", Genero.RPG, 125, LocalDate.of(2023, 9, 6), 5.9);
        VideoJuego v54 = new VideoJuego("Mass Effect: Andromeda", "BioWare", Genero.RPG, 55, LocalDate.of(2017, 3, 21), 4.4);

        // Plataformas
        VideoJuego v55 = new VideoJuego("Celeste", "Maddy Makes Games", Genero.PLATFORMS, 1, LocalDate.of(2018, 1, 25), 9.2);
        VideoJuego v56 = new VideoJuego("Super Mario Bros. Wonder", "Nintendo", Genero.PLATFORMS, 5, LocalDate.of(2023, 10, 20), 8.8);
        VideoJuego v57 = new VideoJuego("Crash Bandicoot 4: It's About Time", "Toys for Bob", Genero.PLATFORMS, 30, LocalDate.of(2020, 10, 2), 7.5);
        VideoJuego v58 = new VideoJuego("Sonic Forces", "Sonic Team", Genero.PLATFORMS, 15, LocalDate.of(2017, 11, 7), 4.8);
        VideoJuego v59 = new VideoJuego("Astro Bot", "Team Asobi", Genero.PLATFORMS, 45, LocalDate.of(2024, 9, 6), 9.3);
        VideoJuego v60 = new VideoJuego("Bubsy 3D", "Eidetic", Genero.PLATFORMS, 1, LocalDate.of(1996, 11, 25), 0.8);
        VideoJuego v61 = new VideoJuego("Rayman Legends", "Ubisoft Montpellier", Genero.PLATFORMS, 11, LocalDate.of(2013, 8, 29), 8.6);

        videojuegoList.addAll(List.of(
                v1, v2, v3, v4, v5, v6, v7, v8, v9, v10,
                v11, v12, v13, v14, v15, v16, v17, v18, v19, v20,
                v21, v22, v23, v24, v25, v26, v27, v28, v29, v30,
                v31, v32, v33, v34, v35, v36, v37, v38, v39, v40,
                v41, v42, v43, v44, v45, v46, v47, v48, v49, v50,
                v51, v52, v53, v54, v55, v56, v57, v58, v59, v60,
                v61
        ));

        videojuegoSet.addAll(Set.of(v1, v2, v3, v4, v5, v6, v7, v8, v9, v10));

    }




}


