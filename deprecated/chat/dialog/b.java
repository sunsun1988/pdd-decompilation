package com.xunmeng.pinduoduo.deprecated.chat.dialog;

import android.app.Dialog;
import com.xunmeng.pinduoduo.api_router.a.a;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f13972a = "b";
    private a.InterfaceC0354a i;
    private final List<a> j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.deprecated.chat.dialog.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static class C0612b {

        /* renamed from: a  reason: collision with root package name */
        public static b f13975a = new b();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        Dialog f13974a;
        int b;

        public a(Dialog dialog, int i) {
            this.f13974a = dialog;
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean g(a aVar) {
        if (aVar.b == f.f13979a) {
            return true;
        }
        return false;
    }

    public void c(a aVar) {
        if (aVar != null) {
            if (aVar.b == f.f13979a) {
                synchronized (this.j) {
                    m.b.i(this.j).m(c.f13976a);
                    this.j.clear();
                }
            }
            this.j.add(aVar);
        }
    }

    public void d(a aVar) {
        if (aVar != null) {
            this.j.remove(aVar);
        }
    }

    public void e() {
        synchronized (this.j) {
            m.b.i(this.j).o(d.f13977a).m(e.f13978a);
        }
    }

    private b() {
        this.j = Collections.synchronizedList(new ArrayList());
        this.i = new a.InterfaceC0354a() { // from class: com.xunmeng.pinduoduo.deprecated.chat.dialog.b.1
            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void b(PageStack pageStack) {
                b.this.e();
            }

            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void c(PageStack pageStack) {
                b.this.e();
            }

            @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
            public void d(PageStack pageStack) {
                b.this.e();
            }
        };
        com.xunmeng.pinduoduo.api_router.a.a.a().s(this.i);
    }

    public static b b() {
        return C0612b.f13975a;
    }
}
