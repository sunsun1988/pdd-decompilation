package com.xunmeng.pinduoduo.chat.messagebox.service.c;

import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface a {
    long a(MsgboxMessage msgboxMessage);

    MsgboxMessage b(String str);

    MsgboxMessage c(String str);

    List<MsgboxMessage> d(String str);

    List<MsgboxMessage> e(String str);

    int f(String str);

    int g(String str, String str2);

    boolean h(String str, int i);

    boolean i(String str, int i);

    boolean j(List<MsgboxMessage> list);

    List<String> k(String str, String str2);

    long l(String str);

    Map<String, Long> m(String str, List<String> list);

    long n(String str, String str2);

    long o(String str);

    List<MsgboxMessage> p(int i, int i2, int i3);

    List<MsgboxMessage> q(String str, int i, int i2, String str2);

    List<MsgboxMessage> r(String str, List<String> list);

    List<MsgboxMessage> s(String str, String[] strArr, String str2, String str3);

    void t();

    void u(String str, int i);
}
