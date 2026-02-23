package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    private ViewGroup e;
    private int f;
    private static final int d = ScreenUtil.dip2px(2.0f);

    /* renamed from: a  reason: collision with root package name */
    public static final int f7373a = ScreenUtil.dip2px(12.0f);
    public static final int b = ScreenUtil.dip2px(1.0f);

    private void h(AppCompatTextView appCompatTextView, String str, String str2) {
        if (appCompatTextView != null) {
            i(appCompatTextView, str, -2085340);
            appCompatTextView.setVisibility(0);
            j(appCompatTextView, str2);
        }
    }

    private void k(boolean z, List<Goods.TagEntity> list, boolean z2) {
        String text;
        String str;
        if (this.e == null) {
            return;
        }
        int i = 4;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            this.e.setVisibility(0);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            String str2 = null;
            String str3 = com.pushsdk.a.d;
            if (u == 1) {
                Goods.TagEntity tagEntity = (Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                if (tagEntity != null) {
                    if (tagEntity.getText() != null) {
                        str3 = tagEntity.getText();
                    }
                    AppCompatTextView appCompatTextView = (AppCompatTextView) this.e.getChildAt(0);
                    if (((int) appCompatTextView.getPaint().measureText(str3)) > this.f) {
                        this.e.setVisibility(4);
                        return;
                    }
                    if (z) {
                        str2 = tagEntity.getTagImageUrl();
                    }
                    g(appCompatTextView, str2, tagEntity.getTagImageWidth(), tagEntity.getTagImageHeight());
                    h(appCompatTextView, tagEntity.getTextColor(), str3);
                    for (int i2 = 1; i2 < this.e.getChildCount(); i2++) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.e.getChildAt(i2), 8);
                    }
                    return;
                }
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.e.getChildCount(); i4++) {
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.e.getChildAt(i4);
                if (i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    Goods.TagEntity tagEntity2 = (Goods.TagEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4);
                    if (tagEntity2 != null) {
                        if (tagEntity2.getText() == null) {
                            text = com.pushsdk.a.d;
                        } else {
                            text = tagEntity2.getText();
                        }
                        int measureText = ((int) appCompatTextView2.getPaint().measureText(text)) + d + tagEntity2.getTagImageWidth();
                        if (z) {
                            str = tagEntity2.getTagImageUrl();
                        } else {
                            str = null;
                        }
                        g(appCompatTextView2, str, tagEntity2.getTagImageWidth(), tagEntity2.getTagImageHeight());
                        if (z && !TextUtils.isEmpty(tagEntity2.getTagImageUrl())) {
                            measureText += b;
                        }
                        int i5 = measureText + i3 + com.xunmeng.android_ui.a.a.i;
                        if (i5 < this.f) {
                            h(appCompatTextView2, tagEntity2.getTextColor(), text);
                            i3 = i5;
                        } else {
                            appCompatTextView2.setVisibility(8);
                        }
                    } else {
                        appCompatTextView2.setVisibility(8);
                    }
                } else {
                    appCompatTextView2.setVisibility(8);
                }
            }
            return;
        }
        ViewGroup viewGroup = this.e;
        if (!z2) {
            i = 8;
        }
        viewGroup.setVisibility(i);
    }

    public t(ViewGroup viewGroup, int i) {
        this.e = viewGroup;
        this.f = i;
    }

    private void g(final AppCompatTextView appCompatTextView, final String str, final int i, final int i2) {
        appCompatTextView.setTag(R.id.pdd_res_0x7f090227, str);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(appCompatTextView.getContext()).load(str).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(appCompatTextView) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.t.1
                @Override // com.xunmeng.pinduoduo.glide.target.b
                /* renamed from: j */
                public void k(Drawable drawable) {
                    Object tag = appCompatTextView.getTag(R.id.pdd_res_0x7f090227);
                    if (drawable != null && (tag instanceof CharSequence) && TextUtils.equals((CharSequence) tag, str)) {
                        double d2 = t.f7373a;
                        double d3 = i;
                        Double.isNaN(d3);
                        Double.isNaN(d2);
                        double d4 = d2 * d3 * 1.0d;
                        double d5 = i2;
                        Double.isNaN(d5);
                        drawable.setBounds(0, 0, (int) (d4 / d5), t.f7373a);
                        appCompatTextView.setCompoundDrawables(drawable, null, null, null);
                        appCompatTextView.setCompoundDrawablePadding(t.b);
                        return;
                    }
                    appCompatTextView.setCompoundDrawables(null, null, null, null);
                    appCompatTextView.setCompoundDrawablePadding(0);
                }
            });
            return;
        }
        appCompatTextView.setCompoundDrawables(null, null, null, null);
        appCompatTextView.setCompoundDrawablePadding(0);
    }

    private static void i(TextView textView, String str, int i) {
        try {
            if (!TextUtils.isEmpty(str)) {
                i = Color.parseColor(str);
            }
        } catch (Exception unused) {
        }
        textView.setTextColor(i);
    }

    public void c(boolean z, List<Goods.TagEntity> list, boolean z2) {
        k(z, list, z2);
    }

    private static void j(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        appCompatTextView.setText(charSequence);
    }
}
