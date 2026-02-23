package com.xunmeng.pinduoduo.map.chat;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.map.poi.POIEntityModel;
import com.xunmeng.pinduoduo.map.poi.PoiInfoModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t extends RecyclerView.ViewHolder {
    private final TextView c;
    private final TextView d;
    private final TextView e;
    private final ImageView f;
    private final ChatMapViewModel g;

    public static t a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener, ChatMapViewModel chatMapViewModel) {
        return new t(layoutInflater.inflate(R.layout.pdd_res_0x7f0c035a, viewGroup, false), onClickListener, chatMapViewModel);
    }

    public void b(POIEntityModel pOIEntityModel, int i, int i2) {
        String title;
        int i3;
        this.itemView.setTag(Integer.valueOf(i));
        PoiInfoModel poiInfo = pOIEntityModel.getPoiInfo();
        if (poiInfo == null) {
            title = com.pushsdk.a.d;
        } else {
            title = poiInfo.getTitle();
        }
        String j = this.g.j();
        SpannableString spannableString = new SpannableString(title);
        if (!TextUtils.isEmpty(j) && title != null && title.contains(j)) {
            spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.a(R.color.pdd_res_0x7f060351, -2085340)), title.indexOf(j), title.indexOf(j) + com.xunmeng.pinduoduo.aop_defensor.l.m(j), 17);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, spannableString);
        if (poiInfo == null) {
            this.d.setText(R.string.app_map_empty);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, poiInfo.getAddress());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, pOIEntityModel.getDistanceDesc());
        ImageView imageView = this.f;
        if (i == i2) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i3);
    }

    public t(View view, View.OnClickListener onClickListener, ChatMapViewModel chatMapViewModel) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.tv_title);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091828);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a0f);
        this.g = chatMapViewModel;
        view.setOnClickListener(onClickListener);
    }
}
