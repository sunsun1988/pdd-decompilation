package com.xunmeng.pinduoduo.mall.b;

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
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class as extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public String f17379a;
    private final String f = "0";
    private final List<MallCommentInfoEntity.LabelsEntity> g = new ArrayList();
    private Context h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class a {

        /* renamed from: a  reason: collision with root package name */
        public View f17380a;
        private TextView d;
        private IconSVGView e;

        private a(Context context) {
            if (context != null) {
                View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02ec, (ViewGroup) null);
                this.f17380a = inflate;
                this.d = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09192a);
                this.e = (IconSVGView) this.f17380a.findViewById(R.id.pdd_res_0x7f091901);
            }
        }

        public void c(MallCommentInfoEntity.LabelsEntity labelsEntity) {
            String str;
            if (labelsEntity == null) {
                return;
            }
            if (!TextUtils.isEmpty(labelsEntity.getText())) {
                str = labelsEntity.getText();
            } else {
                str = com.pushsdk.a.d;
            }
            int b = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getBackColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#FCEAE9"));
            int b2 = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getClickBackColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#F7D7D5"));
            int b3 = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getSelectBackColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#E02E24"));
            int b4 = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getTextColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#58595B"));
            int b5 = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getClickTextColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#7C7372"));
            int b6 = com.xunmeng.pinduoduo.util.r.b(labelsEntity.getSelectTextColor(), com.xunmeng.pinduoduo.mall.c.ac.b("#FFFFFF"));
            int i = 0;
            if (TextUtils.equals(labelsEntity.getId(), as.this.f17379a)) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f17380a.setBackground(com.xunmeng.pinduoduo.util.ab.d(b3, ScreenUtil.dip2px(4.0f)));
                } else {
                    this.f17380a.setBackgroundDrawable(com.xunmeng.pinduoduo.util.ab.d(b3, ScreenUtil.dip2px(4.0f)));
                }
                this.d.setTextColor(b6);
                if (labelsEntity.getIconfont() != 0) {
                    this.e.setVisibility(0);
                    boolean svg = this.e.setSVG(labelsEntity.getIconfont(), ScreenUtil.dip2px(14.0f), b6);
                    IconSVGView iconSVGView = this.e;
                    if (!svg) {
                        i = 8;
                    }
                    iconSVGView.setVisibility(i);
                } else {
                    this.e.setVisibility(8);
                }
            } else {
                StateListDrawable f = com.xunmeng.pinduoduo.util.ab.f(com.xunmeng.pinduoduo.util.ab.d(b, ScreenUtil.dip2px(4.0f)), com.xunmeng.pinduoduo.util.ab.d(b2, ScreenUtil.dip2px(4.0f)));
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f17380a.setBackground(f);
                } else {
                    this.f17380a.setBackgroundDrawable(f);
                }
                this.d.setTextColor(com.xunmeng.pinduoduo.util.ab.b(b4, b5));
                if (labelsEntity.getIconfont() != 0) {
                    this.e.setVisibility(0);
                    boolean svg2 = this.e.setSVG(labelsEntity.getIconfont(), ScreenUtil.dip2px(14.0f), b4, b5);
                    IconSVGView iconSVGView2 = this.e;
                    if (!svg2) {
                        i = 8;
                    }
                    iconSVGView2.setVisibility(i);
                } else {
                    this.e.setVisibility(8);
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, str);
        }
    }

    public void b(List<MallCommentInfoEntity.LabelsEntity> list) {
        this.g.clear();
        this.g.addAll(list);
        notifyDataSetChanged();
    }

    public MallCommentInfoEntity.LabelsEntity c(int i) {
        String id;
        if (i >= 0 && i < getCount()) {
            MallCommentInfoEntity.LabelsEntity labelsEntity = (MallCommentInfoEntity.LabelsEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
            if (labelsEntity == null) {
                id = "0";
            } else {
                id = labelsEntity.getId();
            }
            this.f17379a = id;
            notifyDataSetChanged();
            return labelsEntity;
        }
        return null;
    }

    public int d() {
        if (this.g.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g); i++) {
            MallCommentInfoEntity.LabelsEntity labelsEntity = (MallCommentInfoEntity.LabelsEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
            if (labelsEntity != null && TextUtils.equals(labelsEntity.getId(), this.f17379a)) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        a aVar;
        if (view == null) {
            aVar = new a(this.h);
            view2 = aVar.f17380a;
            if (view2 != null) {
                view2.setTag(aVar);
            }
        } else {
            view2 = view;
            aVar = (a) view.getTag();
        }
        Object item = getItem(i);
        if (item != null) {
            aVar.c((MallCommentInfoEntity.LabelsEntity) item);
        }
        return view2;
    }

    public as(Context context) {
        this.h = context;
    }

    public void e(String str) {
        this.f17379a = str;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }
}
