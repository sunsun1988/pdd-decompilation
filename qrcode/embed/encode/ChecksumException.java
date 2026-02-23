package com.xunmeng.pinduoduo.qrcode.embed.encode;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class ChecksumException extends ReaderException {
    private static final ChecksumException INSTANCE;

    static {
        ChecksumException checksumException = new ChecksumException();
        INSTANCE = checksumException;
        checksumException.setStackTrace(NO_TRACE);
    }

    public static ChecksumException getChecksumInstance() {
        if (isStackTrace) {
            return new ChecksumException();
        }
        return INSTANCE;
    }

    public static ChecksumException getChecksumInstance(Throwable th) {
        if (isStackTrace) {
            return new ChecksumException(th);
        }
        return INSTANCE;
    }

    private ChecksumException(Throwable th) {
        super(th);
    }

    private ChecksumException() {
    }
}
