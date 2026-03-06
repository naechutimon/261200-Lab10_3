public interface Handler {
    void setNextHandler(Handler nextHandler);  // กำหนดhandlerตัวถัดไปในchain
    void process(File file);                   // ประมวลผลไฟล์
}