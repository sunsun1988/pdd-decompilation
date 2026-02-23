package com.xunmeng.pinduoduo.api_router.interfaces;

import android.content.Context;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.api_router.a.a;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {
    List<PageStack> a();

    List<PageStack> c();

    void d(PageStack pageStack);

    void e(PageStack pageStack);

    void f(PageStack pageStack);

    void g(PageStack pageStack);

    void h(PageStack pageStack);

    void i(Context context, PageStack pageStack);

    void j(Context context, PageStack pageStack);

    void k(e eVar);

    void l(String str);

    String m();

    String n();

    String o();

    PageStack p();

    PageStack q();

    PageStack r();

    void s(a.InterfaceC0354a interfaceC0354a);

    void t(a.InterfaceC0354a interfaceC0354a);

    void u(a.b bVar);

    void v(a.b bVar);

    String w(ForwardProps forwardProps);

    void x(Map<String, String> map);

    List<String> y();

    void z(int i);
}
