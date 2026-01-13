
package com.example.modul6;

public class TodoItem {
    public final String title;
    public final String note;
    public boolean done;

    public TodoItem(String title, String note) {
        this.title = title;
        this.note = note;
        this.done = false;
    }
}
