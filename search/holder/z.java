package com.xunmeng.pinduoduo.search.holder;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class z implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20322a;
    private static String m;
    public Context b;
    public WeakReference<s> c;
    public com.xunmeng.pinduoduo.popup.highlayer.a d;
    private View n;
    private boolean o;
    private final Runnable p = new Runnable() { // from class: com.xunmeng.pinduoduo.search.holder.z.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20323a;

        @Override // java.lang.Runnable
        public void run() {
            s sVar;
            if (com.android.efix.d.c(new Object[0], this, f20323a, false, 22804).f1422a || !com.xunmeng.pinduoduo.util.x.a(z.this.b) || z.this.c == null || (sVar = z.this.c.get()) == null) {
                return;
            }
            z.this.e(sVar.l);
        }
    };
    private final Runnable q = new Runnable() { // from class: com.xunmeng.pinduoduo.search.holder.z.2
        @Override // java.lang.Runnable
        public void run() {
            if (!com.xunmeng.pinduoduo.util.x.a(z.this.b)) {
                return;
            }
            z.this.f();
        }
    };
    private SearchResultEntity r;
    private int s;

    private void t(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f20322a, false, 22815).f1422a) {
            return;
        }
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c04d7, (ViewGroup) null, false);
        this.n = inflate;
        if (inflate != null) {
            inflate.setOnClickListener(this);
        }
    }

    public void e(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f20322a, false, 22809).f1422a || this.r == null || this.b == null || view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (!(parent instanceof FrameLayout)) {
            return;
        }
        this.o = true;
        if (this.n == null) {
            t(this.b);
        }
        if (this.n == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lc", "0");
        if (this.n.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.n.getParent()).removeView(this.n);
        }
        int i = com.xunmeng.pinduoduo.search.d.b.j;
        FrameLayout frameLayout = (FrameLayout) parent;
        int childCount = frameLayout.getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = frameLayout.getChildAt(i2);
            if (childAt != null && childAt.getVisibility() == 0) {
                Object tag = childAt.getTag(R.id.pdd_res_0x7f090292);
                if ((tag instanceof Boolean) && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) tag)) {
                    i += childAt.getHeight();
                    break;
                }
            }
            i2++;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, com.xunmeng.pinduoduo.search.d.b.al);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = i;
        frameLayout.addView(this.n, layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 0);
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f20322a, false, 22812).f1422a) {
            return;
        }
        this.o = false;
        if (this.n == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lk", "0");
        if (this.n.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.n.getParent()).removeView(this.n);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 8);
    }

    public void g(SearchResultEntity searchResultEntity, s sVar, int i) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity, sVar, new Integer(i)}, this, f20322a, false, 22818).f1422a) {
            return;
        }
        this.c = null;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.p);
        f();
        SearchResultEntity.d similarTagInfo = searchResultEntity.getSimilarTagInfo();
        if (similarTagInfo != null && similarTagInfo.a() == 1 && sVar != null) {
            this.r = searchResultEntity;
            this.c = new WeakReference<>(sVar);
            this.s = i;
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("SearchSimilarTagHolder#onClickGoodsDetail", this.p, 7000L);
        }
    }

    public void h() {
        if (com.android.efix.d.c(new Object[0], this, f20322a, false, 22821).f1422a) {
            return;
        }
        if (this.d != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074LP", "0");
            this.d.dismiss();
            this.d = null;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.q);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.p);
    }

    public void i(boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f20322a, false, 22822).f1422a) {
            return;
        }
        if (!z2) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.p);
            f();
            return;
        }
        if (j()) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("SearchSimilarTagHolder#hideTag", this.q, 5000L);
            if (this.r != null) {
                EventTrackSafetyUtils.with(this.b).pageElSn(6199959).appendSafely("goods_id", this.r.getGoods_id()).appendSafely("btn_idx", (Object) Integer.valueOf(this.s)).impr().track();
            }
        }
        if (z) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.p);
    }

    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f20322a, false, 22823);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.popup.highlayer.a aVar = this.d;
        return (aVar == null || aVar.getPopupState() == PopupState.DISMISSED) ? false : true;
    }

    public void l(RecyclerView.ViewHolder viewHolder) {
        WeakReference<s> weakReference;
        s sVar;
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f20322a, false, 22826).f1422a || (weakReference = this.c) == null || (sVar = weakReference.get()) == null || sVar != viewHolder) {
            return;
        }
        f();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Activity d;
        if (com.android.efix.d.c(new Object[]{view}, this, f20322a, false, 22816).f1422a || com.xunmeng.pinduoduo.util.aa.a() || TextUtils.isEmpty(m) || (d = com.xunmeng.pinduoduo.util.x.d(this.b)) == null || this.r == null) {
            return;
        }
        EventTrackSafetyUtils.with(this.b).pageElSn(6199959).appendSafely("goods_id", this.r.getGoods_id()).appendSafely("btn_idx", (Object) Integer.valueOf(this.s)).click().track();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074LG", "0");
        Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(m).buildUpon();
        buildUpon.appendQueryParameter("goods_id", this.r.getGoods_id());
        this.d = com.xunmeng.pinduoduo.popup.j.w().b(buildUpon.toString()).c("SearchSimilarTagHolder").o(500).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.search.holder.z.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20325a;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                if (com.android.efix.d.c(new Object[]{aVar, popupState, popupState2}, this, f20325a, false, 22805).f1422a) {
                    return;
                }
                if (popupState2 == PopupState.IMPRN) {
                    z.this.c = null;
                    z.this.f();
                } else if (popupState2 == PopupState.DISMISSED) {
                    z.this.d = null;
                }
            }
        }).A(d);
    }

    public z(Context context) {
        this.b = context;
        if (TextUtils.isEmpty(m)) {
            m = com.xunmeng.pinduoduo.search.s.p.b();
        }
    }

    public boolean j() {
        return this.o;
    }
}
