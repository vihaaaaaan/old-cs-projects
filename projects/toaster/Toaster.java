public class Toaster{
    private int level;
    public Toaster (int level){
         if(a>0&&a<=5){
            this.level=level;
        }else{
            throw new RuntimeException("Level is out of bounds.");
        }
        
    }
    public void setLevel(int a){
        if(a>0&&a<=5){
            level = a;
        }else{
            throw new RuntimeException("Level is out of bounds.");
        }
    }
    public int getLevel (){
        return level;
    }
    public String allDone (){
        int seconds = 30*level;
        return "Toast is ready. Toast was toasted for "+seconds+" seconds.";

    }
    
}