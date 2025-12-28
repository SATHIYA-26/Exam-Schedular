package com.example.scheduler.schedule;

import com.example.scheduler.model.Task;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Generic Schedule container */
public class Schedule<T extends Task> implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<T> items = new ArrayList<>();

    public void add(T item) { items.add(item); }
    public void addAll(List<? extends T> list) { items.addAll(list); }
    public void remove(T item) { items.remove(item); }
    public List<T> getAll() { return Collections.unmodifiableList(items); }
    public void clear() { items.clear(); }
}
