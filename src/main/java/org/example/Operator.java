package org.example;

import java.util.*;
import java.util.function.*;

public class Operator<T, C extends Collection<T>> {

    private final C collection;

    private Operator(C collection) {
        this.collection = collection;
    }

    public static <T, C extends Collection<T>> Operator<T, C> modify(C collection) {
        return new Operator<>(collection);
    }

    public Operator<T, C> add(T element) {
        collection.add(element);
        return this;
    }

    public Operator<T, C> add(Collection<? extends T> elements) {
        collection.addAll(new ArrayList<>(elements));
        return this;
    }

    public Operator<T, C> remove(Predicate<? super T> predicate) {
        collection.removeIf(predicate);
        return this;
    }

    public Operator<T, C> sort(Comparator<? super T> comparator) {
        List<T> sorted = new ArrayList<>(collection);
        sorted.sort(comparator);

        collection.clear();
        collection.addAll(sorted);

        return this;
    }

    public Operator<T, C> each(Consumer<? super T> consumer) {
        collection.forEach(consumer);
        return this;
    }

    public <R extends Collection<T>> Operator<T, R> copyTo(
            Supplier<R> supplier) {

        R result = supplier.get();
        result.addAll(collection);

        return new Operator<>(result);
    }

    public <U, R extends Collection<U>> Operator<U, R> convertTo(
            Supplier<R> supplier,
            Function<? super T, ? extends U> converter) {

        R result = supplier.get();

        for (T element : collection) {
            result.add(converter.apply(element));
        }

        return new Operator<>(result);
    }

    public C get() {
        return collection;
    }
}