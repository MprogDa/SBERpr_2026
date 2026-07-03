package unit4;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

@Service
public class FileService {

    public String getDPath() {
        return System.getProperty("user.home");
    }

    // родительская папка
    public String getPrPath(String currentPath) {
        Path par = Paths.get(currentPath).getParent();
        if (par != null) {
            return par.toString();
        }
        return null;
    }

    // список файлов
    public List<FileClass> getFiles(String path) {
        List<FileClass> files = new ArrayList<FileClass>();
        try (Stream<Path> paths = Files.list(Paths.get(path))) {

            for (Path p : paths.toList()) {

                FileClass file = new FileClass();

                file.setName(p.getFileName().toString());
                file.setFullPath(p.toAbsolutePath().toString());
                file.setDirectory(Files.isDirectory(p));

                if (!file.isDirectory()) {
                    file.setSize(Files.size(p));
                }

                // дата изменения
                FileTime time = Files.getLastModifiedTime(p);
                Date date = new Date(time.toMillis());

                SimpleDateFormat date0 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                file.setLastModified(date0.format(date));

                files.add(file);
            }
            return files;
        } catch (IOException e) {
            return null;
        }
    }
}