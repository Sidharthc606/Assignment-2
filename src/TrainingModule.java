public class TrainingModule {

    private String title;
    private int durationInHrs;

    public TrainingModule(){

    }

    public TrainingModule(String title,int durationInHrs){
        this.title=title;
        this.durationInHrs=durationInHrs;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public String getTitle(){
        return title;
    }

    public void setDurationInHrs(int durationInHrs){
        this.durationInHrs=durationInHrs;
    }

    public int getDurationInHrs(){
        return durationInHrs;
    }
}
