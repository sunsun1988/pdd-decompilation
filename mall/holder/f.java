package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.MarqueeTextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallBrandAuthInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.widget.MallMarqueeTextView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends dh {
    private static final int A;
    private static final int B;
    private static final int C;
    private static final int D;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17732a;
    private static final int r = ScreenUtil.dip2px(0.5f);
    private static final int s = ScreenUtil.dip2px(2.0f);
    private static final int t = ScreenUtil.dip2px(4.0f);
    private static final int u;
    private static final int v;
    private static final int w;
    private static final int x;
    private static final int y;
    private static final int z;
    private View E;
    private ImageView F;
    private LinearLayout G;
    private LinearLayout H;
    private RoundedImageView I;
    private LinearLayout J;
    private TextView K;
    private ImageView L;
    private IconView M;
    private LinearLayout N;
    private ImageView O;
    private TextView P;
    private LinearLayout Q;
    private ImageView R;
    private TextView S;
    private View T;
    private LinearLayout U;
    private final com.xunmeng.pinduoduo.mall.b.c.a V;
    private Context W;
    private CustomMallInfo X;
    private final Map<String, GradientDrawable> Y;
    private boolean Z;
    private boolean aa;
    private long ab;
    private int ac;
    private String ad;
    private boolean ae;
    private View.OnClickListener af;
    private View.OnClickListener ag;
    private final ICommonCallBack ah;
    public View b;
    public MallCombinationInfo c;
    public int e;
    public boolean f;
    public com.xunmeng.pinduoduo.mall.a.f g;

    private void ai(int i, String str, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, new Integer(i2)}, this, f17732a, false, 9569).f1422a || str == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        float f = i2;
        this.K.setTextSize(1, f);
        if (com.xunmeng.pinduoduo.mall.c.s.aH()) {
            TextView textView = this.K;
            if (textView instanceof MarqueeTextView) {
                ((MarqueeTextView) textView).r();
            }
            this.K.setTextSize(1, f);
            com.xunmeng.pinduoduo.mall.c.o.h(this.K, str);
            this.K.setMaxWidth(i);
        } else {
            TextView textView2 = this.K;
            if (textView2 instanceof MarqueeTextView) {
                ((MarqueeTextView) textView2).q();
            }
            TextPaint paint = this.K.getPaint();
            while (true) {
                if (i2 <= 17) {
                    break;
                } else if (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str) < i) {
                    com.xunmeng.pinduoduo.mall.c.o.h(this.K, str);
                    break;
                } else {
                    i2--;
                    this.K.setTextSize(1, i2);
                    paint = this.K.getPaint();
                }
            }
            if (i2 == 17) {
                this.K.setTextSize(1, i2);
                TextView textView3 = this.K;
                com.xunmeng.pinduoduo.mall.c.o.h(textView3, TextUtils.ellipsize(str, textView3.getPaint(), i, TextUtils.TruncateAt.END).toString());
            }
        }
        TextView textView4 = this.K;
        if (textView4 != null && textView4.getPaint() != null) {
            if (this.K.getPaint().measureText(str) > i) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mallname_overlength", "1");
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mallname_overlength", "0");
            }
            NewEventTrackerUtils.with(this.W).append(hashMap).pageElSn(8210267).impr().track();
        }
    }

    private void ak() {
        if (com.android.efix.d.c(new Object[0], this, f17732a, false, 9581).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.ab < 800) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073UF", "0");
            return;
        }
        this.ab = currentTimeMillis;
        if (!com.aimi.android.common.auth.b.K()) {
            CustomMallInfo customMallInfo = this.X;
            if (customMallInfo != null) {
                com.xunmeng.pinduoduo.mall.c.ai.a(customMallInfo.mall_id, this.W);
                return;
            }
            return;
        }
        k();
    }

    private void al(boolean z2) {
        int i;
        int color;
        int i2 = 1;
        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9587).f1422a) {
            return;
        }
        TextView textView = this.K;
        Resources resources = this.W.getResources();
        if (z2) {
            i = R.color.pdd_res_0x7f06016a;
        } else {
            i = R.color.pdd_res_0x7f060361;
        }
        textView.setTextColor(resources.getColor(i));
        IconView iconView = this.M;
        if (z2) {
            color = com.xunmeng.pinduoduo.mall.c.ac.b("#B3FFFFFF");
        } else {
            color = this.W.getResources().getColor(R.color.pdd_res_0x7f06017a);
        }
        iconView.setTextColor(color);
        this.V.g(z2);
        if (z2) {
            i2 = 2;
        } else if (this.f) {
            i2 = 3;
        }
        int i3 = i2;
        am(i3, this.N, this.P, this.O, true);
        am(i3, this.Q, this.S, this.R, false);
    }

    private void am(final int i, final LinearLayout linearLayout, final TextView textView, final ImageView imageView, final boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), linearLayout, textView, imageView, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9590).f1422a) {
            return;
        }
        an(i, false, linearLayout, textView, imageView, z2);
        linearLayout.setOnTouchListener(new View.OnTouchListener(this, i, linearLayout, textView, imageView, z2) { // from class: com.xunmeng.pinduoduo.mall.holder.j

            /* renamed from: a  reason: collision with root package name */
            private final f f17737a;
            private final int b;
            private final LinearLayout c;
            private final TextView d;
            private final ImageView e;
            private final boolean f;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f17737a.n(this.b, this.c, this.d, this.e, this.f, view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17737a = this;
                this.b = i;
                this.c = linearLayout;
                this.d = textView;
                this.e = imageView;
                this.f = z2;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
        if (r8 != 3) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void an(int r8, boolean r9, android.widget.LinearLayout r10, android.widget.TextView r11, android.widget.ImageView r12, boolean r13) {
        /*
            r7 = this;
            r0 = 6
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r8)
            r2 = 0
            r0[r2] = r1
            java.lang.Byte r1 = new java.lang.Byte
            r1.<init>(r9)
            r3 = 1
            r0[r3] = r1
            r1 = 2
            r0[r1] = r10
            r4 = 3
            r0[r4] = r11
            r5 = 4
            r0[r5] = r12
            java.lang.Byte r5 = new java.lang.Byte
            r5.<init>(r13)
            r6 = 5
            r0[r6] = r5
            com.android.efix.a r5 = com.xunmeng.pinduoduo.mall.holder.f.f17732a
            r6 = 9591(0x2577, float:1.344E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r7, r5, r2, r6)
            boolean r0 = r0.f1422a
            if (r0 == 0) goto L31
            return
        L31:
            r0 = 0
            if (r8 == r3) goto L6f
            if (r8 == r1) goto L3a
            if (r8 == r4) goto L6f
            goto La3
        L3a:
            if (r9 == 0) goto L3f
            java.lang.String r0 = "#99FFFFFF"
            goto L41
        L3f:
            java.lang.String r0 = "#FFFFFF"
        L41:
            int r2 = com.xunmeng.pinduoduo.mall.c.ac.b(r0)
            if (r13 == 0) goto L5b
            android.content.Context r0 = r7.W
            android.content.res.Resources r0 = r0.getResources()
            if (r9 == 0) goto L53
            r1 = 2131165843(0x7f070293, float:1.7945915E38)
            goto L56
        L53:
            r1 = 2131165842(0x7f070292, float:1.7945913E38)
        L56:
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            goto La3
        L5b:
            android.content.Context r0 = r7.W
            android.content.res.Resources r0 = r0.getResources()
            if (r9 == 0) goto L67
            r1 = 2131165839(0x7f07028f, float:1.7945906E38)
            goto L6a
        L67:
            r1 = 2131165838(0x7f07028e, float:1.7945904E38)
        L6a:
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            goto La3
        L6f:
            if (r9 == 0) goto L74
            java.lang.String r0 = "#C51E41"
            goto L76
        L74:
            java.lang.String r0 = "#E02E24"
        L76:
            int r2 = com.xunmeng.pinduoduo.mall.c.ac.b(r0)
            if (r13 == 0) goto L90
            android.content.Context r0 = r7.W
            android.content.res.Resources r0 = r0.getResources()
            if (r9 == 0) goto L88
            r1 = 2131165844(0x7f070294, float:1.7945917E38)
            goto L8b
        L88:
            r1 = 2131165841(0x7f070291, float:1.794591E38)
        L8b:
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            goto La3
        L90:
            android.content.Context r0 = r7.W
            android.content.res.Resources r0 = r0.getResources()
            if (r9 == 0) goto L9c
            r1 = 2131165840(0x7f070290, float:1.7945908E38)
            goto L9f
        L9c:
            r1 = 2131165837(0x7f07028d, float:1.7945902E38)
        L9f:
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
        La3:
            r11.setTextColor(r2)
            if (r12 == 0) goto Lad
            if (r0 == 0) goto Lad
            r12.setImageDrawable(r0)
        Lad:
            android.graphics.drawable.GradientDrawable r8 = r7.ao(r8, r9, r13)
            r10.setBackgroundDrawable(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.holder.f.an(int, boolean, android.widget.LinearLayout, android.widget.TextView, android.widget.ImageView, boolean):void");
    }

    private GradientDrawable ao(int i, boolean z2, boolean z3) {
        String str;
        int i2;
        String str2;
        int i3 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9594);
        if (c.f1422a) {
            return (GradientDrawable) c.b;
        }
        StringBuilder sb = new StringBuilder();
        if (z3) {
            str = "custom";
        } else {
            str = "attention";
        }
        sb.append(str);
        sb.append(i);
        GradientDrawable gradientDrawable = (GradientDrawable) com.xunmeng.pinduoduo.aop_defensor.l.h(this.Y, sb.toString());
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(t);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.Y, sb.toString(), gradientDrawable);
        }
        String str3 = "#C51E41";
        if (i != 1) {
            int i4 = R.color.pdd_res_0x7f06016d;
            if (i != 2) {
                if (i == 3) {
                    int i5 = r;
                    if (!z2) {
                        str3 = "#E02E24";
                    }
                    gradientDrawable.setStroke(i5, com.xunmeng.pinduoduo.mall.c.ac.b(str3));
                    if (z2) {
                        i3 = this.W.getResources().getColor(R.color.pdd_res_0x7f06016d);
                    }
                    gradientDrawable.setColor(i3);
                }
            } else {
                int i6 = r;
                if (z2) {
                    str2 = "#99FFFFFF";
                } else {
                    str2 = "#FFFFFF";
                }
                gradientDrawable.setStroke(i6, com.xunmeng.pinduoduo.mall.c.ac.b(str2));
                Resources resources = this.W.getResources();
                if (!z2) {
                    i4 = R.color.pdd_res_0x7f06016c;
                }
                gradientDrawable.setColor(resources.getColor(i4));
            }
        } else {
            int i7 = r;
            if (!z2) {
                str3 = "#E02E24";
            }
            gradientDrawable.setStroke(i7, com.xunmeng.pinduoduo.mall.c.ac.b(str3));
            if (z2) {
                i2 = this.W.getResources().getColor(R.color.pdd_res_0x7f060170);
            } else {
                i2 = -1;
            }
            gradientDrawable.setColor(i2);
        }
        return gradientDrawable;
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9586).f1422a) {
            return;
        }
        this.ae = z2;
        al(z2);
        this.V.d(z2);
    }

    public void i(boolean z2) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9572).f1422a) {
            return;
        }
        this.Z = z2;
        TextView textView = this.S;
        if (z2) {
            i = R.string.app_mall_has_attention;
        } else {
            i = R.string.app_mall_to_attention;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i));
        ImageView imageView = this.R;
        if (z2) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i2);
    }

    public void j(String str, MallDecorationResponse.FavoriteInfo favoriteInfo) {
        if (com.android.efix.d.c(new Object[]{str, favoriteInfo}, this, f17732a, false, 9575).f1422a) {
            return;
        }
        this.ac = 0;
        this.V.f(str, favoriteInfo, 0);
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f17732a, false, 9583).f1422a) {
            return;
        }
        if (this.aa) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073UG", "0");
            return;
        }
        this.aa = true;
        com.xunmeng.pinduoduo.mall.a.f fVar = this.g;
        if (fVar != null) {
            fVar.j(!this.Z, this.ah, false, "99796", "100101", 0);
        }
    }

    public void l(int i, boolean z2) {
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9597).f1422a) {
            return;
        }
        int e = this.e - com.xunmeng.pinduoduo.mall.c.ae.e(this.itemView.getContext(), R.dimen.pdd_res_0x7f08010f);
        int i3 = e / 2;
        int i4 = (e * 3) / 4;
        float f = 0.0f;
        if (e > 0 && i > i3) {
            f = i > i4 ? 1.0f : (i - i3) / (i4 - i3);
        }
        this.b.setAlpha(f);
        View view = this.b;
        if (z2) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
    }

    public void m(boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17732a, false, 9598).f1422a) {
            return;
        }
        if (z2) {
            com.xunmeng.pinduoduo.mall.c.o.a(this.O, 8);
            com.xunmeng.pinduoduo.mall.c.o.h(this.P, ImString.get(R.string.app_mall_custom_is_online));
            return;
        }
        com.xunmeng.pinduoduo.mall.c.o.a(this.O, 0);
        com.xunmeng.pinduoduo.mall.c.o.h(this.P, ImString.get(R.string.app_mall_custom_not_is_online));
    }

    static {
        int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(26.0f);
        u = displayWidth;
        v = displayWidth - ScreenUtil.dip2px(60.0f);
        int displayWidth2 = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(24.0f);
        w = displayWidth2;
        x = displayWidth2 - ScreenUtil.dip2px(52.0f);
        y = ScreenUtil.dip2px(4.0f);
        z = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(219.0f);
        A = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(175.0f);
        B = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(165.0f);
        C = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(165.0f);
        D = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(105.0f);
    }

    private void aj() {
        if (com.android.efix.d.c(new Object[0], this, f17732a, false, 9578).f1422a || this.X == null) {
            return;
        }
        try {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "95836");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
            EventTrackSafetyUtils.trackEvent(this.W, (IEvent) null, hashMap);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "mall");
            jSONObject.put("mall_avatar", this.X.logo);
            jSONObject.put("mall_id", this.X.mall_id);
            jSONObject.put("mall_name", this.X.mall_name);
            String jSONObject2 = new JSONObject().put("chat", jSONObject).toString();
            ForwardProps forwardProps = new ForwardProps(PageUrlJoint.chat("chat", this.X.mall_id));
            forwardProps.setType("chat");
            forwardProps.setProps(jSONObject2);
            com.xunmeng.pinduoduo.api_login.b.a.a().b().j(this.W, forwardProps, hashMap);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void h(MallCombinationInfo mallCombinationInfo, CustomMallInfo customMallInfo, boolean z2, boolean z3, int i, MallBrandAuthInfo mallBrandAuthInfo, List<com.xunmeng.pinduoduo.mall.entity.ax> list, List<com.xunmeng.pinduoduo.mall.entity.ax> list2, int i2) {
        int i3;
        boolean z4;
        int i4;
        RoundedImageView roundedImageView;
        ViewGroup.LayoutParams layoutParams;
        String str;
        int dip2px;
        if (com.android.efix.d.c(new Object[]{mallCombinationInfo, customMallInfo, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Integer(i), mallBrandAuthInfo, list, list2, new Integer(i2)}, this, f17732a, false, 9567).f1422a) {
            return;
        }
        if (customMallInfo == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Un", "0");
            return;
        }
        this.X = customMallInfo;
        this.f = z3;
        this.Z = z2;
        this.c = mallCombinationInfo;
        if (com.xunmeng.pinduoduo.mall.c.s.ag()) {
            if (mallCombinationInfo != null) {
                MallCombinationInfo.c mallBasicInfo = mallCombinationInfo.getMallBasicInfo();
                if ((mallBasicInfo != null && Boolean.FALSE.equals(mallBasicInfo.c)) || MallCombinationInfo.isNewHeadStyle(this.c)) {
                    this.M.setVisibility(8);
                } else {
                    this.M.setVisibility(0);
                }
            } else {
                this.M.setVisibility(0);
            }
        }
        if (mallBrandAuthInfo != null && mallBrandAuthInfo.showLogo) {
            if (!com.xunmeng.pinduoduo.mall.c.s.ag()) {
                this.M.setVisibility(0);
            }
            if (MallCombinationInfo.isNewHeadStyle(this.c)) {
                i3 = B;
            } else {
                i3 = A;
            }
            int i5 = -1;
            if (mallBrandAuthInfo.logoList != null && !mallBrandAuthInfo.logoList.isEmpty()) {
                MallBrandAuthInfo.LogoInfo logoInfo = (MallBrandAuthInfo.LogoInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(mallBrandAuthInfo.logoList, 0);
                if (logoInfo != null && !TextUtils.isEmpty(logoInfo.logoUrl) && logoInfo.logoHeight > 0 && logoInfo.logoWidth > 0) {
                    str = logoInfo.logoUrl;
                    i5 = logoInfo.logoWidth;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    GlideUtils.with(this.W).load(str).build().into(this.L);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.L, 0);
                    if (i5 > 90) {
                        i3 = z;
                        if (MallCombinationInfo.isNewHeadStyle(this.c)) {
                            dip2px = ScreenUtil.dip2px(10.0f);
                            i3 += dip2px;
                        }
                    } else {
                        i3 = ScreenUtil.dip2px(12.0f) + z;
                        if (MallCombinationInfo.isNewHeadStyle(this.c)) {
                            dip2px = ScreenUtil.dip2px(10.0f);
                            i3 += dip2px;
                        }
                    }
                }
            }
        } else {
            i3 = B;
        }
        if (i == 1) {
            View view = this.T;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            this.U.setVisibility(0);
            z4 = true;
        } else if (i == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
            ImageView imageView = this.F;
            if (imageView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                GlideUtils.with(this.W).load("https://funimg.pddpic.com/0f6bb9ee-7bcc-4c7f-82c1-6f16f7f4c30d.png").diskCacheStrategy(DiskCacheStrategy.ALL).into(this.F);
            }
            this.G.setVisibility(8);
            com.xunmeng.pinduoduo.mall.a.f fVar = this.g;
            if (fVar != null) {
                fVar.i(false);
                return;
            }
            return;
        } else {
            z4 = false;
        }
        if (!TextUtils.isEmpty(customMallInfo.logo)) {
            if (MallCombinationInfo.isNewHeadStyle(this.c) && (roundedImageView = this.I) != null && (layoutParams = roundedImageView.getLayoutParams()) != null) {
                layoutParams.width = ScreenUtil.dip2px(50.0f);
                layoutParams.height = ScreenUtil.dip2px(50.0f);
            }
            if (this.I != null) {
                GlideUtils.with(this.W).load(customMallInfo.logo).build().into(this.I);
            }
        } else {
            com.xunmeng.pinduoduo.mall.c.o.a(this.I, 8);
            LinearLayout linearLayout = this.J;
            if (linearLayout != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams2.leftMargin = ScreenUtil.dip2px(0.0f);
                this.J.setLayoutParams(layoutParams2);
            }
            i3 += ScreenUtil.dip2px(60.0f);
        }
        if (!TextUtils.isEmpty(customMallInfo.mall_name)) {
            if (MallCombinationInfo.isNewHeadStyle(this.c)) {
                ai(i3, customMallInfo.mall_name, 16);
                TextView textView = this.K;
                if (textView instanceof MallMarqueeTextView) {
                    ((MallMarqueeTextView) textView).t();
                }
            } else {
                ai(i3, customMallInfo.mall_name, 20);
            }
        }
        this.N.setOnClickListener(this.af);
        this.Q.setOnClickListener(this.ag);
        this.V.p(mallCombinationInfo, false);
        this.V.e(mallCombinationInfo, this.ac);
        i(z2);
        NewEventTrackerUtils.with(this.W).pageElSn(99796).append("is_like", z2).impr().track();
        this.V.c(list, list2, this.ae);
        if (!z4) {
            if (this.ae) {
                al(true);
                this.V.d(this.ae);
            } else {
                if (this.f) {
                    i4 = 3;
                } else {
                    i4 = 1;
                }
                int i6 = i4;
                am(i6, this.N, this.P, this.O, true);
                am(i6, this.Q, this.S, this.R, false);
            }
        }
        this.K.getPaint().setFakeBoldText(true);
        if (z3 || i2 == 1) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.G.getLayoutParams();
            layoutParams3.bottomMargin = ScreenUtil.dip2px(2.0f);
            this.G.setLayoutParams(layoutParams3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(int i, Object obj) {
        int i2;
        Object obj2;
        if (i == 0) {
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99796);
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "header");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "like_btn");
            String str = "1";
            if (!this.Z) {
                obj2 = "0";
            } else {
                obj2 = "1";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "is_cancel", obj2);
            if (com.xunmeng.pinduoduo.mall.c.s.aN()) {
                if (this.Z) {
                    str = "0";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "is_like", str);
            }
            EventTrackSafetyUtils.trackEvent(this.W, EventStat.Event.MALL_HEADER_LIKE_BTN_CLICK, pageMap);
            boolean z2 = !this.Z;
            this.Z = z2;
            if (z2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073UT", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073V8", "0");
            }
            boolean z3 = this.Z;
            if (z3) {
                this.ac++;
            } else {
                this.ac--;
            }
            if (!z3) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_cancel), 17);
            }
        } else {
            if (this.Z) {
                i2 = R.string.app_mall_unattention_failed;
            } else {
                i2 = R.string.app_mall_attention_failed;
            }
            ToastUtil.showCustomToast(ImString.get(i2), 17);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Vp", "0");
        }
        this.aa = false;
    }

    public f(final View view, Context context, View.OnClickListener onClickListener, com.xunmeng.pinduoduo.mall.entity.au auVar, com.xunmeng.pinduoduo.mall.b.au auVar2) {
        super(view);
        this.Y = new HashMap();
        this.aa = false;
        this.ab = 0L;
        this.e = -1;
        this.f = false;
        this.af = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.g

            /* renamed from: a  reason: collision with root package name */
            private final f f17734a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17734a.q(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17734a = this;
            }
        };
        this.ag = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.h

            /* renamed from: a  reason: collision with root package name */
            private final f f17735a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17735a.p(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17735a = this;
            }
        };
        this.ah = new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.mall.holder.i

            /* renamed from: a  reason: collision with root package name */
            private final f f17736a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f17736a.o(i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17736a = this;
            }
        };
        this.W = context;
        this.g = auVar.n();
        this.ad = auVar.o();
        this.b = view.findViewById(R.id.pdd_res_0x7f0910ac);
        this.E = view.findViewById(R.id.pdd_res_0x7f0910b1);
        this.F = (ImageView) view.findViewById(R.id.pdd_res_0x7f0910b2);
        this.G = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910ba);
        this.H = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910c1);
        this.I = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0910bd);
        this.J = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910b9);
        this.K = (TextView) view.findViewById(R.id.pdd_res_0x7f0910c0);
        this.L = (ImageView) view.findViewById(R.id.pdd_res_0x7f0910b0);
        this.M = (IconView) view.findViewById(R.id.pdd_res_0x7f0910b6);
        this.N = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910b3);
        this.O = (ImageView) view.findViewById(R.id.pdd_res_0x7f0910b4);
        this.P = (TextView) view.findViewById(R.id.pdd_res_0x7f0910b5);
        this.Q = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910ad);
        this.R = (ImageView) view.findViewById(R.id.pdd_res_0x7f0910ae);
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f0910af);
        this.U = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0910b7);
        this.V = new com.xunmeng.pinduoduo.mall.b.c.a(this, view, this.W);
        this.T = view.findViewById(R.id.pdd_res_0x7f0915bd);
        RoundedImageView roundedImageView = this.I;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(onClickListener);
        }
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(onClickListener);
        }
        LinearLayout linearLayout2 = this.J;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(onClickListener);
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.mall.holder.f.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17733a;

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (com.android.efix.d.c(new Object[]{view2, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Integer(i5), new Integer(i6), new Integer(i7), new Integer(i8)}, this, f17733a, false, 9565).f1422a) {
                    return;
                }
                if (f.this.f) {
                    f.this.e = view2.getMeasuredHeight();
                    if (f.this.e > 0 && f.this.g != null && !MallCombinationInfo.isNewHeadStyle(f.this.c)) {
                        f.this.g.o(f.this.e);
                    }
                    ViewGroup.LayoutParams layoutParams = f.this.b.getLayoutParams();
                    layoutParams.height = f.this.e;
                    f.this.b.setLayoutParams(layoutParams);
                }
                if (!com.xunmeng.pinduoduo.mall.c.s.aC()) {
                    view.removeOnLayoutChangeListener(this);
                }
            }
        });
        NewEventTrackerUtils.with(this.W).pageElSn(95836).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n(int i, LinearLayout linearLayout, TextView textView, ImageView imageView, boolean z2, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (Build.VERSION.SDK_INT >= 19) {
            PLog.logD("MallNewHeadViewHolder", MotionEvent.actionToString(action), "0");
        }
        if (action != 0) {
            if (action == 1 || action == 3) {
                an(i, false, linearLayout, textView, imageView, z2);
                return false;
            }
            return false;
        }
        an(i, true, linearLayout, textView, imageView, z2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        ak();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        aj();
    }
}
