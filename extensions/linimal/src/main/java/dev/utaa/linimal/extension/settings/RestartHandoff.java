package dev.utaa.linimal.extension.settings;

/** 再起動の中継条件。遅れて届いた古い依頼ではプロセスを終了しません。 */
final class RestartHandoff {
    static final int READY = 1;
    static final long TIMEOUT_MS = 8_000L;

    private RestartHandoff() {
    }

    static boolean isSourceTask(int sourceId, int taskId, String ownPackage, String basePackage) {
        return sourceId >= 0 && sourceId == taskId && ownPackage != null && ownPackage.equals(basePackage);
    }

    static boolean accepts(int message, int senderUid, int ownUid, long now, long deadline) {
        return message == READY && senderUid == ownUid && now < deadline;
    }
}
