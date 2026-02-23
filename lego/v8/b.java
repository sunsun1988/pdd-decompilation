package com.xunmeng.pinduoduo.lego.v8;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.LegoLifecycleObserver;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.view.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements f {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.lego.v8.core.c f16765a;
    public DefaultLifecycleObserver b;
    private Parser.Node h;

    public static b c(Context context, String str) throws Exception {
        b bVar = new b();
        com.xunmeng.pinduoduo.lego.v8.core.c c = com.xunmeng.pinduoduo.lego.util.a.c(context);
        bVar.f16765a = c;
        c.cd();
        bVar.h = (Parser.Node) c.cf().z(str);
        bVar.i(context);
        return bVar;
    }

    private void i(Context context) {
        if ((context instanceof LifecycleOwner) && this.b == null) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            if (com.xunmeng.pinduoduo.m2.core.a.L()) {
                Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                LegoLifecycleObserver legoLifecycleObserver = new LegoLifecycleObserver(this);
                this.b = legoLifecycleObserver;
                lifecycle.a(legoLifecycleObserver);
                return;
            }
            Lifecycle lifecycle2 = lifecycleOwner.getLifecycle();
            LegoFunction$1 legoFunction$1 = new LegoFunction$1(this, lifecycleOwner);
            this.b = legoFunction$1;
            lifecycle2.a(legoFunction$1);
        }
    }

    private void j() {
        if (this.b == null) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16765a;
        if (cVar != null && cVar.bI() != null) {
            if (this.b != null && (this.f16765a.bI() instanceof LifecycleOwner)) {
                ((LifecycleOwner) this.f16765a.bI()).getLifecycle().b(this.b);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073MU", "0");
    }

    public Object d(List<Object> list) throws Exception {
        Parser.Node s;
        if (this.h == null || this.f16765a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof Parser.Node) {
                    arrayList.add((Parser.Node) obj);
                } else {
                    arrayList.add(com.xunmeng.el.v8.c.a.d(obj));
                }
            }
        }
        if (this.f16765a.db()) {
            s = this.f16765a.cf().w(this.f16765a.cg().getIndexFunction(), arrayList, null);
        } else if (this.h.t == 5) {
            s = this.f16765a.cf().s(this.h.q.get(0), arrayList);
        } else {
            s = this.f16765a.cf().s(this.h, arrayList);
        }
        Object a2 = com.xunmeng.el.v8.c.a.a(s);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.Func", "call: " + a2);
        return a2;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.f
    public void f() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16765a;
        if (cVar != null) {
            cVar.bT();
            this.f16765a = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.f
    public boolean g() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16765a;
        if (cVar != null && cVar.db()) {
            return true;
        }
        return false;
    }

    public void e() {
        j();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.f16765a;
        if (cVar != null) {
            cVar.bT();
            this.f16765a = null;
        }
    }
}
