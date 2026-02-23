package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public CountDownWithBlackHolder f16276a;
    public TextView b;
    public View c;
    public a d;
    public int f;
    private ViewStub m;
    private View n;
    private ImageView o;
    private TextView p;
    private TextView q;
    private View r;
    private View s;
    private int t;
    private final int k = 750;
    private final int l = 1334;
    public final int e = -ScreenUtil.dip2px(48.0f);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void z(int i, int i2);
    }

    public boolean h(final GoodsEntity.BannerExtra bannerExtra) {
        if (bannerExtra != null && !TextUtils.isEmpty(bannerExtra.getUrlV2())) {
            if (this.n == null) {
                View inflate = this.m.inflate();
                this.n = inflate;
                this.o = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b5a);
                this.b = (TextView) this.n.findViewById(R.id.tv_title);
                CountDownWithBlackHolder countDownWithBlackHolder = (CountDownWithBlackHolder) this.n.findViewById(R.id.pdd_res_0x7f09031a);
                this.f16276a = countDownWithBlackHolder;
                this.p = (TextView) countDownWithBlackHolder.findViewById(R.id.pdd_res_0x7f0918fa);
                this.q = (TextView) this.f16276a.findViewById(R.id.pdd_res_0x7f0919b3);
                this.c = this.n.findViewById(R.id.pdd_res_0x7f0900de);
                this.r = this.n.findViewById(R.id.pdd_res_0x7f09157f);
                this.s = this.n.findViewById(R.id.pdd_res_0x7f091580);
            }
            final Context context = this.n.getContext();
            if (com.xunmeng.pinduoduo.goods.util.b.a.b(context)) {
                this.t = com.xunmeng.pinduoduo.goods.util.b.a.c(context);
            } else {
                this.t = ScreenUtil.getDisplayWidth(context);
            }
            float f = (this.t * 1.0f) / 750.0f;
            if (bannerExtra.getUrlV2H() > 0 && bannerExtra.getUrlV2W() > 0) {
                this.f = (int) (this.t / ((bannerExtra.getUrlV2W() * 1.0f) / bannerExtra.getUrlV2H()));
                if (this.c.getLayoutParams() != null) {
                    this.c.getLayoutParams().height = this.f;
                }
                a aVar = this.d;
                if (aVar != null) {
                    aVar.z(-this.f, bannerExtra.getType());
                }
                if (com.xunmeng.pinduoduo.goods.a.c.b()) {
                    com.xunmeng.pinduoduo.goods.util.ay.k(this.o, this.t, this.f);
                }
            }
            String urlV2 = bannerExtra.getUrlV2();
            float uIMargin = bannerExtra.getUIMargin(1, (byte) 0) * f;
            float uIMargin2 = bannerExtra.getUIMargin(1, (byte) 1) * f;
            ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = (int) uIMargin;
                marginLayoutParams.topMargin = (int) uIMargin2;
            }
            int uIMargin3 = (int) (bannerExtra.getUIMargin(0, (byte) 0) * f);
            int uIMargin4 = (int) (bannerExtra.getUIMargin(0, (byte) 1) * f);
            ViewGroup.LayoutParams layoutParams2 = this.s.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.leftMargin = uIMargin3;
                marginLayoutParams2.topMargin = uIMargin4;
            }
            this.f16276a.c();
            GlideUtils.Listener listener = new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.widget.b.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    if (!com.xunmeng.pinduoduo.util.a.c(b.this.f16276a.getContext())) {
                        if (bannerExtra.getFestivalEndTime() > 0) {
                            int a2 = com.xunmeng.pinduoduo.app_base_ui.helper.b.a(context, bannerExtra.getCountDownBackgroundColor(), R.color.pdd_res_0x7f0602e1);
                            int a3 = com.xunmeng.pinduoduo.app_base_ui.helper.b.a(context, bannerExtra.getCountDownTitleColor(), R.color.pdd_res_0x7f0602e2);
                            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b.this.f16276a.getTimeViewList());
                            while (V.hasNext()) {
                                TextView textView = (TextView) V.next();
                                if (textView instanceof BorderTextView) {
                                    textView.setBackgroundColor(a2);
                                }
                            }
                            b.this.b.setTextColor(a3);
                            b.this.f16276a.setVisibility(0);
                            b.this.f16276a.a(bannerExtra.getFestivalEndTime());
                            com.xunmeng.pinduoduo.aop_defensor.l.O(b.this.b, bannerExtra.getCountDownTitle());
                        } else {
                            b.this.f16276a.setVisibility(8);
                        }
                    }
                    if (bannerExtra.getUrlV2H() <= 0) {
                        int i = b.this.e;
                        if (obj instanceof Drawable) {
                            i = -((Drawable) obj).getIntrinsicHeight();
                            b.this.c.getLayoutParams().height = Math.abs(i);
                        }
                        if (b.this.d != null) {
                            b.this.d.z(i, bannerExtra.getType());
                        }
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            };
            if (!TextUtils.isEmpty(urlV2) && urlV2 != null) {
                GlideUtils.with(context).load(urlV2).decodeDesiredSize(this.t, this.f).listener(listener).into(this.o);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 0);
            return true;
        }
        i();
        return false;
    }

    public void i() {
        View view = this.n;
        if (view == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        this.f16276a.c();
    }

    public void j(boolean z) {
        int i;
        View view = this.n;
        if (view == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
    }

    public void g(View view) {
        this.m = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e67);
    }
}
