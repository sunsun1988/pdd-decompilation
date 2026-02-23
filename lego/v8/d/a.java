package com.xunmeng.pinduoduo.lego.v8.d;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.lego.v8.list.h;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static PddHandler f;
    private final WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> e;
    private final String d = "LegoTrackManager";

    /* renamed from: a  reason: collision with root package name */
    List<String> f16862a = new ArrayList();

    public void b(final String str) {
        if (this.f16862a.contains(str)) {
            return;
        }
        f.post("LegoTrackManager#manualTrack", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.lego.v8.d.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16863a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16863a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16863a = this;
                this.b = str;
            }
        });
        this.f16862a.add(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str) {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.e.get();
        if (cVar != null && !TextUtils.isEmpty(str)) {
            h.a(str, cVar);
        }
    }

    public a(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.e = new WeakReference<>(cVar);
        if (f == null) {
            f = com.xunmeng.pinduoduo.lego.a.i();
        }
    }
}
