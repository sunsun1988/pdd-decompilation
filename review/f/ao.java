package com.xunmeng.pinduoduo.review.f;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ao extends BaseAdapter {
    private LayoutInflater b;
    private List<com.xunmeng.pinduoduo.review.entity.m> c = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f19800a;
        private View c;
        private TextView d;
        private IconSVGView e;

        public void b(com.xunmeng.pinduoduo.review.entity.m mVar) {
            if (mVar == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19800a, 8);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f19800a, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, mVar.b);
            com.xunmeng.pinduoduo.review.utils.t.j(this.f19800a, mVar.b);
            String hexString = Integer.toHexString(mVar.d);
            if (!TextUtils.equals(hexString, this.e.getSvgCodeStr())) {
                this.e.setText(hexString);
            }
        }

        private a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            if (layoutInflater != null) {
                this.f19800a = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0447, viewGroup, false);
            } else {
                this.f19800a = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0447, viewGroup, false);
            }
            this.c = this.f19800a.findViewById(R.id.pdd_res_0x7f09052b);
            this.d = (TextView) this.f19800a.findViewById(R.id.pdd_res_0x7f091bdf);
            this.e = (IconSVGView) this.f19800a.findViewById(R.id.pdd_res_0x7f090900);
        }
    }

    public void a(List<com.xunmeng.pinduoduo.review.entity.m> list) {
        if (list != null && !list.isEmpty()) {
            if (!this.c.isEmpty()) {
                this.c.clear();
            }
            this.c.addAll(list);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        a aVar;
        if (view == null) {
            aVar = new a(this.b, viewGroup);
            view2 = aVar.f19800a;
            if (view2 != null) {
                view2.setTag(aVar);
            }
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        Object item = getItem(i);
        if (item != null) {
            aVar.b((com.xunmeng.pinduoduo.review.entity.m) item);
        }
        return view2;
    }

    public ao(LayoutInflater layoutInflater) {
        this.b = layoutInflater;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
