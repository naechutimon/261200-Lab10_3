public class ImageFileHandler implements Handler {

    private Handler nextHandler;
    private String handlerName = "ImageFileHandler";

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void process(File file) {

        if(file.getFileType().equalsIgnoreCase("image")){
            System.out.println(handlerName + " ProcessedFile: " + file.getFileName());
        }else if(nextHandler != null){
            nextHandler.process(file);
        }else{
            System.out.println("NoHandlerFoundForFile: " + file.getFileName());
        }
    }
}