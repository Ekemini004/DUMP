import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {


    // DIARY ENTRY TESTS

    @Test
    void diaryEntryStoresItsDetails() {

        DiaryEntry entry = new DiaryEntry(
                LocalDate.of(2026, 11, 30),
                "My Day",
                "Today was interesting."
        );

        assertEquals(LocalDate.of(2026, 11, 30), entry.getDate());
        assertEquals("My Day", entry.getTitle());
        assertEquals("Today was interesting.", entry.getContent());
    }



    // DIARY TESTS


    @Test
    void diaryCanStoreMultipleEntries() {

        Diary diary = new Diary("Personal Diary");

        DiaryEntry entry1 = new DiaryEntry(
                LocalDate.of(2026, 11, 30),
                "Monday",
                "I learned Java."
        );

        DiaryEntry entry2 = new DiaryEntry(
                LocalDate.of(2026, 11, 29),
                "Sunday",
                "I rested."
        );

        diary.addEntry(entry1);
        diary.addEntry(entry2);

        assertEquals(2, diary.getEntries().size());
    }

    @Test
    void diaryCanFindEntryByDate() {

        Diary diary = new Diary("Personal Diary");

        DiaryEntry entry = new DiaryEntry(
                LocalDate.of(2026, 11, 30),
                "Monday",
                "I learned Java."
        );

        diary.addEntry(entry);

        DiaryEntry foundEntry =
                diary.findEntryByDate(LocalDate.of(2026, 11, 30));

        assertEquals(entry, foundEntry);
    }

    @Test
    void diaryReturnsNullWhenEntryDoesNotExist() {

        Diary diary = new Diary("Personal Diary");

        DiaryEntry foundEntry =
                diary.findEntryByDate(LocalDate.of(2026, 11, 30));

        assertNull(foundEntry);
    }

    @Test
    void diaryCanRemoveEntry() {

        Diary diary = new Diary("Personal Diary");

        DiaryEntry entry = new DiaryEntry(
                LocalDate.of(2026, 11, 30),
                "Monday",
                "I learned Java."
        );

        diary.addEntry(entry);
        diary.removeEntry(entry);

        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void diaryStoresItsName() {

        Diary diary = new Diary("School Diary");

        assertEquals("School Diary", diary.getName());
    }



    // DIARIES TESTS


    @Test
    void diariesCanStoreMultipleDiaries() {

        Diaries diaries = new Diaries();

        Diary diary1 = new Diary("Personal Diary");
        Diary diary2 = new Diary("School Diary");

        diaries.addDiary(diary1);
        diaries.addDiary(diary2);

        assertEquals(2, diaries.getDiaries().size());
    }

    @Test
    void diariesCanFindDiaryByName() {

        Diaries diaries = new Diaries();

        Diary diary = new Diary("Personal Diary");

        diaries.addDiary(diary);

        Diary foundDiary = diaries.findDiaryByName("Personal Diary");

        assertEquals(diary, foundDiary);
    }

    @Test
    void diariesCanFindDiaryUsingDifferentLetterCase() {

        Diaries diaries = new Diaries();

        Diary diary = new Diary("Personal Diary");

        diaries.addDiary(diary);

        Diary foundDiary = diaries.findDiaryByName("personal diary");

        assertEquals(diary, foundDiary);
    }

    @Test
    void diariesReturnNullWhenDiaryDoesNotExist() {

        Diaries diaries = new Diaries();

        Diary foundDiary = diaries.findDiaryByName("School Diary");

        assertNull(foundDiary);
    }

    @Test
    void diariesCanRemoveDiary() {

        Diaries diaries = new Diaries();

        Diary diary = new Diary("Personal Diary");

        diaries.addDiary(diary);
        diaries.removeDiary(diary);

        assertEquals(0, diaries.getDiaries().size());
    }
}