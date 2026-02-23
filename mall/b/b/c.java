package com.xunmeng.pinduoduo.mall.b.b;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.support.constraint.ConstraintLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.RoundCornerImageView;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.mall.holder.dh;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends dh {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17391a;
    public final Context b;
    private View f;
    private ImageView g;
    private RoundCornerImageView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;
    private View m;
    private View n;
    private IconSVGView o;
    private final int p;
    private boolean q;

    public static c c(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, onClickListener}, null, f17391a, true, 9027);
        if (c.f1422a) {
            return (c) c.b;
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0336, viewGroup, false), onClickListener);
    }

    private void r(List<String> list, aw.a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17391a, false, 9034).f1422a) {
            return;
        }
        if (l.u(list) < 2) {
            u(list);
        }
        int dip2px = ScreenUtil.dip2px(12.0f);
        int dip2px2 = ScreenUtil.dip2px(13.0f);
        if (this.g != null) {
            GlideUtils.with(this.b).load(aVar.f17577a).decodeDesiredSize(dip2px, dip2px2).fitCenter().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.g);
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = dip2px2;
            }
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(-1);
            this.j.setAlpha(0.8f);
            if (z) {
                ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
                if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) layoutParams2).goneRightMargin = ScreenUtil.dip2px(3.0f);
                }
            }
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setTextColor(-1);
            this.k.setAlpha(0.8f);
            if (z) {
                ViewGroup.LayoutParams layoutParams3 = this.k.getLayoutParams();
                if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) layoutParams3).goneRightMargin = ScreenUtil.dip2px(4.0f);
                }
            }
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setTextColor(-1);
            this.l.setAlpha(0.8f);
            ViewGroup.LayoutParams layoutParams4 = this.l.getLayoutParams();
            if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams4).goneRightMargin = ScreenUtil.dip2px(8.0f);
            }
        }
        View view = this.m;
        if (view != null) {
            view.setBackgroundColor(-1);
            this.m.setAlpha(0.8f);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setBackgroundColor(-1);
            this.n.setAlpha(0.8f);
        }
        IconSVGView iconSVGView = this.o;
        if (iconSVGView != null) {
            iconSVGView.setTextColor(-1);
            this.o.setAlpha(0.6f);
            this.o.setFontSize(ScreenUtil.dip2px(10.0f));
            ViewGroup.LayoutParams layoutParams5 = this.o.getLayoutParams();
            if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = ScreenUtil.dip2px(8.0f);
            }
        }
    }

    private void s(boolean z, aw.a aVar) {
        float f;
        float f2;
        float f3;
        View view;
        TextPaint paint;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, f17391a, false, 9041).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(aVar.c)) {
            sb.append(aVar.c);
        }
        if (!TextUtils.isEmpty(aVar.d)) {
            sb.append(" ");
            sb.append(aVar.d);
        }
        if (z) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setTextColor(-1);
            }
            RoundCornerImageView roundCornerImageView = this.h;
            if (roundCornerImageView != null) {
                roundCornerImageView.setBackgroundResource(R.drawable.pdd_res_0x7f070272);
            }
        } else {
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setTextColor(-6209);
            }
            IconSVGView iconSVGView = this.o;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
            }
        }
        int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(72.0f);
        if (z) {
            displayWidth -= ScreenUtil.dip2px(12.0f);
        }
        float b = ak.b(this.i, sb.toString());
        TextView textView3 = this.j;
        if (textView3 != null) {
            f = ak.a(textView3) + ScreenUtil.dip2px(8.0f);
        } else {
            f = 0.0f;
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            f2 = ak.a(textView4) + ScreenUtil.dip2px(8.0f);
        } else {
            f2 = 0.0f;
        }
        TextView textView5 = this.l;
        if (textView5 != null) {
            f3 = ak.a(textView5) + ScreenUtil.dip2px(8.0f);
        } else {
            f3 = 0.0f;
        }
        float dip2px = ((((displayWidth - b) - f) - f2) - f3) - ScreenUtil.dip2px(10.0f);
        if (dip2px < 0.0f) {
            this.l.setVisibility(8);
            View view2 = this.n;
            if (view2 != null) {
                l.T(view2, 8);
            }
            float f4 = dip2px + f3;
            if (f4 < 0.0f) {
                this.k.setVisibility(8);
                View view3 = this.m;
                if (view3 != null) {
                    l.T(view3, 8);
                }
                float f5 = f4 + f2;
                if (f5 < 0.0f) {
                    this.j.setVisibility(8);
                    if (f5 + f < (-ScreenUtil.dip2px(10.0f))) {
                        sb = new StringBuilder();
                        if (!TextUtils.isEmpty(aVar.c)) {
                            sb.append(aVar.c);
                            l.O(this.i, sb);
                            this.i.setMaxWidth(displayWidth);
                        }
                    }
                }
            }
        }
        TextView textView6 = this.i;
        if (textView6 != null && (paint = textView6.getPaint()) != null && !z) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, (int) paint.measureText(sb.toString(), 0, sb.length()), 0.0f, -3355, -6209, Shader.TileMode.CLAMP));
        }
        if (z && this.j != null && (view = this.m) != null && view.getVisibility() != 0) {
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).goneRightMargin = ScreenUtil.dip2px(3.0f);
            }
        }
    }

    private void t(aw.a aVar, boolean z) {
        View view;
        List<String> list;
        if (!com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17391a, false, 9050).f1422a && aVar != null && (view = this.f) != null && this.i != null && this.b != null) {
            l.T(view, 0);
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(aVar.c)) {
                sb.append(aVar.c);
            }
            if (!TextUtils.isEmpty(aVar.d)) {
                sb.append(" ");
                sb.append(aVar.d);
            }
            l.O(this.i, sb);
            int dip2px = ScreenUtil.dip2px(16.0f);
            int dip2px2 = ScreenUtil.dip2px(16.0f);
            if (this.g != null) {
                GlideUtils.with(this.b).load(aVar.f17577a).decodeDesiredSize(dip2px, dip2px2).fitCenter().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.g);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.g.getLayoutParams();
                layoutParams.height = dip2px2;
                layoutParams.width = dip2px;
                this.g.setLayoutParams(layoutParams);
            }
            RoundCornerImageView roundCornerImageView = this.h;
            if (roundCornerImageView != null) {
                if (!z) {
                    GlideUtils.with(this.b).load(aVar.b).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).fitXY().transform(new RoundedCornersTransformation(this.b, ScreenUtil.dip2px(4.0f), 0)).into(this.h);
                } else {
                    roundCornerImageView.setImageDrawable(this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f070272));
                }
            }
            if (!this.q) {
                this.q = true;
                NewEventTrackerUtils.with(this.b).pageElSn(8797742).impr().track();
            }
            if (this.j != null && this.k != null && this.l != null && this.m != null && this.n != null && this.o != null && (list = aVar.e) != null && l.u(list) >= 2) {
                if (l.u(list) >= 3) {
                    l.O(this.j, (CharSequence) l.y(list, 0));
                    l.O(this.k, (CharSequence) l.y(list, 1));
                    l.O(this.l, (CharSequence) l.y(list, 2));
                    if (ScreenUtil.getDisplayWidth(this.b) - (e.c(this.i, true) + ScreenUtil.dip2px(121.0f)) > e.c(this.j, true) + e.c(this.k, true) + e.c(this.l, true)) {
                        l.T(this.n, 0);
                        this.l.setVisibility(0);
                    } else {
                        l.T(this.n, 8);
                        this.l.setVisibility(8);
                    }
                } else {
                    l.O(this.j, (CharSequence) l.y(list, 0));
                    l.O(this.k, (CharSequence) l.y(list, 1));
                    l.T(this.n, 8);
                    this.l.setVisibility(8);
                }
                if (z) {
                    this.i.setTextColor(-1);
                    this.j.setTextColor(-1);
                    this.j.setAlpha(0.8f);
                    this.k.setTextColor(-1);
                    this.k.setAlpha(0.8f);
                    this.l.setTextColor(-1);
                    this.l.setAlpha(0.8f);
                    this.m.setBackgroundColor(-1);
                    this.m.setAlpha(0.8f);
                    this.n.setBackgroundColor(-1);
                    this.n.setAlpha(0.8f);
                    this.o.setTextColor(-1);
                    this.o.setAlpha(0.6f);
                }
            }
        }
    }

    private void u(List<String> list) {
        String str;
        if (com.android.efix.d.c(new Object[]{list}, this, f17391a, false, 9055).f1422a) {
            return;
        }
        if (l.u(list) == 1) {
            if (this.j != null && (str = (String) l.y(list, 0)) != null) {
                l.O(this.j, str);
            }
        } else {
            TextView textView = this.j;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        View view = this.n;
        if (view != null) {
            l.T(view, 8);
        }
        View view2 = this.m;
        if (view2 != null) {
            l.T(view2, 8);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }

    public void e(aw.a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17391a, false, 9031).f1422a || aVar == null) {
            return;
        }
        t(aVar, z);
        List<String> list = aVar.e;
        if (list == null) {
            list = Collections.emptyList();
        }
        r(list, aVar, z);
        s(z, aVar);
    }

    public c(View view, final View.OnClickListener onClickListener) {
        super(view);
        this.p = ActivityBannerInfo.CHANNEL_DOUBLE_FLIP;
        this.q = false;
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.b.b.c.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17392a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f17392a, false, 9010).f1422a) {
                    return;
                }
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view2);
                }
                if (c.this.b != null) {
                    NewEventTrackerUtils.with(c.this.b).pageElSn(8797742).click().track();
                }
            }
        });
        this.b = view.getContext();
        this.f = view.findViewById(R.id.pdd_res_0x7f090f60);
        this.h = (RoundCornerImageView) view.findViewById(R.id.pdd_res_0x7f090f5f);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090f61);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f090f62);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f090f63);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f090f64);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f090f65);
        this.m = view.findViewById(R.id.pdd_res_0x7f0905dc);
        this.n = view.findViewById(R.id.pdd_res_0x7f0905dd);
        this.o = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090f5e);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
    }
}
