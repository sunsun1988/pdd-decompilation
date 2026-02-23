package com.xunmeng.pinduoduo.chat.messagebox.b;

import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11957a;

    public static boolean b() {
        e c = d.c(new Object[0], null, f11957a, true, 21629);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_message_box_delete_callback_thread", true);
    }

    public static boolean c() {
        e c = d.c(new Object[0], null, f11957a, true, 21636);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_create_msg_send_time_ms_6360", true);
    }

    public static boolean d() {
        e c = d.c(new Object[0], null, f11957a, true, 21637);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_chat_message_box_enable_unread_node_fix", true);
    }
}
