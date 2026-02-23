package com.xunmeng.pinduoduo.app_favorite_mall.tabs.widget;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    protected ViewGroup c;
    protected int d;
    private boolean h = false;
    private StringBuilder i = new StringBuilder();
    private static final int f = ScreenUtil.dip2px(2.0f);
    private static final int g = ScreenUtil.dip2px(4.0f);

    /* renamed from: a  reason: collision with root package name */
    public static final int f7450a = ScreenUtil.dip2px(12.0f);
    public static final int b = ScreenUtil.dip2px(1.0f);

    private void l(AppCompatTextView appCompatTextView, String str, String str2, String str3) {
        if (appCompatTextView != null) {
            m(appCompatTextView, str, str2, -2085340, 232795684);
            appCompatTextView.setVisibility(0);
            n(appCompatTextView, str3);
        }
    }

    private static void m(TextView textView, String str, String str2, int i, int i2) {
        int i3;
        try {
            if (!TextUtils.isEmpty(str)) {
                i = Color.parseColor(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                i3 = Color.parseColor(str2);
            } else {
                i3 = 352321535 & i;
            }
            i2 = i3;
        } catch (Exception unused) {
        }
        if (!TextUtils.equals(str2, "#FFFFFF") && !TextUtils.equals(str2, "#FFFFFFFF")) {
            int i4 = f;
            textView.setPadding(i4, 0, i4, 0);
            textView.setTextColor(i);
            if (TextUtils.equals(str2, "#FFFFFF") && !TextUtils.equals(str2, "#FFFFFFFF")) {
                Drawable background = textView.getBackground();
                if (!(background instanceof PaintDrawable)) {
                    background = new PaintDrawable(i2);
                }
                PaintDrawable paintDrawable = (PaintDrawable) background;
                paintDrawable.getPaint().setColor(i2);
                paintDrawable.setCornerRadius(f);
                textView.setBackgroundDrawable(paintDrawable);
                return;
            }
            textView.setBackgroundColor(0);
            textView.setBackgroundDrawable(null);
        }
        textView.setPadding(0, 0, f, 0);
        textView.setTextColor(i);
        if (TextUtils.equals(str2, "#FFFFFF")) {
        }
        textView.setBackgroundColor(0);
        textView.setBackgroundDrawable(null);
    }

    private static void n(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        if (appCompatTextView == null) {
            return;
        }
        appCompatTextView.setText(charSequence);
    }

    public void e(boolean z, List<Goods.TagEntity> list, boolean z2) {
        String text;
        String str;
        if (this.i.length() > 0) {
            StringBuilder sb = this.i;
            sb.delete(0, sb.length());
        }
        if (this.c == null) {
            return;
        }
        int i = 4;
        if (list != null && l.u(list) != 0) {
            this.c.setVisibility(0);
            int u = l.u(list);
            String str2 = null;
            String str3 = com.pushsdk.a.d;
            if (u == 1) {
                Goods.TagEntity tagEntity = (Goods.TagEntity) l.y(list, 0);
                if (tagEntity != null) {
                    if (tagEntity.getText() != null) {
                        str3 = tagEntity.getText();
                    }
                    AppCompatTextView appCompatTextView = (AppCompatTextView) this.c.getChildAt(0);
                    if (((int) appCompatTextView.getPaint().measureText(str3)) > this.d) {
                        this.c.setVisibility(4);
                        return;
                    }
                    if (z) {
                        str2 = tagEntity.getTagImageUrl();
                    }
                    k(appCompatTextView, str2, tagEntity.getTagImageWidth(), tagEntity.getTagImageHeight());
                    l(appCompatTextView, tagEntity.getTextColor(), "#FFFFFF", str3);
                    j(tagEntity, this.i);
                    for (int i2 = 1; i2 < this.c.getChildCount(); i2++) {
                        l.T(this.c.getChildAt(i2), 8);
                    }
                    return;
                }
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.c.getChildCount(); i4++) {
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.c.getChildAt(i4);
                if (i4 < l.u(list)) {
                    Goods.TagEntity tagEntity2 = (Goods.TagEntity) l.y(list, i4);
                    if (tagEntity2 != null) {
                        if (tagEntity2.getText() == null) {
                            text = com.pushsdk.a.d;
                        } else {
                            text = tagEntity2.getText();
                        }
                        int measureText = ((int) appCompatTextView2.getPaint().measureText(text)) + f + tagEntity2.getTagImageWidth();
                        if (z) {
                            str = tagEntity2.getTagImageUrl();
                        } else {
                            str = null;
                        }
                        k(appCompatTextView2, str, tagEntity2.getTagImageWidth(), tagEntity2.getTagImageHeight());
                        if (z && !TextUtils.isEmpty(tagEntity2.getTagImageUrl())) {
                            measureText += b;
                        }
                        int i5 = measureText + i3 + com.xunmeng.android_ui.a.a.i;
                        if (i5 < this.d) {
                            l(appCompatTextView2, tagEntity2.getTextColor(), "#FFFFFF", text);
                            j(tagEntity2, this.i);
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
        ViewGroup viewGroup = this.c;
        if (!z2) {
            i = 8;
        }
        viewGroup.setVisibility(i);
    }

    public b(ViewGroup viewGroup, int i) {
        this.c = viewGroup;
        this.d = i;
    }

    private static void j(Goods.TagEntity tagEntity, StringBuilder sb) {
        String tagTrackInfo = tagEntity.getTagTrackInfo();
        if (TextUtils.isEmpty(tagTrackInfo)) {
            return;
        }
        if (!TextUtils.isEmpty(sb)) {
            sb.append(",");
            sb.append(tagTrackInfo);
            return;
        }
        sb.append(tagTrackInfo);
    }

    private void k(final AppCompatTextView appCompatTextView, final String str, final int i, final int i2) {
        appCompatTextView.setTag(R.id.pdd_res_0x7f09018b, str);
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(appCompatTextView.getContext()).load(str).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(appCompatTextView) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.widget.b.1
                @Override // com.xunmeng.pinduoduo.glide.target.b
                /* renamed from: j */
                public void k(Drawable drawable) {
                    Object tag = appCompatTextView.getTag(R.id.pdd_res_0x7f09018b);
                    if (drawable != null && (tag instanceof CharSequence) && TextUtils.equals((CharSequence) tag, str) && i2 != 0) {
                        double d = b.f7450a;
                        double d2 = i;
                        Double.isNaN(d2);
                        Double.isNaN(d);
                        double d3 = d * d2 * 1.0d;
                        double d4 = i2;
                        Double.isNaN(d4);
                        drawable.setBounds(0, 0, (int) (d3 / d4), b.f7450a);
                        appCompatTextView.setCompoundDrawables(drawable, null, null, null);
                        appCompatTextView.setCompoundDrawablePadding(b.b);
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
}
