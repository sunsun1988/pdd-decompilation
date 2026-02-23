package com.xunmeng.pinduoduo.app_subjects.tabs.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends SimpleHolder {

    /* renamed from: a  reason: collision with root package name */
    public TextView f7957a;
    public ImageView b;

    public a(View view) {
        super(view);
        this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f0902ac);
        this.f7957a = (TextView) view.findViewById(R.id.pdd_res_0x7f0902ad);
    }

    public static a c(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c9, viewGroup, false));
    }
}
