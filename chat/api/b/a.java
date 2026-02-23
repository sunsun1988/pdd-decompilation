package com.xunmeng.pinduoduo.chat.api.b;

import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements MessageReceiver {
    private static final String e = "a";
    private static a f;

    /* renamed from: a  reason: collision with root package name */
    public int f8953a = 2;
    public boolean b = true;

    public static a c() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private a() {
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
    }

    public boolean d() {
        return true;
    }
}
