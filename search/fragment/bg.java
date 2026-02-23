package com.xunmeng.pinduoduo.search.fragment;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bg {
    private final ConcurrentHashMap<Integer, CopyOnWriteArrayList<RecyclerView.ViewHolder>> h = new ConcurrentHashMap<>();
    private int i;
    private int j;
    private View k;
    private com.xunmeng.pinduoduo.search.b.a l;

    private void m(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.h, Integer.valueOf((int) ConversationInfo.CONVERSATION_SUB_TYPE_MALL), copyOnWriteArrayList);
        for (int i = 0; i < this.i; i++) {
            try {
                copyOnWriteArrayList.add(new com.xunmeng.pinduoduo.search.holder.f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04b1, viewGroup, false), com.xunmeng.android_ui.util.k.f2284a));
            } catch (Exception unused) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Ky", "0");
            }
        }
    }

    private void n(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.h, 1, copyOnWriteArrayList);
        for (int i = 0; i < this.j; i++) {
            try {
                copyOnWriteArrayList.add(new com.xunmeng.pinduoduo.search.holder.s(layoutInflater.inflate(R.layout.pdd_res_0x7f0c048c, viewGroup, false), com.xunmeng.pinduoduo.app_search_common.b.a.ac));
            } catch (Exception unused) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074KX", "0");
            }
        }
    }

    public RecyclerView.ViewHolder f(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, Integer.valueOf(i));
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            return (RecyclerView.ViewHolder) copyOnWriteArrayList.remove(com.xunmeng.pinduoduo.aop_defensor.l.x(copyOnWriteArrayList) - 1);
        }
        return null;
    }

    public bg(Activity activity, int i) {
        this.i = 6;
        this.j = 6;
        if (com.xunmeng.pinduoduo.search.s.u.C()) {
            float displayHeight = ((((ScreenUtil.getDisplayHeight(activity) - i) - com.xunmeng.pinduoduo.search.d.b.I) - com.xunmeng.pinduoduo.search.d.b.J) - com.xunmeng.pinduoduo.search.d.b.g) * 1.0f;
            int ceil = (int) Math.ceil(displayHeight / activity.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080128));
            if (ceil > 0 && ceil < this.i) {
                this.i = ceil;
            }
            int ceil2 = ((int) Math.ceil(displayHeight / com.xunmeng.pinduoduo.search.holder.s.H(activity))) * 2;
            if (ceil2 > 0 && ceil2 < this.j) {
                this.j = ceil2;
            }
        }
    }

    public void e(final LayoutInflater layoutInflater, final ViewGroup viewGroup) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "SearchResultViewPool#preCreateViewHolder", new Runnable(this, layoutInflater, viewGroup) { // from class: com.xunmeng.pinduoduo.search.fragment.bh

            /* renamed from: a  reason: collision with root package name */
            private final bg f20234a;
            private final LayoutInflater b;
            private final ViewGroup c;

            @Override // java.lang.Runnable
            public void run() {
                this.f20234a.g(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20234a = this;
                this.b = layoutInflater;
                this.c = viewGroup;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        m(layoutInflater, viewGroup);
        n(layoutInflater, viewGroup);
    }

    public void b(com.xunmeng.pinduoduo.search.b.a aVar) {
        this.l = aVar;
    }

    public void d(View view) {
        this.k = view;
    }

    public com.xunmeng.pinduoduo.search.b.a a() {
        return this.l;
    }

    public View c() {
        return this.k;
    }
}
