package com.xunmeng.pinduoduo.mall.holder.c;

import android.text.style.ImageSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.n.a;
import com.xunmeng.pinduoduo.mall.n.e;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements e.a {

    /* renamed from: a  reason: collision with root package name */
    static final e.a f17693a = new d();

    @Override // com.xunmeng.pinduoduo.mall.n.e.a
    public ImageSpan b(TextView textView, ai.a aVar) {
        ImageSpan m;
        m = new a.C0726a().h(aVar.i).i(ScreenUtil.dip2px(aVar.g)).j(ScreenUtil.dip2px(aVar.h)).m(textView);
        return m;
    }

    private d() {
    }
}
