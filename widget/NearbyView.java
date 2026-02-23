package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class NearbyView extends FrameLayout {
    private static final int i = 2131166373;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private TextView e;
    private ViewGroup f;
    private int g;
    private boolean h;
    private BitmapTransformation j;

    public void setGroups(NearbyGroup nearbyGroup) {
        if (nearbyGroup == null) {
            setVisibility(4);
            return;
        }
        List<NearbyGroup.GroupDetail> list = nearbyGroup.list;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            if (getVisibility() == 4 || getVisibility() == 8) {
                setVisibility(0);
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            if (this.h) {
                if (u < 2 && (u != 1 || this.g != 0)) {
                    this.d.setVisibility(8);
                    this.e.setVisibility(0);
                    k(this.e, nearbyGroup);
                } else {
                    this.d.setVisibility(0);
                    this.e.setVisibility(8);
                    k(this.d, nearbyGroup);
                }
            } else {
                this.d.setVisibility(8);
                this.e.setVisibility(8);
            }
            if (u >= 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.b, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.c, 0);
                NearbyGroup.GroupDetail groupDetail = (NearbyGroup.GroupDetail) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                if (groupDetail != null) {
                    a(getContext(), groupDetail.avatar, this.b);
                }
                NearbyGroup.GroupDetail groupDetail2 = (NearbyGroup.GroupDetail) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
                if (groupDetail2 != null) {
                    a(getContext(), groupDetail2.avatar, this.c);
                    return;
                }
                return;
            } else if (u == 1) {
                int i2 = this.g;
                if (i2 != 0) {
                    if (i2 == 1) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.b, 0);
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.c, 8);
                        NearbyGroup.GroupDetail groupDetail3 = (NearbyGroup.GroupDetail) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                        if (groupDetail3 != null) {
                            a(getContext(), groupDetail3.avatar, this.b);
                            return;
                        }
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.b, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.c, 0);
                NearbyGroup.GroupDetail groupDetail4 = (NearbyGroup.GroupDetail) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                if (groupDetail4 != null) {
                    a(getContext(), groupDetail4.avatar, this.c);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        setVisibility(4);
    }

    private void k(TextView textView, NearbyGroup nearbyGroup) {
        String str = nearbyGroup.bubble;
        if (TextUtils.isEmpty(str)) {
            str = ImString.getString((int) R.string.app_base_widget_spell_the_list);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, " " + str);
    }

    public void setGravity(int i2) {
        if (i2 != 0 && i2 != 1) {
            return;
        }
        this.g = i2;
    }

    public NearbyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0;
        this.j = new com.xunmeng.pinduoduo.glide.a(context, 2.0f, -2039584);
    }

    public NearbyView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.g = 0;
        this.j = new com.xunmeng.pinduoduo.glide.a(context, 2.0f, -2039584);
    }

    protected void a(Context context, String str, ImageView imageView) {
        if (!TextUtils.isEmpty(str)) {
            if (this.c instanceof RoundedImageView) {
                GlideUtils.Builder load = GlideUtils.with(context).load(str);
                int i2 = i;
                load.placeHolder(i2).error(i2).build().into(imageView);
                return;
            }
            GlideUtils.Builder load2 = GlideUtils.with(context).load(str);
            int i3 = i;
            load2.placeHolder(i3).error(i3).transform(this.j).build().into(imageView);
            return;
        }
        imageView.setImageResource(i);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.b = (ImageView) findViewById(R.id.pdd_res_0x7f09011e);
        this.c = (ImageView) findViewById(R.id.pdd_res_0x7f090120);
        this.d = (TextView) findViewById(R.id.pdd_res_0x7f09109b);
        this.e = (TextView) findViewById(R.id.pdd_res_0x7f09109c);
        this.f = (ViewGroup) findViewById(R.id.pdd_res_0x7f091098);
    }

    public void setShowNearbyMsg(boolean z) {
        this.h = z;
    }
}
