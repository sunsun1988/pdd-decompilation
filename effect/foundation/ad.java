package com.xunmeng.pinduoduo.effect.foundation;

import java.io.IOException;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ad {
    Set<String> a();

    ae b(String str);

    String c(String str);

    String d(String str);

    String[] e(String str) throws IOException;

    boolean f(String str);

    void g(String... strArr);

    void h(String... strArr);

    void i(List<String> list, String str, IFetcherListener iFetcherListener, boolean z);

    void j(List<String> list, IFetcherListener iFetcherListener, boolean z);
}
