package com.xunmeng.pinduoduo.app_default_home.widget;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.TypefaceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.DefaultHomeFragmentDouble;
import com.xunmeng.pinduoduo.app_default_home.entity.CouponInfo;
import com.xunmeng.pinduoduo.app_default_home.util.b;
import com.xunmeng.pinduoduo.app_default_home.util.i;
import com.xunmeng.pinduoduo.app_default_home.widget.CouponInfoTagView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.util.Locale;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CouponInfoTagView extends ConstraintLayout {
    public static com.android.efix.a n;
    private View A;
    private View B;
    private RecyclerView.ViewHolder C;
    private String D;
    private final PDDFragment E;
    private final ImageView w;
    private final TextView x;
    private final CountDownTextView y;
    private JsonObject z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.widget.CouponInfoTagView$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends CountDownListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7273a;
        final /* synthetic */ CouponInfo b;

        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
        public void onFinish() {
            if (d.c(new Object[0], this, f7273a, false, 20604).f1422a) {
                return;
            }
            CouponInfoTagView.this.setVisibility(8);
            CouponInfoTagView.this.y.stopResetInterval();
            if (b.p() && this.b.isValid) {
                this.b.isValid = false;
                if (com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.a.g() && CouponInfoTagView.this.C != null && (CouponInfoTagView.this.E instanceof DefaultHomeFragmentDouble)) {
                    ((DefaultHomeFragmentDouble) CouponInfoTagView.this.E).R(CouponInfoTagView.this.C.getAdapterPosition());
                }
                ThreadPool.getInstance().postDelayTaskWithView(CouponInfoTagView.this, ThreadBiz.Home, "CouponInfoTagView#onFinish", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.widget.a

                    /* renamed from: a  reason: collision with root package name */
                    private final CouponInfoTagView.AnonymousClass1 f7275a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7275a.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7275a = this;
                    }
                }, 500L);
            }
        }

        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
        public void onTick(long j, long j2) {
            if (d.c(new Object[]{new Long(j), new Long(j2)}, this, f7273a, false, 20615).f1422a) {
                return;
            }
            super.onTick(j, j2);
            CouponInfoTagView.this.y.setText(CouponInfoTagView.this.G(this.b.couponTime.a() - p.c(TimeStamp.getRealLocalTime())));
        }

        AnonymousClass1(CouponInfo couponInfo) {
            this.b = couponInfo;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            CouponInfoTagView.this.I();
        }
    }

    private void F() {
        if (!d.c(new Object[0], this, n, false, 20620).f1422a && this.A != null && getVisibility() == 0) {
            l.T(this.A, 8);
            View view = this.B;
            if (view != null) {
                l.T(view, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence G(long j) {
        e c = d.c(new Object[]{new Long(j)}, this, n, false, 20637);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        SpannableString spannableString = new SpannableString(J(j));
        spannableString.setSpan(new TypefaceSpan("monospace"), 0, 2, 17);
        spannableString.setSpan(new TypefaceSpan(FloatingData.BIZ_TYPE_NORMAL), 2, 3, 17);
        spannableString.setSpan(new TypefaceSpan("monospace"), 3, 5, 17);
        spannableString.setSpan(new TypefaceSpan(FloatingData.BIZ_TYPE_NORMAL), 5, 6, 17);
        spannableString.setSpan(new TypefaceSpan("monospace"), 6, 8, 17);
        return spannableString;
    }

    private void H(CouponInfo couponInfo, int i) {
        if (d.c(new Object[]{couponInfo, new Integer(i)}, this, n, false, 20642).f1422a) {
            return;
        }
        TextPaint paint = this.x.getPaint();
        if (((int) paint.measureText(couponInfo.couponText.a() + " ")) + ((int) this.y.getPaint().measureText(G(0L), 0, 8)) + ScreenUtil.dip2px(couponInfo.couponIcon.c() + 1) + 6 > i) {
            this.y.setVisibility(8);
            this.y.stopResetInterval();
            Logger.logW(com.pushsdk.a.d, "\u0005\u000724a", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (d.c(new Object[0], this, n, false, 20643).f1422a) {
            return;
        }
        PDDFragment pDDFragment = this.E;
        if (pDDFragment instanceof DefaultHomeFragmentDouble) {
            ((DefaultHomeFragmentDouble) pDDFragment).Q();
        }
    }

    private String J(long j) {
        e c = d.c(new Object[]{new Long(j)}, this, n, false, 20645);
        if (c.f1422a) {
            return (String) c.b;
        }
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        return h.i(Locale.getDefault(), "%02d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j3 / 60000), Long.valueOf((j3 % 60000) / 1000));
    }

    private boolean K(CouponInfo couponInfo) {
        e c = d.c(new Object[]{couponInfo}, this, n, false, 20654);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (couponInfo.couponIcon == null || couponInfo.couponText == null || couponInfo.couponTime == null || TextUtils.isEmpty(couponInfo.couponIcon.a()) || TextUtils.isEmpty(couponInfo.couponText.a())) {
            return false;
        }
        if (couponInfo.couponTime.a() < p.c(TimeStamp.getRealLocalTime()) + 1000) {
            if (b.p() && couponInfo.isValid) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u000724h", "0");
                couponInfo.isValid = false;
                I();
            }
            return false;
        } else if (b.p() && !couponInfo.isValid) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000724i", "0");
            return false;
        } else if (couponInfo.couponId != 0) {
            return couponInfo.couponTime.a() - 86400000 <= p.c(TimeStamp.getRealLocalTime());
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000724j", "0");
            return false;
        }
    }

    private void setTags(CouponInfo couponInfo) {
        if (d.c(new Object[]{couponInfo}, this, n, false, 20628).f1422a) {
            return;
        }
        GlideUtils.with(this.w.getContext()).load(couponInfo.couponIcon.a()).into(this.w);
        this.w.getLayoutParams().height = ScreenUtil.dip2px(couponInfo.couponIcon.b());
        this.w.getLayoutParams().width = ScreenUtil.dip2px(couponInfo.couponIcon.c());
        l.O(this.x, h.h("%s ", couponInfo.couponText.a()));
        this.x.setTextColor(r.b(couponInfo.couponTime.b(), 14691876));
    }

    private void setTimer(CouponInfo couponInfo) {
        if (d.c(new Object[]{couponInfo}, this, n, false, 20630).f1422a) {
            return;
        }
        this.y.setCountDownListener(new AnonymousClass1(couponInfo));
        this.y.setTextColor(r.b(couponInfo.couponTime.b(), 14691876));
        this.y.setText(G(couponInfo.couponTime.a() - p.c(TimeStamp.getRealLocalTime())));
        this.y.start(couponInfo.couponTime.a(), 1000L);
        this.y.setVisibility(0);
        this.y.bringToFront();
    }

    public void o(CouponInfo couponInfo, int i, View view, View view2, RecyclerView.ViewHolder viewHolder) {
        if (d.c(new Object[]{couponInfo, new Integer(i), view, view2, viewHolder}, this, n, false, 20616).f1422a) {
            return;
        }
        this.A = view;
        this.B = view2;
        this.C = viewHolder;
        p(couponInfo, i);
        F();
    }

    public void p(CouponInfo couponInfo, int i) {
        if (d.c(new Object[]{couponInfo, new Integer(i)}, this, n, false, 20623).f1422a) {
            return;
        }
        if (K(couponInfo)) {
            setTags(couponInfo);
            setTimer(couponInfo);
            H(couponInfo, i);
            setVisibility(0);
            this.z = couponInfo.trackInfo;
            this.D = couponInfo.tagTrackInfo;
            bringToFront();
            View view = this.B;
            if (view != null) {
                view.setBackgroundColor(r.b("#F2FFFFFF", -1));
                return;
            }
            return;
        }
        this.y.stopResetInterval();
        setVisibility(8);
    }

    public void q(Map<String, String> map) {
        if (d.c(new Object[]{map}, this, n, false, 20626).f1422a) {
            return;
        }
        JsonObject jsonObject = this.z;
        if (jsonObject != null) {
            i.g(map, jsonObject);
        }
        String str = this.D;
        if (str != null) {
            l.I(map, "tag_track_info", str);
        }
    }

    public CouponInfoTagView(Context context, PDDFragment pDDFragment) {
        super(context);
        this.A = null;
        this.B = null;
        this.C = null;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c01ba, (ViewGroup) this, true);
        this.w = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090561);
        this.x = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090568);
        this.y = (CountDownTextView) inflate.findViewById(R.id.pdd_res_0x7f09056a);
        this.E = pDDFragment;
    }
}
