package dev.utaa.linimal.extension.settings;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public final class RestartHandoffTest {
    @Test
    public void removesOnlyTheCurrentAppOwnedTask() {
        assertTrue(RestartHandoff.isSourceTask(4, 4, "line", "line"));
        assertFalse(RestartHandoff.isSourceTask(4, 5, "line", "line"));
        assertFalse(RestartHandoff.isSourceTask(4, 4, "line", "other"));
        assertFalse(RestartHandoff.isSourceTask(4, 4, "line", null));
        assertFalse(RestartHandoff.isSourceTask(-1, -1, "line", "line"));
    }

    @Test
    public void requiresReadySignalFromSameUidBeforeTimeout() {
        assertTrue(RestartHandoff.accepts(RestartHandoff.READY, 123, 123, 99, 100));
        assertFalse(RestartHandoff.accepts(0, 123, 123, 99, 100));
        assertFalse(RestartHandoff.accepts(RestartHandoff.READY, 234, 123, 99, 100));
        assertFalse(RestartHandoff.accepts(RestartHandoff.READY, 123, 123, 100, 100));
        assertFalse(RestartHandoff.accepts(RestartHandoff.READY, 123, 123, 101, 100));
    }
}
