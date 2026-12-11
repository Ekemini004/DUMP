import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Diaries diaries = new Diaries();

        Diary personalDiary = new Diary("Personal Diary");
        Diary schoolDiary = new Diary("School Diary");

        diaries.addDiary(personalDiary);
        diaries.addDiary(schoolDiary);

        DiaryEntry entry1 = new DiaryEntry(
                LocalDate.now(),
                "Learning OOP",
                "Today I built a diary system using Java."
        );

        DiaryEntry entry2 = new DiaryEntry(
                LocalDate.of(2026, 11, 29),
                "Yesterday",
                "I worked on constructors."
        );

        personalDiary.addEntry(entry1);
        personalDiary.addEntry(entry2);

        Diary foundDiary = diaries.findDiaryByName("Personal Diary");

        System.out.println("Diary: " + foundDiary.getName());

        System.out.println("Entries: " + foundDiary.getEntries().size());

        DiaryEntry foundEntry = foundDiary.findEntryByDate(LocalDate.now());

        System.out.println("Entry title: " + foundEntry.getTitle());
        System.out.println("Entry content: " + foundEntry.getContent());

        System.out.println("All diaries:");

        for (Diary diary : diaries.getDiaries()) {
            System.out.println(diary.getName());
        }
    }
}