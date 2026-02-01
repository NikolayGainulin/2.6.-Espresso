package ru.kkuzmichev.simpleappforespresso;
import androidx.test.espresso.idling.CountingIdlingResource;

public class EspressoIdlingResources {
    private static final String RESOURCE = "GLOBAL";

    private static final CountingIdlingResource countingIdlingResource =
            new CountingIdlingResource(RESOURCE);

    private EspressoIdlingResources() {}

    public static CountingIdlingResource getIdlingResource() {
        return countingIdlingResource;
    }

    public static void increment() {
        countingIdlingResource.increment();
    }

    public static void decrement() {
        if (!countingIdlingResource.isIdleNow()) {
            countingIdlingResource.decrement();
        }
    }
}