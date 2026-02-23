package com.xunmeng.pinduoduo.goods.b;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.comment.MallCommentLabelItem;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.util.ab;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends BaseAdapter {
    private List<MallCommentLabelItem> c = new ArrayList();
    private Context d;
    private boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f15669a;
        private FlexibleLinearLayout c;
        private TextView d;
        private IconSVGView e;

        public void b(MallCommentLabelItem mallCommentLabelItem, boolean z) {
            FlexibleLinearLayout flexibleLinearLayout;
            if (mallCommentLabelItem == null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.pushsdk.a.d);
                return;
            }
            String text = mallCommentLabelItem.getText();
            if (!TextUtils.isEmpty(text)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, text);
                if (com.xunmeng.pinduoduo.goods.util.j.bp() && z) {
                    com.xunmeng.pinduoduo.goods.utils.b.v(this.d, 14);
                    ay.l(this.d, com.xunmeng.pinduoduo.goods.utils.a.E);
                    FlexibleLinearLayout flexibleLinearLayout2 = this.c;
                    if (flexibleLinearLayout2 != null) {
                        flexibleLinearLayout2.setPadding(com.xunmeng.pinduoduo.goods.utils.a.i, 0, com.xunmeng.pinduoduo.goods.utils.a.i, 0);
                    }
                    ay.o(this.e, 0);
                    ay.p(this.e, com.xunmeng.pinduoduo.goods.utils.a.g);
                }
                ay.j(this.f15669a, text);
            }
            MallCommentLabelItem.LabelItemView view = mallCommentLabelItem.getView();
            if (view != null) {
                int b = com.xunmeng.pinduoduo.util.r.b(view.getBackColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#FCEAE9"));
                int b2 = com.xunmeng.pinduoduo.util.r.b(view.getClickBackColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#F7D7D5"));
                int b3 = com.xunmeng.pinduoduo.util.r.b(view.getTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
                int b4 = com.xunmeng.pinduoduo.util.r.b(view.getClickTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#7C7372"));
                int b5 = com.xunmeng.pinduoduo.util.r.b(view.getBorderColor(), b);
                StateListDrawable f = ab.f(ab.d(b, ScreenUtil.dip2px(4.0f)), ab.d(b2, ScreenUtil.dip2px(4.0f)));
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f15669a.setBackground(f);
                } else {
                    this.f15669a.setBackgroundDrawable(f);
                }
                if (com.xunmeng.pinduoduo.goods.util.j.bN() && (flexibleLinearLayout = this.c) != null) {
                    com.xunmeng.pinduoduo.amui.flexibleview.a.a render = flexibleLinearLayout.getRender();
                    render.ai(com.xunmeng.pinduoduo.goods.utils.a.g);
                    render.aa(com.xunmeng.pinduoduo.goods.utils.a.c);
                    render.ac(com.xunmeng.pinduoduo.goods.utils.a.c);
                    render.ab(b5);
                    render.ad(b5);
                    render.T(b);
                    render.V(b2);
                }
                this.d.setTextColor(com.xunmeng.pinduoduo.goods.util.e.a(b3, b4));
                if (this.e != null) {
                    if (view.getIconfont() != 0) {
                        this.e.setVisibility(0);
                        if (this.e.setSVG(view.getIconfont(), ScreenUtil.dip2px(13.5f), b3, b4)) {
                            com.xunmeng.pinduoduo.goods.service.a.a.j(Float.NaN, 15.5f, this.e);
                            return;
                        } else {
                            this.e.setVisibility(8);
                            return;
                        }
                    }
                    this.e.setVisibility(8);
                    return;
                }
                return;
            }
            this.f15669a.setBackgroundResource(R.drawable.pdd_res_0x7f070526);
            IconSVGView iconSVGView = this.e;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
            }
        }

        private a(Context context) {
            if (context != null) {
                if (com.xunmeng.pinduoduo.goods.util.j.bS()) {
                    FlexibleLinearLayout flexibleLinearLayout = new FlexibleLinearLayout(context);
                    this.c = flexibleLinearLayout;
                    this.f15669a = flexibleLinearLayout;
                    flexibleLinearLayout.setOrientation(0);
                    this.c.setGravity(16);
                    this.c.setPadding(com.xunmeng.pinduoduo.goods.utils.a.k, 0, com.xunmeng.pinduoduo.goods.utils.a.j, 0);
                    TextView textView = new TextView(context);
                    this.d = textView;
                    textView.setMaxLines(1);
                    this.d.setEllipsize(TextUtils.TruncateAt.END);
                    this.d.setTextSize(1, 15.0f);
                    this.d.setGravity(17);
                    this.d.setHeight(com.xunmeng.pinduoduo.goods.utils.a.G);
                    IconSVGView iconSVGView = new IconSVGView(context);
                    this.e = iconSVGView;
                    iconSVGView.setPadding(com.xunmeng.pinduoduo.goods.utils.a.e, 0, com.xunmeng.pinduoduo.goods.utils.a.i, 0);
                    this.c.addView(this.e);
                    this.c.addView(this.d);
                    return;
                }
                View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0773, (ViewGroup) null);
                this.f15669a = inflate;
                this.c = (FlexibleLinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090ec6);
                this.d = (TextView) this.f15669a.findViewById(R.id.pdd_res_0x7f09192a);
                this.e = (IconSVGView) this.f15669a.findViewById(R.id.pdd_res_0x7f091905);
            }
        }
    }

    public void a(List<MallCommentLabelItem> list, boolean z) {
        this.e = z;
        if (list != null && !list.isEmpty()) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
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
            aVar = new a(this.d);
            view2 = aVar.f15669a;
            if (view2 != null) {
                view2.setTag(aVar);
            }
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        Object item = getItem(i);
        if (item instanceof MallCommentLabelItem) {
            aVar.b((MallCommentLabelItem) item, this.e);
        }
        return view2;
    }

    public j(Context context) {
        this.d = context;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public List<MallCommentLabelItem> b() {
        return this.c;
    }
}
