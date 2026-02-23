package com.xunmeng.pinduoduo.timeline.friends_selection.d;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.timeline.friends_selection.a.u;
import com.xunmeng.pinduoduo.timeline.friends_selection.view.MultiSearchView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public MultiSearchView f23181a;
    public String b;
    public FriendsSelectorViewModel c;
    public u.a d;
    private TextView j;

    public void f(boolean z, boolean z2) {
        int i;
        String v = this.c.v();
        if (!TextUtils.isEmpty(this.f23181a.getEtInput().getText()) || !TextUtils.isEmpty(v) || z2) {
            this.f23181a.getEtInput().setText(v);
        }
        if (!TextUtils.isEmpty(v)) {
            this.f23181a.getEtInput().setSelection(l.m(v));
        }
        TextView textView = this.j;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public void g(final String str) {
        f.c(this.c).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, str) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.d.c
            private final b b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.h(this.c, (FriendsSelectorViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(com.xunmeng.pinduoduo.timeline.friends_selection.c.c cVar) {
        this.c.d().postValue(cVar);
    }

    public b(final View view, u.a aVar) {
        super(view);
        this.c = FriendsSelectorViewModel.a(view.getContext());
        this.d = aVar;
        this.f23181a = (MultiSearchView) view.findViewById(R.id.pdd_res_0x7f0914c0);
        this.j = (TextView) view.findViewById(R.id.icon);
        this.f23181a.setBackColor(0);
        this.f23181a.setHint(ImString.get(R.string.app_timeline_moment_chat_forward_search_text));
        this.f23181a.setSearchViewListener(new MultiSearchView.a() { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.d.b.1
            @Override // com.xunmeng.pinduoduo.timeline.friends_selection.view.MultiSearchView.a
            public void c(String str) {
                v.a(view.getContext(), b.this.f23181a.getEtInput());
                b.this.f23181a.getEtInput().setCursorVisible(false);
            }

            @Override // com.xunmeng.pinduoduo.timeline.friends_selection.view.MultiSearchView.a
            public void d(String str) {
                b.this.f23181a.getEtInput().setCursorVisible(true);
                b.this.c.f().setValue(true);
            }

            @Override // com.xunmeng.pinduoduo.timeline.friends_selection.view.MultiSearchView.a
            public void e() {
                b bVar = b.this;
                bVar.b = l.l(bVar.f23181a.getEtInput().getText().toString());
                b bVar2 = b.this;
                bVar2.g(bVar2.b);
            }

            @Override // com.xunmeng.pinduoduo.timeline.friends_selection.view.MultiSearchView.a
            public void f() {
                f.c(b.this.d).f(e.b);
            }
        });
    }

    public static b e(ViewGroup viewGroup, u.a aVar) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0657, viewGroup, false), aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, FriendsSelectorViewModel friendsSelectorViewModel) {
        friendsSelectorViewModel.w(str);
        friendsSelectorViewModel.B().c(str, new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.d.d
            private final b b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.i((com.xunmeng.pinduoduo.timeline.friends_selection.c.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }
}
