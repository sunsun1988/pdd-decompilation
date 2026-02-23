package com.xunmeng.pinduoduo.favbase.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aq extends SimpleHolder<Integer> {
    private TextView c;

    public static aq a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new aq(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01fc, viewGroup, false));
    }

    public aq(View view) {
        super(view);
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091965);
        this.c = textView;
        textView.setOnClickListener(ar.f15101a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(View view) {
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(3969192).click().track();
        com.xunmeng.pinduoduo.api_login.a.a.a(view.getContext());
    }
}
