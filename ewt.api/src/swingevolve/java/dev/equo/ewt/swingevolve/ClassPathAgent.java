package dev.equo.ewt.swingevolve;

import java.lang.instrument.Instrumentation;

/**
 * Makes the ewt-swing-evolve jar a {@code -javaagent} that does nothing, so that an application
 * started with {@code -jar} can still get it on the system class path. The JVM ignores
 * {@code -cp} under {@code -jar}, but appends every {@code -javaagent} jar to the system class path
 * in command-line order. Listed before swing-evolve's own {@code -javaagent}, this jar's
 * {@code dev/equo/swing/{client,web}/} are found first, and swing-evolve starts the combined client
 * (ADR-0012).
 */
public final class ClassPathAgent {

    private ClassPathAgent() {
    }

    /** Nothing to do: being on the class path, before swing-evolve's jar, is the whole job. */
    public static void premain(String args, Instrumentation inst) {
    }
}
