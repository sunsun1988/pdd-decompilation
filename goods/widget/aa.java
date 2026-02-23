package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.MorePopResponse;
import com.xunmeng.pinduoduo.goods.entity.PopupAction;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa extends PopupWindow {
    private Context c;
    private View d;
    private ListView e;
    private BubbleShadowView f;
    private com.xunmeng.pinduoduo.goods.b.z g;

    private void h(String str) {
        if (com.xunmeng.pinduoduo.util.x.a(this.c) && !TextUtils.isEmpty(str)) {
            ForwardProps forwardProps = new ForwardProps(str);
            forwardProps.setType("web");
            com.xunmeng.pinduoduo.goods.util.u.b(this.c, forwardProps, null);
            dismiss();
        }
    }

    public void a(List<MorePopResponse.MorePopNavButton> list) {
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            final MorePopResponse.MorePopNavButton morePopNavButton = (MorePopResponse.MorePopNavButton) V.next();
            linkedList.add(new PopupAction().name(morePopNavButton.getText()).icon(morePopNavButton.getId(), 18).action(new View.OnClickListener(this, morePopNavButton) { // from class: com.xunmeng.pinduoduo.goods.widget.ab

                /* renamed from: a  reason: collision with root package name */
                private final aa f16253a;
                private final MorePopResponse.MorePopNavButton b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f16253a.b(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16253a = this;
                    this.b = morePopNavButton;
                }
            }));
        }
        com.xunmeng.pinduoduo.goods.b.z zVar = new com.xunmeng.pinduoduo.goods.b.z(linkedList);
        this.g = zVar;
        ListView listView = this.e;
        if (listView != null) {
            listView.setAdapter((ListAdapter) zVar);
        }
    }

    public aa(Context context) {
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.c = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07ca, (ViewGroup) null);
        this.d = inflate;
        setContentView(inflate);
        setWidth(ScreenUtil.dip2px(136.0f));
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable());
        setClippingEnabled(false);
        setOutsideTouchable(true);
        setFocusable(true);
        this.e = (ListView) this.d.findViewById(R.id.pdd_res_0x7f0900a2);
        BubbleShadowView bubbleShadowView = (BubbleShadowView) this.d.findViewById(R.id.pdd_res_0x7f090373);
        this.f = bubbleShadowView;
        if (bubbleShadowView != null) {
            bubbleShadowView.setTriangleShowRatio(0.85f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(MorePopResponse.MorePopNavButton morePopNavButton, View view) {
        h(morePopNavButton.getUrl());
    }
}
