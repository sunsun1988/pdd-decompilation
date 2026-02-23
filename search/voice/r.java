package com.xunmeng.pinduoduo.search.voice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r extends com.xunmeng.pinduoduo.app_search_common.a.a<String, a> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends SimpleHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f20489a;

        void b(String str) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f20489a, str);
        }

        a(View view) {
            super(view);
            this.f20489a = (TextView) view.findViewById(R.id.pdd_res_0x7f091c79);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f7772a);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: n */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(this.b).inflate(R.layout.pdd_res_0x7f0c04a5, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: o */
    public void onBindViewHolder(a aVar, int i) {
        aVar.b((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f7772a, i));
    }

    public void q(List<String> list) {
        this.f7772a.clear();
        if (list != null && !list.isEmpty()) {
            this.f7772a.addAll(list);
        } else {
            this.f7772a.add(ImString.getString((int) R.string.app_search_voice_suggest_first));
            this.f7772a.add(ImString.getString((int) R.string.app_search_voice_suggest_second));
            this.f7772a.add(ImString.getString((int) R.string.app_search_voice_suggest_third));
        }
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: p */
    public a k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return null;
    }

    public r(Context context) {
        super(context);
    }
}
