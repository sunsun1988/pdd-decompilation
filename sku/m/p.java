package com.xunmeng.pinduoduo.sku.m;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.goods.entity.SkuCarShop;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends BaseAdapter {
    private Context d;
    private List<SkuCarShop.SendType> e = new ArrayList();
    private a f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void l(SkuCarShop.SendType sendType);
    }

    public void a(List<SkuCarShop.SendType> list) {
        this.e = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public SkuCarShop.SendType getItem(int i) {
        List<SkuCarShop.SendType> list = this.e;
        if (list != null) {
            return (SkuCarShop.SendType) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<SkuCarShop.SendType> list = this.e;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = LayoutInflater.from(this.d).inflate(R.layout.pdd_res_0x7f0c0547, (ViewGroup) null);
            bVar = new b();
            bVar.f20951a = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f7);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        final SkuCarShop.SendType item = getItem(i);
        if (!TextUtils.isEmpty(item.getTypeWithPrice())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(bVar.f20951a, item.getTypeWithPrice());
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(bVar.f20951a, item.getType());
        }
        int status = getItem(i).getStatus();
        if (status != 0) {
            if (status == 1) {
                bVar.f20951a.setEnabled(true);
                bVar.f20951a.setSelected(true);
            }
        } else {
            bVar.f20951a.setEnabled(true);
            bVar.f20951a.setSelected(false);
        }
        bVar.f20951a.setOnClickListener(new View.OnClickListener(this, item) { // from class: com.xunmeng.pinduoduo.sku.m.q

            /* renamed from: a  reason: collision with root package name */
            private final p f20952a;
            private final SkuCarShop.SendType b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20952a.c(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20952a = this;
                this.b = item;
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context, a aVar) {
        this.d = context;
        this.f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(SkuCarShop.SendType sendType, View view) {
        if (aa.a()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
        while (V.hasNext()) {
            SkuCarShop.SendType sendType2 = (SkuCarShop.SendType) V.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(sendType.getType(), sendType2.getType())) {
                sendType2.setStatus(sendType2.getStatus() ^ 1);
            } else {
                sendType2.setStatus(0);
            }
            notifyDataSetChanged();
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.l(sendType);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20951a;

        private b() {
        }
    }
}
