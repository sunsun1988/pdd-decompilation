package com.xunmeng.pinduoduo.goods.k.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.k.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView c;
    private com.xunmeng.pinduoduo.goods.k.a.a d;
    private WeakReference<f> e;

    public void a(com.xunmeng.pinduoduo.goods.k.a.a aVar, String str, f fVar) {
        this.d = aVar;
        this.e = new WeakReference<>(fVar);
        l.O(this.c, str);
        this.itemView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        f fVar;
        WeakReference<f> weakReference = this.e;
        if (weakReference != null && (fVar = weakReference.get()) != null) {
            this.d.f = true;
            fVar.d();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Di", "0");
        if (aa.a()) {
            return;
        }
        if (this.d != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Goods, "LimitOpenDescHolder#onClick#LimitDecsOnClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.goods.k.c.b

                /* renamed from: a  reason: collision with root package name */
                private final a f16004a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16004a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16004a = this;
                }
            });
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Dj", "0");
        com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.LimitOpenDescHolder#click", "click, mLimitDialogData is null");
    }

    public a(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091945);
    }
}
