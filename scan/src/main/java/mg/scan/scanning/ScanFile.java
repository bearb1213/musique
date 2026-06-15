package mg.scan.scanning;

import java.io.File;
import java.io.IOException;

import java.util.ArrayList; 
import java.util.List;

import mg.scan.config.AppConfig;

public class ScanFile{
    private File repertoire;
    private List<File> files ;

    public ScanFile() throws Exception {
        this.repertoire = new File(AppConfig.get("musique.folder"));
        if(!this.repertoire.exists() || !this.repertoire.isDirectory()) {
            throw new IOException("Le répertoire spécifié n'existe pas ou n'est pas un répertoire.");
        }
        this.files = new ArrayList<>();
    }

    public void scan() throws Exception {
        File[] listFiles = this.repertoire.listFiles();
        for (File file : listFiles) {
            if (file.isFile() && file.getName().toLowerCase().endsWith(AppConfig.get("musique.extension"))) {
                this.files.add(file);
            }
        }
    }

    public List<File> getFiles() {
        return this.files;
    }

}