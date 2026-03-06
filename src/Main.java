public static void main(String[] args) {

    // สร้างhandlers
    Handler textHandler = new TextFileHandler();
    Handler documentHandler = new DocumentFileHandler();
    Handler imageHandler = new ImageFileHandler();

    // สร้างchain
    textHandler.setNextHandler(documentHandler);
    documentHandler.setNextHandler(imageHandler);

    // สร้างfiles
    File textFile = new File("README.txt", "text", "/home/docs");
    File docFile = new File("Document.doc", "document", "/home/docs");
    File imageFile = new File("Picture.jpg", "image", "/home/images");
    File audioFile = new File("Song.mp3", "audio", "/home/audio");

    System.out.println("Processing text file:");
    textHandler.process(textFile);

    System.out.println("Processing document file:");
    textHandler.process(docFile);

    System.out.println("Processing image file:");
    textHandler.process(imageFile);

    System.out.println("Processing audio file:");
    textHandler.process(audioFile);

}
