package dev.ravi.spring_1.utilities;

import dev.ravi.spring_1.model.BookModel;
import java.util.Comparator;

public class BookComparator implements Comparator<BookModel> {
    @Override
    public int compare(BookModel a, BookModel b){
        return Long.compare(a.getId(), b.getId());
    }
}
