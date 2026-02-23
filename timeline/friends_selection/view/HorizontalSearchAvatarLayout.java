package com.xunmeng.pinduoduo.timeline.friends_selection.view;

import android.content.Context;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HorizontalSearchAvatarLayout extends RelativeLayout {
    private Context c;
    private RecyclerView d;
    private com.xunmeng.pinduoduo.timeline.friends_selection.a.u e;
    private View f;
    private FriendsSelectorViewModel g;

    private void h(Context context) {
        this.c = context;
        this.g = FriendsSelectorViewModel.a(context);
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0687, this);
        i();
    }

    public void a(boolean z, int i) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.getItemAnimator()).f(a.b);
        this.e.a(z, i);
    }

    public void b() {
        this.e.notifyDataSetChanged();
    }

    public void setDividerVisibility(int i) {
        View view = this.f;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public HorizontalSearchAvatarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(context);
    }

    public HorizontalSearchAvatarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h(context);
    }

    private void i() {
        this.d = (RecyclerView) findViewById(R.id.pdd_res_0x7f091480);
        this.f = findViewById(R.id.pdd_res_0x7f0914cf);
        this.e = new com.xunmeng.pinduoduo.timeline.friends_selection.a.u(getContext(), this.g);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        linearLayoutManager.setStackFromEnd(true);
        this.d.setLayoutManager(linearLayoutManager);
        this.d.setAdapter(this.e);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(false);
        this.d.setItemAnimator(defaultItemAnimator);
    }
}
