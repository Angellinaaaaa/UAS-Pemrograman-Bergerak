
package com.example.modul6;

import java.util.ArrayList;
import java.util.List;

public class TodoRepository {
    private static final ArrayList<TodoItem> ITEMS = new ArrayList<>();

    public static List<TodoItem> getItems() {
        return ITEMS;
    }

    public static void add(TodoItem item) {
        ITEMS.add(item);
    }

    public static void clearAll() {
        ITEMS.clear();
    }

    public static int doneCount() {
        int c = 0;
        for (TodoItem it : ITEMS) if (it.done) c++;
        return c;
    }

    public static int totalCount() {
        return ITEMS.size();
    }
}
