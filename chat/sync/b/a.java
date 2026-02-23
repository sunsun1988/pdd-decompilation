package com.xunmeng.pinduoduo.chat.sync.b;

import com.xunmeng.pinduoduo.chat.api.foundation.t;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class a {
    public static void a(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        int i6 = 1;
        if (i != 0) {
            if (i != 1) {
                if (i != 14) {
                    return;
                }
                if (z) {
                    i4 = 3;
                } else {
                    i4 = 8;
                }
            } else {
                i4 = z ? 2 : 7;
            }
        } else if (i2 == 1) {
            if (z) {
                i4 = 4;
            } else {
                i4 = 9;
            }
        } else if (i2 == 0) {
            if (z) {
                i4 = 5;
            } else {
                i4 = 10;
            }
        } else if (i2 == -1) {
            if (!z) {
                i6 = 6;
            }
            i4 = i6;
        } else {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.b("ChatCmtReportHelper", "type=%s , subType=%s", Integer.valueOf(i), Integer.valueOf(i2));
            return;
        }
        t.a(90465, i4, i3);
        if (z) {
            i5 = 25;
        } else {
            i5 = 27;
        }
        t.a(90465, i5, i3);
    }

    public static void b(int i, int i2) {
        int i3 = 14;
        if (i != 0) {
            if (i != 1) {
                if (i != 14) {
                    return;
                }
                i3 = 13;
            } else {
                i3 = 12;
            }
        } else if (i2 != 1) {
            if (i2 == 0) {
                i3 = 15;
            } else if (i2 == -1) {
                i3 = 11;
            } else {
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.b.b("ChatCmtReportHelper", "type=%s , subType=%s", Integer.valueOf(i), Integer.valueOf(i2));
                return;
            }
        }
        t.b(90465, 26);
        t.b(90465, i3);
    }
}
