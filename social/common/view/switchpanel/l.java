package com.xunmeng.pinduoduo.social.common.view.switchpanel;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.l;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l<K> {

    /* renamed from: a  reason: collision with root package name */
    protected final Map<K, Pair<String, List<CommentPostcard>>> f22203a = new HashMap();
    public K b;
    private final o q;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(List<CommentPostcard> list);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(String str, List<CommentPostcard> list);
    }

    private List<CommentPostcard> r(CommentPostcard commentPostcard) {
        List<CommentPostcard> list;
        K k = this.b;
        String str = com.pushsdk.a.d;
        if (k == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752h", "0");
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(commentPostcard);
            return arrayList;
        }
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f22203a, k);
        if (pair != null) {
            list = (List) pair.second;
        } else {
            list = null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!list.contains(commentPostcard)) {
            list.add(commentPostcard);
        }
        if (pair != null) {
            str = (String) pair.first;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f22203a, this.b, new Pair(str, list));
        return list;
    }

    private List<CommentPostcard> s(CommentPostcard commentPostcard) {
        K k = this.b;
        String str = com.pushsdk.a.d;
        List<CommentPostcard> list = null;
        if (k == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752h", "0");
        } else {
            Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f22203a, k);
            if (pair != null) {
                list = (List) pair.second;
            }
            if (list == null) {
                list = new ArrayList<>();
            }
            list.remove(commentPostcard);
            if (pair != null) {
                str = (String) pair.first;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f22203a, this.b, new Pair(str, list));
        }
        return list;
    }

    public l<K> d(com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.b bVar) {
        this.q.i = bVar;
        return this;
    }

    public l<K> e(KeyboardMonitor keyboardMonitor) {
        this.q.d = keyboardMonitor;
        return this;
    }

    public l<K> f(final b bVar) {
        this.q.g = new com.xunmeng.pinduoduo.social.common.view.q(this, bVar) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.m
            private final l b;
            private final l.b c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                this.b.p(this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = bVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
            }
        };
        return this;
    }

    public l<K> g(final a aVar) {
        this.q.h = new com.xunmeng.pinduoduo.social.common.view.q(this, aVar) { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.n
            private final l b;
            private final l.a c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                this.b.o(this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
            }
        };
        return this;
    }

    public l<K> h(String str) {
        this.q.l(str);
        return this;
    }

    public void i(String str, K k) {
        String str2;
        List<CommentPostcard> list;
        this.b = k;
        this.q.l(str);
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f22203a, k);
        PLog.logI("InputPanel", "show key is " + k + ", pair is " + pair, "0");
        o oVar = this.q;
        if (pair == null) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = (String) pair.first;
        }
        oVar.o(str2);
        o oVar2 = this.q;
        if (pair == null) {
            list = null;
        } else {
            list = (List) pair.second;
        }
        oVar2.n(list);
        this.q.show();
    }

    public void j() {
        this.q.cancel();
    }

    public int k() {
        return this.q.m();
    }

    public l<K> n(int i) {
        this.q.p(i);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(a aVar, View view) {
        List<CommentPostcard> list;
        Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f22203a, this.b);
        if (pair == null) {
            list = null;
        } else {
            list = (List) pair.second;
        }
        aVar.a(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(b bVar, View view) {
        List<CommentPostcard> list;
        String k = this.q.k();
        Pair<String, List<CommentPostcard>> remove = this.f22203a.remove(this.b);
        PLog.logI("OnPreventFastClickListener", "onSendClick realClick content is " + k + ", draft pair is " + remove, "0");
        if (remove == null) {
            list = null;
        } else {
            list = (List) remove.second;
        }
        bVar.a(k, list);
    }

    private l(o oVar) {
        this.q = oVar;
        oVar.j = new TextWatcher() { // from class: com.xunmeng.pinduoduo.social.common.view.switchpanel.l.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                List list;
                String valueOf = String.valueOf(editable);
                Pair pair = (Pair) com.xunmeng.pinduoduo.aop_defensor.l.h(l.this.f22203a, l.this.b);
                if (pair == null) {
                    list = null;
                } else {
                    list = (List) pair.second;
                }
                Pair pair2 = new Pair(valueOf, list);
                PLog.logI("InputPanel", "afterTextChanged newPair is " + pair2 + " key is " + l.this.b, "0");
                com.xunmeng.pinduoduo.aop_defensor.l.I(l.this.f22203a, l.this.b, pair2);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
    }

    public static <KEY> l<KEY> c(Context context) {
        Activity d = x.d(context);
        if (d == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007520", "0");
            return null;
        }
        o oVar = new o(d);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.common.view.switchpanel.g_0");
        return new l<>(oVar);
    }

    public void l(CommentPostcard commentPostcard) {
        this.q.n(r(commentPostcard));
    }

    public void m(CommentPostcard commentPostcard) {
        this.q.n(s(commentPostcard));
    }
}
