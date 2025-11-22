import java.io.*;
import java.util.zip.*;

public class FileModel {
    private File currentDir;
    private File[] currentFiles;

    public FileModel() {
        this.currentFiles = new File[0];
    }

    public File[] loadRoots() { //partitions level
        currentDir = null;
        File[] roots = File.listRoots();
        currentFiles = roots != null ? roots : new File[0];
        return currentFiles;
    }

    public File[] listDirectory(File dir) { //directory level
        if (dir == null || !dir.isDirectory()) {
            return null;
        }
        currentDir = dir;
        File[] files = dir.listFiles();
        currentFiles = files != null ? files : new File[0];
        return currentFiles;
    }

    public File getCurrentDir() {
        return currentDir;
    }

    public File getFileAtIndex(int index) {
        if (currentFiles != null && index >= 0 && index < currentFiles.length) {
            return currentFiles[index];
        }
        return null;
    }

    public String getFileProperties(File f) {
        if (f == null) return "";
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(f.getName()).append("\n");
        sb.append("Path: ").append(f.getPath()).append("\n");
        sb.append("Is Directory: ").append(f.isDirectory()).append("\n");
        return sb.toString();
    }

    // Archive file OR folder - SIMPLE version
    public void zipFile(File sourceFile) {
        if (sourceFile == null || !sourceFile.exists()) return;

        String fileName = sourceFile.getName();

        // ZIP name without double extension
        String zipName;
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0 && sourceFile.isFile()) {
            zipName = fileName.substring(0, lastDot) + ".zip";
        } else {
            zipName = fileName + ".zip";
        }

        String zipPath = sourceFile.getParent() + File.separator + zipName;

        try {
            FileOutputStream fos = new FileOutputStream(zipPath);
            ZipOutputStream zipOut = new ZipOutputStream(fos);

            if (sourceFile.isFile()) {
                // It's a simple file - old method
                addFileToZip(sourceFile, sourceFile.getName(), zipOut);
            } else {
                // It's a folder - add all files
                addFolderToZip(sourceFile, "", zipOut);
            }

            zipOut.close();
            fos.close();
            System.out.println("Archived successfully: " + zipPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Simple method for ONE file
    private void addFileToZip(File file, String fileName, ZipOutputStream zipOut) throws Exception {
        FileInputStream fis = new FileInputStream(file);
        zipOut.putNextEntry(new ZipEntry(fileName));

        byte[] buffer = new byte[1024];
        int nBytes;
        while ((nBytes = fis.read(buffer)) != -1) {
            zipOut.write(buffer, 0, nBytes);
        }

        zipOut.closeEntry();
        fis.close();
    }

    // Simple method for folder (with hidden recursion)
    private void addFolderToZip(File folder, String parentPath, ZipOutputStream zipOut) throws Exception {
        File[] files = folder.listFiles();
        if (files == null) return;

        for (File file : files) {
            String fileName = parentPath + file.getName();

            if (file.isFile()) {
                // Add the file
                addFileToZip(file, fileName, zipOut);
            } else {
                // It's a subfolder - add it as entry and continue
                zipOut.putNextEntry(new ZipEntry(fileName + "/"));
                zipOut.closeEntry();
                addFolderToZip(file, fileName + "/", zipOut);
            }
        }
    }

    // Simplified unzip
    public void unzipFile(File sourceZip) {
        if (sourceZip == null || !sourceZip.getName().endsWith(".zip")) return;

        String zipPath = sourceZip.getAbsolutePath();
        String parentDir = sourceZip.getParent();

        try {
            FileInputStream fis = new FileInputStream(zipPath);
            ZipInputStream zipIn = new ZipInputStream(fis);

            ZipEntry entry;
            while ((entry = zipIn.getNextEntry()) != null) {
                String filePath = parentDir + File.separator + entry.getName();

                if (entry.isDirectory()) {
                    // Create the folder
                    new File(filePath).mkdirs();
                } else {
                    // Create parent folders
                    new File(filePath).getParentFile().mkdirs();

                    // Extract the file
                    FileOutputStream fos = new FileOutputStream(filePath);
                    byte[] buffer = new byte[1024];
                    int nBytes;
                    while ((nBytes = zipIn.read(buffer)) > 0) {
                        fos.write(buffer, 0, nBytes);
                    }
                    fos.close();
                }
                zipIn.closeEntry();
            }

            zipIn.close();
            fis.close();
            System.out.println("Unarchived successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}