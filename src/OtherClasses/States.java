package OtherClasses;

import Models.State;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;

public class States {
    private static Hashtable<String, ArrayList<State>> countriesOwnedStates;

    private static Hashtable<String, ArrayList<State>> countriesCoreStates;

    private static ObservableList<State> gameStates;

    private static ObservableList<State> workStates;

    private static final GameDirectories directories = GameDirectories.getInstance();

    public static void reloadWorkStates() {
        File[] files = new File(directories.getWorkingDirPath() + "\\history\\states").listFiles();

        if (workStates != null && files != null && files.length == workStates.size()) {
            return;
        }

        workStates = FXCollections.observableArrayList();
        countriesOwnedStates = new Hashtable<>();
        countriesCoreStates = new Hashtable<>();


        if (files != null && files.length > 0) {
            for (File file : files) {
                int stateId = getId(file);
                String stateName = getStateName(stateId, false);
                String owner = getStateOwner(file);
                ArrayList<String> cores = getStateCores(file);
                State state = new State(stateId, stateName, file, owner, cores);
                workStates.add(state);
                if (!countriesOwnedStates.containsKey(owner))
                    countriesOwnedStates.put(owner, new ArrayList<>());

                countriesOwnedStates.get(owner).add(state);

                for (String core : cores) {
                    if (!countriesCoreStates.containsKey(core))
                        countriesCoreStates.put(core, new ArrayList<>());
                    countriesCoreStates.get(core).add(state);
                }
            }
        }
    }

    public static void reloadGameStates() {
        File[] files = new File(directories.getGamePath() + "\\history\\states").listFiles();

        if (gameStates != null && files != null && files.length == gameStates.size()) {
            return;
        }

        gameStates = FXCollections.observableArrayList();


        if (files != null && files.length > 0) {
            for (File file : files) {
                int stateId = getId(file);
                String stateName = getStateName(stateId, false);
                String owner = getStateOwner(file);
                ArrayList<String> cores = getStateCores(file);
                State state = new State(stateId, stateName, file, owner, cores);
                gameStates.add(state);
                if (!countriesOwnedStates.containsKey(owner))
                    countriesOwnedStates.put(owner, new ArrayList<>());

                countriesOwnedStates.get(owner).add(state);

                for (String core : cores) {
                    if (!countriesCoreStates.containsKey(core))
                        countriesCoreStates.put(core, new ArrayList<>());
                    countriesCoreStates.get(core).add(state);
                }
            }
        }
    }


    public static ArrayList<String> getStateCores(File file) {
        ArrayList<String> cores = new ArrayList<>();

        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("add_core_of =")) {
                    cores.add(line.split("= ")[1]);
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cores;

    }

    public static String getStateOwner(File file) {
        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("owner =")) {
                    return line.split("= ")[1];
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String getStateName(int id, boolean fromWorkingDirectory) {
        try {
            BufferedReader bf;
            if (!fromWorkingDirectory)
                bf = new BufferedReader(new FileReader(directories.getGamePath() + "\\localisation\\english\\state_names_l_english.yml"));
            else
                bf = new BufferedReader(new FileReader(directories.getWorkingDirPath() + "\\localisation\\english\\state_names_l_english.yml"));

            String line = bf.readLine();
            while (line != null) {
                if (line.contains("STATE_" + id + ":0") || line.contains("STATE_" + id + ":1") || line.contains("STATE_" + id + ":2")) {
                    return line.split("\"")[1];
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static int getId(File file) {
        try {
            BufferedReader bf = new BufferedReader(new FileReader(file));
            String line = bf.readLine();
            while (line != null) {
                if (line.contains("id=")) {
                    return Integer.parseInt(line.split("=")[1]);
                } else if (line.contains("id = ")) {
                    try {
                        return Integer.parseInt(line.trim().split(" ")[2]);
                    } catch (Exception e) {
                        System.out.println(file.getName());
                    }
                }
                line = bf.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static Hashtable<String, ArrayList<State>> getCountriesOwnedStates() {
        return countriesOwnedStates;
    }

    public static Hashtable<String, ArrayList<State>> getCountriesCoreStates() {
        return countriesCoreStates;
    }

    public static ObservableList<State> getGameStates() {
        return gameStates;
    }

    public static ObservableList<State> getWorkStates() {
        return workStates;
    }
}
