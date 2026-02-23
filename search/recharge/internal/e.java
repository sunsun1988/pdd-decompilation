package com.xunmeng.pinduoduo.search.recharge.internal;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.recharge.internal.RechargeInfoResponse;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView b;
    private TextView c;
    private ImageView d;
    private FrameLayout e;
    private RechargeInfoResponse.SearchRechargeBanner f;
    private boolean g;
    private String h;

    public void a(RechargeInfoResponse.SearchRechargeBanner searchRechargeBanner, boolean z, String str, boolean z2) {
        String str2;
        String str3;
        FrameLayout frameLayout;
        if (searchRechargeBanner == null) {
            i(false);
            return;
        }
        i(true);
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            frameLayout2.setEnabled(!z);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.d, 0);
        this.h = str;
        this.f = searchRechargeBanner;
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 11 && !com.aimi.android.common.auth.b.K() && (frameLayout = this.e) != null) {
            frameLayout.setEnabled(true);
        }
        List<String> chargeBannerTextList = searchRechargeBanner.getChargeBannerTextList();
        if (chargeBannerTextList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(chargeBannerTextList) == 2) {
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(chargeBannerTextList, 0))) {
                str2 = ImString.getString((int) R.string.app_search_result_recharge_holder_first_text);
            } else {
                str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(chargeBannerTextList, 0);
            }
            if (TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(chargeBannerTextList, 1))) {
                str3 = ImString.getString((int) R.string.app_search_result_recharge_holder_second_text);
            } else {
                str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(chargeBannerTextList, 1);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, str2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str3);
        }
        GlideUtils.with(this.d.getContext()).load(this.f.getCornerImageUrl()).placeHolder(R.drawable.pdd_res_0x7f0706f7).build().into(this.d);
        if (this.g) {
            this.g = false;
            j();
        }
    }

    private void i(boolean z) {
        int i;
        int i2;
        int i3;
        TextView textView = this.b;
        int i4 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        TextView textView2 = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView2.setVisibility(i2);
        ImageView imageView = this.d;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i3);
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            if (!z) {
                i4 = 8;
            }
            frameLayout.setVisibility(i4);
        }
    }

    private void j() {
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(492194).impr().track();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (m.h(1000) || TextUtils.isEmpty(this.h)) {
            return;
        }
        if (com.aimi.android.common.auth.b.K()) {
            if (this.f != null) {
                Object tag = this.itemView.getTag();
                RechargeInfoResponse.SearchRechargeBanner searchRechargeBanner = this.f;
                if (tag == searchRechargeBanner) {
                    String targetUrl = searchRechargeBanner.getTargetUrl();
                    Map<String, String> track = NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(492194).click().track();
                    if (!TextUtils.isEmpty(targetUrl)) {
                        com.xunmeng.pinduoduo.search.s.j.b(view.getContext(), targetUrl, track);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.api_login.a.a.a(view.getContext());
    }

    public e(View view) {
        super(view);
        this.g = true;
        this.b = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0916e5);
        this.c = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0916e6);
        this.d = (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090911);
        FrameLayout frameLayout = (FrameLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090cd4);
        this.e = frameLayout;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(48.0f)) / 3;
            this.e.setLayoutParams(layoutParams);
            this.e.setOnClickListener(this);
        }
    }
}
