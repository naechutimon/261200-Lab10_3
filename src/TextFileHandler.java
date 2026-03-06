public class TextFileHandler implements Handler {

    private Handler nextHandler;
    private String handlerName = "TextFileHandler";

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void process(File file) {

        // ถ้าtext file ให้ handler
        if(file.getFileType().equalsIgnoreCase("text")){
            System.out.println(handlerName + " ProcessedFile: " + file.getFileName());
        }else if(nextHandler != null){
            nextHandler.process(file);
        }else{
            System.out.println("NoHandlerFoundForFile: " + file.getFileName());
        }
    }
}