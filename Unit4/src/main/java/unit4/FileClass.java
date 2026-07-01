package unit4;

public class FileClass {
    private String name;
    private String fullPath;
    private boolean isDirectory;
    private long size;
    private String lastModified;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFullPath() { return fullPath; }
    public void setFullPath(String fullPath) { this.fullPath = fullPath; }

    public boolean isDirectory() { return isDirectory; }
    public void setDirectory(boolean directory) { isDirectory = directory; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public String getLastModified() { return lastModified; }
    public void setLastModified(String lastModified) { this.lastModified = lastModified; }
}
