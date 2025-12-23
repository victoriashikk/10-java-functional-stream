package com.example.task03;

import java.util.Comparator;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public class Task03Main {

    public static void main(String[] args) {

        findMinMax(
                Stream.of(2, 9, 5, 4, 8, 1, 3),
                Integer::compareTo,
                (min, max) ->
                        System.out.println("min: " + min + " / max: " + max)
        );

    }

    public static <T> void findMinMax(
            Stream<? extends T> stream,
            Comparator<? super T> order,
            BiConsumer<? super T, ? super T> minMaxConsumer) {

        if (stream == null || order == null || minMaxConsumer == null) {
            throw new NullPointerException("Arguments must not be null");
        }

        class MinMaxHolder {
            T min;
            T max;
            boolean initialized = false;

            void update(T element) {
                if (!initialized) {
                    min = element;
                    max = element;
                    initialized = true;
                } else {
                    if (order.compare(element, min) < 0) {
                        min = element;
                    }
                    if (order.compare(element, max) > 0) {
                        max = element;
                    }
                }
            }
        }

        MinMaxHolder holder = new MinMaxHolder();

        stream.forEach(holder::update);

        if (holder.initialized) {
            minMaxConsumer.accept(holder.min, holder.max);
        } else {
            minMaxConsumer.accept(null, null);
        }
    }
}