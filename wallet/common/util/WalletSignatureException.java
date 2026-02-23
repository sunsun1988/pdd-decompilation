package com.xunmeng.pinduoduo.wallet.common.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletSignatureException extends Exception {
    public static final int ERROR_DECRYPTION = 10;
    public static final int ERROR_ENCRYPTION = 11;
    public static final int ERROR_INIT_SIGNATURE = 5;
    public static final int ERROR_KEY_INVALID = 4;
    public static final int ERROR_SIGN_FAILED = 8;
    public static final int ERROR_SYSTEM_UNSUPPORTED = 2;
    protected int error;

    public static WalletSignatureException wrap(int i, Exception exc) {
        if (exc instanceof WalletSignatureException) {
            return (WalletSignatureException) exc;
        }
        return new WalletSignatureException(i, exc);
    }

    public WalletSignatureException(int i) {
        this.error = i;
    }

    public WalletSignatureException(int i, String str) {
        super(str);
        this.error = i;
    }

    public WalletSignatureException(int i, Throwable th) {
        super(th);
        this.error = i;
    }

    public int getError() {
        return this.error;
    }
}
