void main() throws IOException {

    Path path = Path.of("my_folder");
    Files.createDirectory(path);
    Files.createFile(Path.of("my_folder/file.txt"));


    Files.writeString(Path.of("my_folder/file.txt"),"Hello",StandardOpenOption.APPEND);

//    List<String> strings = Files.readAllLines(path);
//    for (String s : strings){
//        System.out.println(s);
//    }

}
