package com.xunmeng.pinduoduo.qrcode.embed.encode;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class FormatException extends ReaderException {
    private static final FormatException INSTANCE;

    static {
        FormatException formatException = new FormatException();
        INSTANCE = formatException;
        formatException.setStackTrace(NO_TRACE);
    }

    public static FormatException getFormatInstance() {
        if (isStackTrace) {
            return new FormatException();
        }
        return INSTANCE;
    }

    public static FormatException getFormatInstance(Throwable th) {
        if (isStackTrace) {
            return new FormatException(th);
        }
        return INSTANCE;
    }

    private FormatException(Throwable th) {
        super(th);
    }

    private FormatException() {
    }
}
