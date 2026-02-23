package com.xunmeng.pinduoduo.search.q.b;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends com.xunmeng.pinduoduo.app_search_common.e.e {
    private final TextView i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        this.f7783a.setMaxWidth(((ScreenUtil.getDisplayWidth(view.getContext()) - (ScreenUtil.dip2px(14.0f) * 2)) - ScreenUtil.dip2px(6.0f)) - this.i.getMeasuredWidth());
    }

    public d(final View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.i = textView;
        ThreadPool.getInstance().uiTaskWithView(textView, ThreadBiz.Search, "SuggestionSearchedRecentlyVH#SuggestionSearchedRecentlyVH", new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.search.q.b.e

            /* renamed from: a  reason: collision with root package name */
            private final d f20364a;
            private final View b;

            @Override // java.lang.Runnable
            public void run() {
                this.f20364a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20364a = this;
                this.b = view;
            }
        });
    }

    public static d g(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04e1, viewGroup, false));
    }
}
