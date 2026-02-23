package com.xunmeng.pinduoduo.timeline.friends_selection.view;

import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.timeline.friends_selection.Consts;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.timeline.service.dk;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SearchResultLayout extends FrameLayout {
    private RecyclerView h;
    private TextView i;
    private LinearLayoutManager j;
    private com.xunmeng.pinduoduo.timeline.friends_selection.a.l k;
    private FriendsSelectorViewModel l;
    private final RecyclerView.OnScrollListener m;

    public SearchResultLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Consts.SelectStatus selectStatus) {
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(com.xunmeng.pinduoduo.timeline.extension.selection.d dVar) {
        boolean z;
        com.xunmeng.pinduoduo.timeline.friends_selection.a.l lVar = this.k;
        if (dVar.F().isEmpty() && TextUtils.isEmpty(dVar.i)) {
            z = false;
        } else {
            z = true;
        }
        lVar.b = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(FriendInfo friendInfo) {
        this.k.e(friendInfo);
    }

    public SearchResultLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.SearchResultLayout.2
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                int findFirstVisibleItemPosition = SearchResultLayout.this.j.findFirstVisibleItemPosition();
                SideBarIndex.IBarIndex d = SearchResultLayout.this.k.d(findFirstVisibleItemPosition);
                if (d == null) {
                    SearchResultLayout.this.i.setVisibility(8);
                    return;
                }
                RecyclerView.ViewHolder findViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(findFirstVisibleItemPosition);
                findViewHolderForLayoutPosition.getClass();
                View view = findViewHolderForLayoutPosition.itemView;
                if (findFirstVisibleItemPosition == 0 && view.getTop() == 0) {
                    SearchResultLayout.this.i.setVisibility(8);
                    return;
                }
                SearchResultLayout.this.i.setVisibility(0);
                if (d instanceof SideBarIndex.CharBarIndex) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchResultLayout.this.i, ((SideBarIndex.CharBarIndex) d).getWord());
                } else if (d instanceof SideBarIndex.DrawableBarIndex) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(SearchResultLayout.this.i, ((SideBarIndex.DrawableBarIndex) d).getHints());
                }
                int height = (view.getHeight() + view.getTop()) - SearchResultLayout.this.i.getMeasuredHeight();
                int i4 = findFirstVisibleItemPosition + 1;
                SideBarIndex.IBarIndex d2 = SearchResultLayout.this.k.d(i4);
                if (height < 0 && d2 != null && d2.getFirstPos() == i4) {
                    SearchResultLayout.this.i.setY(height);
                } else {
                    SearchResultLayout.this.i.setY(0.0f);
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                super.onScrollStateChanged(recyclerView, i2);
                if (i2 == 1) {
                    dk.e((Activity) SearchResultLayout.this.getContext());
                }
            }
        };
        n(context);
    }

    private void n(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0698, this);
        setBackgroundColor(-723724);
        o();
    }

    private void o() {
        this.h = (RecyclerView) findViewById(R.id.pdd_res_0x7f091232);
        this.i = (TextView) findViewById(R.id.pdd_res_0x7f091b24);
        FriendsSelectorViewModel a2 = FriendsSelectorViewModel.a(getContext());
        this.l = a2;
        com.xunmeng.pinduoduo.timeline.friends_selection.a.l lVar = new com.xunmeng.pinduoduo.timeline.friends_selection.a.l(a2);
        this.k = lVar;
        this.h.setAdapter(lVar);
        this.h.setItemAnimator(null);
        this.h.getRecycledViewPool().c(10, 12);
        this.h.getRecycledViewPool().c(15, 12);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.SearchResultLayout.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.LinearLayoutManager
            public int getExtraLayoutSpace(RecyclerView.State state) {
                return 500;
            }
        };
        this.j = linearLayoutManager;
        this.h.setLayoutManager(linearLayoutManager);
        this.h.setVerticalScrollBarEnabled(false);
        this.h.addOnScrollListener(this.m);
        this.l.b().observe((FragmentActivity) getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.d

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultLayout f23218a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23218a.d((Consts.SelectStatus) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23218a = this;
            }
        });
        this.l.c().observe((FragmentActivity) getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.e

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultLayout f23219a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23219a.c((FriendInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23219a = this;
            }
        });
        this.l.e().observe((FragmentActivity) getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.f

            /* renamed from: a  reason: collision with root package name */
            private final SearchResultLayout f23220a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23220a.b((com.xunmeng.pinduoduo.timeline.extension.selection.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23220a = this;
            }
        });
    }

    public void a(String str, List<FriendInfo> list) {
        if (TextUtils.isEmpty(str)) {
            this.k.f(null, null);
            setVisibility(4);
            return;
        }
        this.k.f(str, list);
        setVisibility(0);
    }
}
