package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class z extends RecyclerView.ViewHolder {
    private ViewGroup e;
    private ViewGroup f;
    private ImageView g;
    private TextView h;

    public void b(String str) {
        TextView textView;
        c(true);
        if (!TextUtils.isEmpty(str) && (textView = this.h) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view, BaseLoadingListAdapter baseLoadingListAdapter, com.xunmeng.pinduoduo.mall.a.j jVar, BaseLoadingListAdapter.OnLoadMoreListener onLoadMoreListener, View view2) {
        int i;
        c(false);
        this.g.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.pdd_res_0x7f01002c));
        NewEventTrackerUtils.with(view.getContext()).pageElSn(4806973).click().track();
        if (baseLoadingListAdapter instanceof com.xunmeng.pinduoduo.mall.b.c) {
            i = ((com.xunmeng.pinduoduo.mall.b.c) baseLoadingListAdapter).Y();
        } else {
            i = 0;
        }
        if (jVar != null) {
            jVar.b();
            jVar.a(false);
        }
        if (onLoadMoreListener != null && i < 10) {
            onLoadMoreListener.onLoadMore();
        }
    }

    public void c(boolean z) {
        int i;
        ViewGroup viewGroup = this.e;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewGroup.setVisibility(i);
        ViewGroup viewGroup2 = this.f;
        if (z) {
            i2 = 8;
        }
        viewGroup2.setVisibility(i2);
        if (z) {
            this.g.clearAnimation();
        }
    }

    public z(final View view, final BaseLoadingListAdapter.OnLoadMoreListener onLoadMoreListener, final BaseLoadingListAdapter baseLoadingListAdapter, final com.xunmeng.pinduoduo.mall.a.j jVar) {
        super(view);
        this.e = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090fdd);
        this.f = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090fce);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090fcc);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f09188b);
        this.e.setOnClickListener(new View.OnClickListener(this, view, baseLoadingListAdapter, jVar, onLoadMoreListener) { // from class: com.xunmeng.pinduoduo.mall.holder.aa

            /* renamed from: a  reason: collision with root package name */
            private final z f17650a;
            private final View b;
            private final BaseLoadingListAdapter c;
            private final com.xunmeng.pinduoduo.mall.a.j d;
            private final BaseLoadingListAdapter.OnLoadMoreListener e;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17650a.d(this.b, this.c, this.d, this.e, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17650a = this;
                this.b = view;
                this.c = baseLoadingListAdapter;
                this.d = jVar;
                this.e = onLoadMoreListener;
            }
        });
    }

    public static z a(LayoutInflater layoutInflater, ViewGroup viewGroup, BaseLoadingListAdapter.OnLoadMoreListener onLoadMoreListener, BaseLoadingListAdapter baseLoadingListAdapter, WeakReference<BaseFragment> weakReference, com.xunmeng.pinduoduo.mall.a.j jVar) {
        return new z(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0334, viewGroup, false), onLoadMoreListener, baseLoadingListAdapter, jVar);
    }
}
