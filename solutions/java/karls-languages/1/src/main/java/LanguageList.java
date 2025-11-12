import java.util.ArrayList;
import java.util.List;

public class LanguageList {
    private final List<String> languages = new ArrayList<>();

    public boolean isEmpty() {
        //throw new UnsupportedOperationException("Please implement the isEmpty() method");
        boolean p_result = languages.isEmpty();
        return p_result;
    }

    public void addLanguage(String language) {
        //throw new UnsupportedOperationException("Please implement the addLanguage() method");
        languages.add(language);
    }

    public void removeLanguage(String language) {
        //throw new UnsupportedOperationException("Please implement the removeLanguage() method");
        languages.remove(language);
    }

    public String firstLanguage() {
        //throw new UnsupportedOperationException("Please implement the firstLanguage() method");
        return languages.get(0);
    }

    public int count() {
        //throw new UnsupportedOperationException("Please implement the count() method");
        int p_size = languages.size();
        return p_size;
    }

    public boolean containsLanguage(String language) {
        //throw new UnsupportedOperationException("Please implement the containsLanguage() method");
        boolean p_result = languages.contains(language);
        return p_result;
    }

    public boolean isExciting() {
        //throw new UnsupportedOperationException("Please implement the isExciting() method");
        boolean p_exciting = languages.contains("Java") || languages.contains("Kotlin");
        return p_exciting;
    }
}
