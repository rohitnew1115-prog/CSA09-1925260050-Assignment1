package model;

public interface QueueEligible {
    int priority();
    default boolean urgent() { return priority() == 0; }
}
