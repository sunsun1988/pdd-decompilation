package com.xunmeng.pinduoduo.timeline.friends_selection.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.widget.SearchView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.FriendSearchView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SingleTopSearchView extends FrameLayout implements com.xunmeng.pinduoduo.social.common.view.z {
    private View h;
    private View i;
    private FriendSearchView j;
    private TextView k;
    private String l;
    private com.xunmeng.pinduoduo.timeline.friends_selection.e.a m;
    private FriendsSelectorViewModel o;

    public SingleTopSearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void r(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 4);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 4);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
    }

    private void s(final String str) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.m).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, str) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.j
            private final SingleTopSearchView b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.a(this.c, (com.xunmeng.pinduoduo.timeline.friends_selection.e.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(String str, com.xunmeng.pinduoduo.timeline.friends_selection.e.a aVar) {
        aVar.c(str, new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.k
            private final SingleTopSearchView b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.b((com.xunmeng.pinduoduo.timeline.friends_selection.c.c) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(com.xunmeng.pinduoduo.timeline.friends_selection.c.c cVar) {
        this.o.d().postValue(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        this.j.getEtInput().setText(com.pushsdk.a.d);
        com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.j.getEtInput());
        r(false);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.z
    public void n() {
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.j.getEtInput().getText().toString());
        this.l = l;
        s(l);
    }

    public SingleTopSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        p(context);
    }

    private void p(Context context) {
        FriendsSelectorViewModel a2 = FriendsSelectorViewModel.a(getContext());
        this.o = a2;
        if (a2 != null) {
            this.m = a2.B();
        }
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c069a, this);
        q();
    }

    private void q() {
        this.h = findViewById(R.id.pdd_res_0x7f090f4e);
        this.i = findViewById(R.id.pdd_res_0x7f090f52);
        FriendSearchView friendSearchView = (FriendSearchView) findViewById(R.id.pdd_res_0x7f0914c0);
        this.j = friendSearchView;
        friendSearchView.setBackRes(R.drawable.pdd_res_0x7f070409);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091776);
        this.k = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_share_cancel));
        this.j.setDeleteBtnPaddingRight(ScreenUtil.dip2px(10.0f));
        this.j.setHint(ImString.get(R.string.app_timeline_moment_chat_forward_search_text));
        this.j.setHeight(ScreenUtil.dip2px(38.0f));
        this.j.setSearchListener(this);
        this.j.setSearchViewListener(new SearchView.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.g
            private final SingleTopSearchView b;

            @Override // com.xunmeng.pinduoduo.base.widget.SearchView.c
            public void a(String str) {
                this.b.f(str);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.j.setOnDeleteListener(new SearchView.b() { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.SingleTopSearchView.1
            @Override // com.xunmeng.pinduoduo.base.widget.SearchView.b
            public void a(String str) {
                SingleTopSearchView.this.j.getEtInput().setCursorVisible(true);
            }

            @Override // com.xunmeng.pinduoduo.base.widget.SearchView.b
            public void b() {
                SingleTopSearchView.this.j.getEtInput().requestFocus();
                com.xunmeng.pinduoduo.basekit.util.v.b(SingleTopSearchView.this.getContext(), SingleTopSearchView.this.j.getEtInput());
            }
        });
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.h

            /* renamed from: a  reason: collision with root package name */
            private final SingleTopSearchView f23221a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23221a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23221a = this;
            }
        });
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.i

            /* renamed from: a  reason: collision with root package name */
            private final SingleTopSearchView f23222a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23222a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23222a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(final com.xunmeng.pinduoduo.timeline.friends_selection.c.c cVar) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).post("SingleTopSearchView#matchKeyword", new Runnable(this, cVar) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.l

            /* renamed from: a  reason: collision with root package name */
            private final SingleTopSearchView f23223a;
            private final com.xunmeng.pinduoduo.timeline.friends_selection.c.c b;

            @Override // java.lang.Runnable
            public void run() {
                this.f23223a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23223a = this;
                this.b = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        EventTrackSafetyUtils.with(getContext()).pageElSn(4433778).click().track();
        r(true);
        this.j.getEtInput().requestFocus();
        com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.j.getEtInput());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str) {
        com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.j.getEtInput());
        this.j.getEtInput().setCursorVisible(false);
    }
}
