package com.xunmeng.pinduoduo.app_search_common.history.internal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreAdapter;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends SeeMoreAdapter {
    protected View.OnClickListener b;
    public View.OnClickListener c;
    protected View e;
    protected View f;
    protected Context i;
    protected LayoutInflater j;

    /* renamed from: a  reason: collision with root package name */
    protected final List<String> f7818a = new ArrayList();
    public boolean d = false;
    protected boolean k = true;
    public boolean l = true;
    private final int u = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("search.history_limit", "20"), 20);
    protected final int g = t();
    protected final int h = R.layout.pdd_res_0x7f0c0467;

    private void v() {
        View view = this.f;
        if (view == null) {
            return;
        }
        if (this.k) {
            l.T(view, 0);
        } else {
            l.T(view, 8);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.l) {
            return Math.min(l.u(this.f7818a), this.u);
        }
        return l.u(this.f7818a);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreAdapter
    public View getSeeMoreView() {
        int i;
        float f;
        View inflate = this.j.inflate(this.h, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b2c);
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f090bef);
        if (this.d) {
            i = R.string.more;
        } else {
            i = R.string.app_search_common_history_collapse;
        }
        l.O(textView, ImString.get(i));
        if (this.d) {
            f = 0.0f;
        } else {
            f = 180.0f;
        }
        findViewById.setRotation(f);
        this.f = inflate;
        if (inflate != null) {
            inflate.setOnClickListener(this.b);
        }
        v();
        return inflate;
    }

    public void m(List<String> list) {
        this.f7818a.clear();
        this.f7818a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* renamed from: n */
    public String getItem(int i) {
        return (String) l.y(this.f7818a, i);
    }

    public View o() {
        IconView iconView = new IconView(this.i);
        iconView.setTextSize(1, 12.0f);
        iconView.setTextColor(this.i.getResources().getColorStateList(R.color.pdd_res_0x7f0601bf));
        iconView.setText(ImString.getStringForAop(this.i.getResources(), R.string.app_search_common_delete_icon));
        iconView.setOnClickListener(this.c);
        this.e = iconView;
        return iconView;
    }

    public void p(boolean z) {
        int i;
        View view = this.f;
        if (view != null && z != this.d) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            l.T(view, i);
        }
        this.d = z;
    }

    public void q() {
        View view = this.e;
        if (view != null) {
            l.T(view, 8);
        }
    }

    public boolean r() {
        View view = this.f;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void s(View.OnClickListener onClickListener) {
        this.b = onClickListener;
        View view = this.f;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public a(Context context) {
        this.i = context;
        this.j = LayoutInflater.from(context);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        SimpleHolder simpleHolder;
        if (view == null) {
            view = this.j.inflate(this.g, (ViewGroup) null);
            simpleHolder = new SimpleHolder(view);
            view.setTag(R.id.pdd_res_0x7f09036a, simpleHolder);
        } else {
            simpleHolder = (SimpleHolder) view.getTag(R.id.pdd_res_0x7f09036a);
        }
        simpleHolder.setText(R.id.pdd_res_0x7f09088f, getItem(i));
        return view;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    protected int t() {
        return R.layout.pdd_res_0x7f0c0472;
    }
}
