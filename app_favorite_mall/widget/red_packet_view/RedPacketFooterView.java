package com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.u;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RedPacketFooterView extends ConstraintLayout {
    private TextView o;
    private RoundedImageView p;
    private RoundedImageView q;
    private List<ImageView> r;
    private View s;
    private LinearLayout t;
    private ImageView u;

    public void n(u.a aVar, List<String> list) {
        if (list != null && l.u(list) != 0 && aVar != null) {
            setVisibility(0);
            int i = -1;
            int i2 = 0;
            for (int i3 = 0; i3 < this.t.getChildCount(); i3++) {
                if (this.t.getChildAt(i3) instanceof ImageView) {
                    if (i < 0) {
                        i = i3;
                    }
                    i2++;
                }
            }
            if (i > -1 && i2 > 0) {
                this.t.removeViews(i, i2);
            }
            int min = Math.min(l.u(list), aVar.k());
            for (int i4 = 0; i4 < min; i4++) {
                if (i4 == min - 1) {
                    GlideUtils.with(getContext()).load(l.y(list, i4)).into(this.u);
                } else if (i4 < min) {
                    View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0205, (ViewGroup) this, false);
                    this.s = inflate;
                    this.t.addView(inflate, i4 + 1);
                    GlideUtils.with(getContext()).load(l.y(list, i4)).into((ImageView) this.s);
                }
            }
            if (aVar.i() > aVar.k()) {
                this.p.setVisibility(0);
                this.q.setVisibility(0);
                return;
            }
            this.p.setVisibility(8);
            this.q.setVisibility(8);
            return;
        }
        setVisibility(8);
    }

    public void setHint(String str) {
        TextView textView = this.o;
        if (textView == null) {
            return;
        }
        l.O(textView, str);
    }

    public RedPacketFooterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        v(context);
    }

    public RedPacketFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        v(context);
    }

    private void v(Context context) {
        View N = l.N(context, R.layout.pdd_res_0x7f0c023d, this);
        this.o = (TextView) N.findViewById(R.id.pdd_res_0x7f0916e2);
        this.p = (RoundedImageView) N.findViewById(R.id.pdd_res_0x7f090bc6);
        this.q = (RoundedImageView) N.findViewById(R.id.pdd_res_0x7f090bc7);
        this.t = (LinearLayout) N.findViewById(R.id.pdd_res_0x7f090226);
        this.u = (ImageView) N.findViewById(R.id.pdd_res_0x7f09099c);
        this.r = new ArrayList();
        this.s = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0205, (ViewGroup) this, false);
    }

    public List<ImageView> getAvatars() {
        return this.r;
    }

    public TextView getFooterContent() {
        return this.o;
    }
}
