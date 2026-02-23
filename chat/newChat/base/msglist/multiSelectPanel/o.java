package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel;

import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    private static o i;

    public static o a() {
        if (i == null) {
            i = new o();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel f(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel g(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel h(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    public Set<Long> b(Fragment fragment) {
        return (Set) m.b.a(fragment).g(p.f12728a).g(q.f12729a).g(t.f12732a).c(new android.support.v4.util.b());
    }

    public boolean c(Fragment fragment) {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(fragment).g(u.f12733a).g(v.f12734a).g(w.f12735a).c(false));
    }

    public void d(Fragment fragment, final boolean z) {
        m.b.a(fragment).g(x.f12736a).g(r.f12730a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.s

            /* renamed from: a  reason: collision with root package name */
            private final boolean f12731a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((ChatViewModel) obj).g(this.f12731a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12731a = z;
            }
        });
    }

    private o() {
    }
}
