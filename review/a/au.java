package com.xunmeng.pinduoduo.review.a;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.review.entity.CommentEntity;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class au extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public String f19732a;
    public boolean b;
    private Context f;
    private List<CommentEntity.LabelsEntity> g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class a {

        /* renamed from: a  reason: collision with root package name */
        public View f19733a;
        private TextView d;
        private IconSVGView e;

        private a(Context context) {
            if (context != null) {
                View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0442, (ViewGroup) null);
                this.f19733a = inflate;
                this.d = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09192a);
                this.e = (IconSVGView) this.f19733a.findViewById(R.id.pdd_res_0x7f091904);
                com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 32.0f, this.d);
                com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.d);
            }
        }

        public void c(CommentEntity.LabelsEntity labelsEntity) {
            String text;
            int i;
            if (labelsEntity == null) {
                return;
            }
            if (au.this.b && !TextUtils.isEmpty(labelsEntity.getMergeOuterText())) {
                text = labelsEntity.getMergeOuterText();
            } else {
                text = labelsEntity.getText();
            }
            if (TextUtils.isEmpty(text)) {
                text = labelsEntity.getName() + "(" + labelsEntity.getNum() + ")";
            }
            CommentEntity.LabelsView view = labelsEntity.getView();
            if (view != null) {
                int b = com.xunmeng.pinduoduo.util.r.b(view.getBackColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#FCEAE9"));
                int b2 = com.xunmeng.pinduoduo.util.r.b(view.getClickBackColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#F7D7D5"));
                int b3 = com.xunmeng.pinduoduo.util.r.b(view.getSelectBackColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
                int b4 = com.xunmeng.pinduoduo.util.r.b(view.getTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
                int b5 = com.xunmeng.pinduoduo.util.r.b(view.getClickTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#7C7372"));
                int b6 = com.xunmeng.pinduoduo.util.r.b(view.getSelectTextColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#FFFFFF"));
                if (TextUtils.equals(labelsEntity.getId(), au.this.f19732a)) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f19733a.setBackground(com.xunmeng.pinduoduo.util.ab.d(b3, ScreenUtil.dip2px(4.0f)));
                    } else {
                        this.f19733a.setBackgroundDrawable(com.xunmeng.pinduoduo.util.ab.d(b3, ScreenUtil.dip2px(4.0f)));
                    }
                    this.d.setTextColor(b6);
                    if (view.getIconFont() != 0) {
                        this.e.setVisibility(0);
                        if (this.e.setSVG(view.getIconFont(), ScreenUtil.dip2px(15.0f), b6)) {
                            com.xunmeng.pinduoduo.goods.service.a.a.j(Float.NaN, 18.0f, this.e);
                        } else {
                            this.e.setVisibility(8);
                        }
                    } else {
                        this.e.setVisibility(8);
                    }
                } else {
                    StateListDrawable f = com.xunmeng.pinduoduo.util.ab.f(com.xunmeng.pinduoduo.util.ab.d(b, ScreenUtil.dip2px(4.0f)), com.xunmeng.pinduoduo.util.ab.d(b2, ScreenUtil.dip2px(4.0f)));
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f19733a.setBackground(f);
                    } else {
                        this.f19733a.setBackgroundDrawable(f);
                    }
                    this.d.setTextColor(com.xunmeng.pinduoduo.util.ab.b(b4, b5));
                    if (view.getIconFont() != 0) {
                        this.e.setVisibility(0);
                        if (this.e.setSVG(view.getIconFont(), ScreenUtil.dip2px(15.0f), b4, b5)) {
                            com.xunmeng.pinduoduo.goods.service.a.a.j(Float.NaN, 18.0f, this.e);
                        } else {
                            this.e.setVisibility(8);
                        }
                    } else {
                        this.e.setVisibility(8);
                    }
                }
            }
            if (this.e.getVisibility() != 0) {
                if (TextUtils.equals(labelsEntity.getId(), au.this.f19732a)) {
                    this.f19733a.setBackgroundResource(R.drawable.pdd_res_0x7f070379);
                    this.d.setTextColor(-1);
                } else {
                    View view2 = this.f19733a;
                    if (labelsEntity.getPositive() == 1) {
                        i = R.drawable.pdd_res_0x7f070378;
                    } else {
                        i = R.drawable.pdd_res_0x7f07037a;
                    }
                    view2.setBackgroundResource(i);
                    this.d.setTextColor(this.d.getResources().getColorStateList(R.color.pdd_res_0x7f0601a2));
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, text);
            com.xunmeng.pinduoduo.review.utils.t.j(this.f19733a, text);
        }
    }

    public void c(List<CommentEntity.LabelsEntity> list, String str, boolean z) {
        this.g = list;
        this.f19732a = str;
        this.b = z;
        notifyDataSetChanged();
    }

    public CommentEntity.LabelsEntity d(int i) {
        String id;
        if (this.g != null && i >= 0 && i < getCount()) {
            CommentEntity.LabelsEntity labelsEntity = (CommentEntity.LabelsEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
            if (labelsEntity == null) {
                id = com.pushsdk.a.d;
            } else {
                id = labelsEntity.getId();
            }
            this.f19732a = id;
            notifyDataSetChanged();
            return labelsEntity;
        }
        return null;
    }

    public int e() {
        List<CommentEntity.LabelsEntity> list = this.g;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i++) {
                CommentEntity.LabelsEntity labelsEntity = (CommentEntity.LabelsEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
                if (labelsEntity != null && TextUtils.equals(labelsEntity.getId(), this.f19732a)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<CommentEntity.LabelsEntity> list = this.g;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        List<CommentEntity.LabelsEntity> list = this.g;
        if (list != null && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        a aVar;
        if (view == null) {
            aVar = new a(this.f);
            view2 = aVar.f19733a;
            if (view2 != null) {
                view2.setTag(aVar);
            }
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        Object item = getItem(i);
        if (item != null) {
            aVar.c((CommentEntity.LabelsEntity) item);
        }
        return view2;
    }

    public au(Context context) {
        this.f = context;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
