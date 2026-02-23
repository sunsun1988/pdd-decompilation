package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.mall.holder.bb;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.app_dynamic_view.f.b implements bb {
    public static g b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return c(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c01cd, null);
    }

    private static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, PDDFragment pDDFragment) {
        return e(layoutInflater, viewGroup, i, null, pDDFragment);
    }

    private static g e(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, Context context, PDDFragment pDDFragment) {
        if (i == 0) {
            i = R.layout.pdd_res_0x7f0c01cd;
        }
        return new g(layoutInflater.inflate(i, viewGroup, false), context, pDDFragment);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        if (this.h != 0) {
            JsonElement data = this.h.getData();
            if (data instanceof JsonObject) {
                ((JsonObject) data).addProperty("is_immersive", Boolean.valueOf(z));
                this.h.setData(data);
                bindData(this.h);
            }
        }
    }

    public g(View view, Context context, PDDFragment pDDFragment) {
        super(view, context, pDDFragment);
    }

    public int a() {
        return this.j;
    }
}
