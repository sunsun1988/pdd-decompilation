package com.xunmeng.pinduoduo.badge.leolin;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ShortcutBadgeException extends Throwable {
    public int errorCode;

    public ShortcutBadgeException(int i, String str, Throwable th) {
        super(str, th);
        this.errorCode = i;
    }

    public ShortcutBadgeException(String str, Throwable th) {
        super(str, th);
    }

    public ShortcutBadgeException(String str) {
        super(str);
    }
}
