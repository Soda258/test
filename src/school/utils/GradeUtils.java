package school.utils;
public class GradeUtils{
    public static boolean isValidGradeValue(int value){
        if(value > 0 && value < 6){return true;}
        else{return false;}}
    public static String getGradeDescription(int value){
        if(isValidGradeValue(value)){
            if(value==1){return "Very Poor";}
            else if(value==2){return "Poor";}
            else if(value==3){return "Satisfactory";}
            else if(value==4){return "Good";}
            else if(value==5){return "Excellent";}
        }
        else{return "Not correct form";}
        return "";
    }   
}