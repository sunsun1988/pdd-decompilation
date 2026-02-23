package com.xunmeng.pinduoduo.image_search.d;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.image_search.j.i;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    TextView f16422a;

    public a(View view) {
        super(view);
        this.f16422a = (TextView) view.findViewById(R.id.tv_content);
    }

    public static a c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0290, viewGroup, false));
    }

    public void b(i iVar) {
        final String str = (String) m.b.a(iVar).g(b.f16423a).c(com.pushsdk.a.d);
        m.b(this.f16422a, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.image_search.d.c

            /* renamed from: a  reason: collision with root package name */
            private final String f16424a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                l.O((TextView) obj, this.f16424a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16424a = str;
            }
        });
    }
}
