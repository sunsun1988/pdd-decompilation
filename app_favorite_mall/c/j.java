package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends SimpleHolder<Object> {
    private final TextView c;
    private final TextView d;
    private final View e;

    public void b(String str, String str2) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        this.e.setBackgroundColor(-1);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.height = -1;
        this.e.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(str2)) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
        }
    }

    private j(final View view) {
        super(view);
        this.d = (TextView) findById(R.id.pdd_res_0x7f091723);
        this.e = findById(R.id.pdd_res_0x7f090f05);
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091840);
        this.c = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.j.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Context context = view.getContext();
                if (context instanceof BaseActivity) {
                    ((BaseActivity) context).onBackPressed();
                }
            }
        });
    }

    public static j a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new j(layoutInflater.inflate(R.layout.pdd_res_0x7f0c020c, viewGroup, false));
    }
}
