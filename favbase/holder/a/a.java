package com.xunmeng.pinduoduo.favbase.holder.a;

import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.fastjs.utils.b;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.f;
import com.xunmeng.pinduoduo.favbase.entity.g;
import com.xunmeng.pinduoduo.favbase.n.k;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ak;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final FrameLayout f15084a;
    public final TextView b;
    private final ImageView f;
    private CountDownTimer g;
    private final View h;
    private final int i;

    private boolean l(List<f> list) {
        int dip2px;
        float f;
        float b;
        TextView textView = new TextView(this.h.getContext());
        Iterator V = l.V(list);
        int i = 0;
        while (V.hasNext()) {
            f fVar = (f) V.next();
            int i2 = fVar.f15062a;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            textView.setTextSize(1, fVar.i);
                            long d = k.d(fVar);
                            if (d >= 0) {
                                String c = k.c(d - p.c(TimeStamp.getRealLocalTime()));
                                textView.setTextSize(1, fVar.i);
                                i = (int) (i + ak.b(textView, c));
                                if (fVar.o != null && !TextUtils.isEmpty(fVar.o.f15063a)) {
                                    textView.setTextSize(1, fVar.o.c);
                                    i = (int) (i + ak.b(textView, fVar.o.f15063a));
                                }
                                if (fVar.p != null && !TextUtils.isEmpty(fVar.p.f15063a)) {
                                    textView.setTextSize(1, fVar.p.c);
                                    f = i;
                                    b = ak.b(textView, fVar.p.f15063a);
                                    i = (int) (f + b);
                                }
                            }
                        }
                    } else if (!TextUtils.isEmpty(fVar.n)) {
                        dip2px = ScreenUtil.dip2px(fVar.d);
                    }
                } else {
                    dip2px = ScreenUtil.dip2px(fVar.d);
                }
                i += dip2px;
            } else if (!TextUtils.isEmpty(fVar.f)) {
                textView.setTextSize(1, fVar.i);
                f = i;
                b = ak.b(textView, fVar.f);
                i = (int) (f + b);
            }
        }
        if (i >= this.i) {
            return false;
        }
        return true;
    }

    public void c(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        FrameLayout frameLayout = this.f15084a;
        if (frameLayout != null && this.f != null && this.b != null) {
            frameLayout.setVisibility(8);
            g gVar = fVar.K;
            if (gVar == null) {
                return;
            }
            List<f> b = gVar.b();
            if (b.a(b)) {
                return;
            }
            if (!j(b)) {
                w.j();
                return;
            }
            this.f15084a.setVisibility(0);
            GlideUtils.with(this.f.getContext()).load(gVar.f15064a).into(this.f);
            l.O(this.b, k.b(b, this.b, true, fVar.an()));
            m(favGoodsNew, b, fVar);
        }
    }

    public boolean d() {
        FrameLayout frameLayout = this.f15084a;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void e() {
        CountDownTimer countDownTimer = this.g;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public a(View view, int i) {
        this.h = view;
        this.i = i;
        this.f15084a = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a5);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f09176c);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f09176d);
    }

    private boolean j(List<f> list) {
        if (!l(list)) {
            k(list);
        }
        return l(list);
    }

    private void k(List<f> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (((f) V.next()).f15062a == 4) {
                V.remove();
                return;
            }
        }
    }

    private void m(FavGoodsNew favGoodsNew, final List<f> list, final com.xunmeng.pinduoduo.favbase.model.f fVar) {
        if (!o(list)) {
            return;
        }
        long n = n(list);
        if (n < 0) {
            return;
        }
        e();
        CountDownTimer countDownTimer = new CountDownTimer(n, 1000L) { // from class: com.xunmeng.pinduoduo.favbase.holder.a.a.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (a.this.f15084a != null) {
                    a.this.f15084a.setVisibility(8);
                    fVar.K = null;
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                if (a.this.b == null) {
                    return;
                }
                l.O(a.this.b, k.b(list, a.this.b, true, fVar.an()));
            }
        };
        this.g = countDownTimer;
        countDownTimer.start();
    }

    private long n(List<f> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            f fVar = (f) V.next();
            if (fVar.f15062a == 4) {
                long d = k.d(fVar);
                if (d < 0) {
                    return -1L;
                }
                return d - p.c(TimeStamp.getRealLocalTime());
            }
        }
        return -1L;
    }

    private boolean o(List<f> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (((f) V.next()).f15062a == 4) {
                return true;
            }
        }
        return false;
    }
}
