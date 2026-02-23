package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.SpaceFloor;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements a<SpaceFloor> {

    /* renamed from: a  reason: collision with root package name */
    View f10443a;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    /* renamed from: b */
    public void p(Message message, SpaceFloor spaceFloor, a.AbstractC0525a abstractC0525a) {
        View view;
        if (spaceFloor.getCount() > 0 && (view = this.f10443a) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(spaceFloor.getCount());
            this.f10443a.setLayoutParams(layoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public int n(boolean z, int i) {
        return R.layout.pdd_res_0x7f0c013e;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void o(Context context, View view) {
        this.f10443a = view;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void d(LifecycleOwner lifecycleOwner) {
        b.b(this, lifecycleOwner);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.b.a
    public void m(LifecycleOwner lifecycleOwner) {
        b.a(this, lifecycleOwner);
    }
}
