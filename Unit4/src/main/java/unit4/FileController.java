package unit4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class FileController {
    @Autowired
    private FileService fileService;

    @GetMapping("/")
    public String openFile(@RequestParam(name = "path") String path, Model model) {

        if (path == null || path.isEmpty()) {
            path = fileService.getDPath();
        }

        List<FileClass> files = fileService.getFiles(path);
        if (files == null) {
            model.addAttribute("error", "директория недоступна");
            return "filemanager";
        }

        model.addAttribute("curPath", path);
        model.addAttribute("parPath", fileService.getPrPath(path));
        model.addAttribute("files", files);

        return "filemanager";
    }
}