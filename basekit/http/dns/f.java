package com.xunmeng.pinduoduo.basekit.http.dns;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface f {
    int c();

    e d(String str, String str2, String str3, String str4, List<String> list, boolean z);

    boolean e(String str, String str2);

    void f(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3);

    void g(String str, boolean z);

    boolean h();

    long i();

    boolean j();

    String k();

    String l();

    boolean m();

    @Deprecated
    List<InetAddress> n(String str);

    List<InetAddress> o(String str, List<InetAddress> list);

    boolean p(String str);
}
