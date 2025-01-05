package raf.draft.dsw.core;

import raf.draft.dsw.model.structures.Project;
import raf.draft.dsw.model.structures.Room;

import java.io.File;

public interface Serializer {
    Project loadProject(File file);
    void saveProject(Project project);
    void savePattern(Room room, String path);
    Room loadPattern(File file);
}
