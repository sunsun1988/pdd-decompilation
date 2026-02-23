package com.xunmeng.pinduoduo.mall.n;

import android.text.style.ImageSpan;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.n.a;
import com.xunmeng.pinduoduo.mall.n.e;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes5.dex */
public final /* synthetic */ class f implements e.a {

    /* renamed from: a  reason: collision with root package name */
    static final e.a f17807a = new f();

    @Override // com.xunmeng.pinduoduo.mall.n.e.a
    public ImageSpan b(TextView textView, ai.a aVar) {
        ImageSpan m;
        m = new a.C0726a().h(aVar.i).i(ScreenUtil.dip2px(aVar.g * 0.8f)).k(ScreenUtil.dip2px(3.0f)).l(ScreenUtil.dip2px(3.0f)).g(R.drawable.pdd_res_0x7f070281).j(ScreenUtil.dip2px(aVar.h * 0.8f)).m(textView);
        return m;
    }

    private f() {
    }
}
