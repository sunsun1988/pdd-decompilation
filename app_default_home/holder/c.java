package com.xunmeng.pinduoduo.app_default_home.holder;

import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends RecyclerView.ViewHolder {
    private int c;
    private int d;
    private View e;
    private TextView f;
    private IconSVGView g;
    private View.OnClickListener h;

    public void b(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i2);
        gradientDrawable.setStroke(this.c, i);
        gradientDrawable.setCornerRadius(this.d);
        this.e.setBackgroundDrawable(gradientDrawable);
        this.f.setTextColor(i);
        this.g.setTextColor(i);
    }

    public c(View view) {
        super(view);
        this.c = ScreenUtil.dip2px(1.0f);
        this.d = ScreenUtil.dip2px(4.0f);
        this.h = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.holder.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "page_el_sn", "97600");
                EventTrackSafetyUtils.trackEvent(view2.getContext(), EventStat.Event.GENERAL_CLICK, hashMap);
                Message0 message0 = new Message0(BotMessageConstants.HOME_PAGE_SWITCH_TAG);
                message0.put("page", "home");
                message0.put("group", 1);
                message0.put("link", "recommended.html");
                MessageCenter.getInstance().send(message0);
            }
        };
        this.e = view.findViewById(R.id.pdd_res_0x7f090219);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09021b);
        this.g = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09021a);
        this.e.setOnClickListener(this.h);
    }

    public static c a(ViewGroup viewGroup) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c01c2, viewGroup, false));
    }
}
