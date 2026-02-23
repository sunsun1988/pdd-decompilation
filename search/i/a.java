package com.xunmeng.pinduoduo.search.i;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.g.s;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.s.o;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    List<String> f20327a;
    private Context g;
    private LayoutInflater h;
    private List<HotQueryEntity> i = new ArrayList();
    private int j;

    protected void d(LinearLayout linearLayout, int i, int i2) {
        linearLayout.setPadding(i, 0, i2, 0);
    }

    public void b(List<HotQueryEntity> list, int i, List<String> list2) {
        if (list == null) {
            return;
        }
        this.f20327a = list2;
        this.i.clear();
        this.i.addAll(list);
        this.j = i;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public HotQueryEntity getItem(int i) {
        return (HotQueryEntity) l.y(this.i, i);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.i);
    }

    public a(Context context) {
        this.g = context;
        this.h = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        SimpleHolder simpleHolder;
        GradientDrawable gradientDrawable;
        int b;
        if (view == null) {
            view = this.h.inflate(e(), (ViewGroup) null);
            simpleHolder = new SimpleHolder(view);
            view.setTag(R.id.pdd_res_0x7f09036a, simpleHolder);
        } else {
            simpleHolder = (SimpleHolder) view.getTag(R.id.pdd_res_0x7f09036a);
        }
        LinearLayout linearLayout = (LinearLayout) simpleHolder.findById(R.id.pdd_res_0x7f090071);
        TextView textView = (TextView) simpleHolder.findById(R.id.tv_content);
        TextView textView2 = (TextView) simpleHolder.findById(R.id.tv_tag);
        IconSVGView iconSVGView = (IconSVGView) simpleHolder.findById(R.id.pdd_res_0x7f0908fd);
        ImageView imageView = (ImageView) simpleHolder.findById(R.id.pdd_res_0x7f09093f);
        int i2 = this.j;
        if (i2 != 2 && i2 != 1) {
            textView.setTextColor(-10987173);
            linearLayout.setBackgroundResource(R.drawable.pdd_res_0x7f0703ba);
        } else {
            textView.setTextColor(-15395562);
            linearLayout.setBackgroundResource(R.drawable.pdd_res_0x7f0703c1);
        }
        if (s.a()) {
            textView.setTextSize(1, 16.0f);
        }
        textView2.setVisibility(8);
        iconSVGView.setVisibility(8);
        l.U(imageView, 8);
        textView.setMinWidth(com.xunmeng.pinduoduo.app_search_common.b.a.q);
        textView.setMaxWidth(com.xunmeng.pinduoduo.app_search_common.b.a.U);
        if (com.xunmeng.pinduoduo.app_search_common.g.a.b()) {
            textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        }
        HotQueryEntity item = getItem(i);
        if (item != null) {
            if (f() && this.f20327a != null) {
                l.O(textView, s.b(item.getQuery(), this.f20327a));
            } else {
                l.O(textView, item.getQuery());
            }
            String queryTextColor = item.getQueryTextColor();
            if (queryTextColor != null && (b = r.b(queryTextColor, 0)) != 0) {
                textView.setTextColor(b);
            }
            if (!item.getTagItemList().isEmpty() && HotQueryEntity.TagItem.isValid((HotQueryEntity.TagItem) l.y(item.getTagItemList(), 0))) {
                HotQueryEntity.TagItem tagItem = (HotQueryEntity.TagItem) l.y(item.getTagItemList(), 0);
                int style = tagItem.getStyle();
                if (style == 0) {
                    iconSVGView.setVisibility(0);
                    iconSVGView.setTextAndColor(tagItem.getText(), r.c(tagItem.getTextColor(), "#FFE02E24"));
                } else if (style == 2) {
                    l.U(imageView, 0);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        if (o.f()) {
                            imageView.setAdjustViewBounds(true);
                            layoutParams.width = -2;
                            GlideUtils.with(this.g).load(tagItem.getUrl()).into(imageView);
                        } else {
                            imageView.setAdjustViewBounds(false);
                            layoutParams.width = com.xunmeng.pinduoduo.search.d.b.q;
                            GlideUtils.with(this.g).load(tagItem.getUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(imageView);
                        }
                    }
                } else {
                    textView2.setVisibility(0);
                    l.O(textView2, tagItem.getText());
                    textView2.setTextColor(r.b(tagItem.getTextColor(), -2085340));
                    if (textView2.getBackground() instanceof GradientDrawable) {
                        gradientDrawable = (GradientDrawable) textView2.getBackground();
                    } else {
                        gradientDrawable = new GradientDrawable();
                    }
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(com.xunmeng.pinduoduo.app_search_common.b.a.f7774a, r.b(tagItem.getTextBorderColor(), -2085340));
                    gradientDrawable.setCornerRadius(com.xunmeng.pinduoduo.app_search_common.b.a.d);
                    textView2.setBackgroundDrawable(gradientDrawable);
                }
            }
        }
        d(linearLayout, com.xunmeng.pinduoduo.app_search_common.b.a.n, textView2.getVisibility() == 0 ? com.xunmeng.pinduoduo.app_search_common.b.a.p : com.xunmeng.pinduoduo.app_search_common.b.a.n);
        view.setTag(R.id.pdd_res_0x7f09029a, item);
        return view;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    protected int e() {
        return R.layout.pdd_res_0x7f0c0488;
    }

    public boolean f() {
        return false;
    }
}
