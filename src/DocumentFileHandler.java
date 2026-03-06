public class DocumentFileHandler implements Handler {

    private Handler nextHandler;
    private String handlerName = "DocumentFileHandler";

    @Override
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public void process(File file) {

        if(file.getFileType().equalsIgnoreCase("document")){
            System.out.println(handlerName + " ProcessedFile: " + file.getFileName());
        }else if(nextHandler != null){
            nextHandler.process(file);
        }else{
            System.out.println("NoHandlerFoundForFile: " + file.getFileName());
        }
    }
}