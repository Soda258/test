package school.utils;
public class NameUtils{
    public static String formatFullName(String raw){
        String trimmed = raw.trim().replaceAll("\\s+"," ");
        String[] words = trimmed.split(" ");
        StringBuilder formatted = new StringBuilder();
        for(String word : words){formatted.append(word.substring(0,1).toUpperCase()).append(word.substring(1).toLowerCase()).append(" ");}
        return formatted.toString().trim();
    }
    public static String getShortName(String fullName){
        String upper = formatFullName(fullName);
        String[] parts = upper.split(" ");
        StringBuilder shortName = new StringBuilder();
        for(String part : parts){shortName.append(part.charAt(0)).append(".");}
        return shortName.toString();
    }
}