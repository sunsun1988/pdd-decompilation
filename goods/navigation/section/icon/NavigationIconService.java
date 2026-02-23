package com.xunmeng.pinduoduo.goods.navigation.section.icon;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.entity.MallInfo;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.o;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NavigationIconService extends BaseNavigationIcon implements MessageReceiver {
    private ICommentTrack f;
    private ProductDetailFragment g;
    private m h;
    private GoodsMallEntity i;

    private Activity getActivity() {
        ProductDetailFragment productDetailFragment = this.g;
        if (productDetailFragment == null) {
            return null;
        }
        return productDetailFragment.getActivity();
    }

    private void j(View view) {
        Map<String, String> map;
        if (this.g == null) {
            return;
        }
        Logger.logI(a.d, "\u0005\u00073En", "0");
        MallInfo mallInfo = null;
        if (view.getId() == R.id.pdd_res_0x7f090eec) {
            map = b.b(getActivity()).d("customer_service").c("icon_list").b(99813).e("show_service_tip", false).n().p();
        } else {
            if (view.getTag() instanceof Integer) {
                b.b(getActivity()).b(p.b((Integer) view.getTag())).n().p();
            }
            map = null;
        }
        if (map == null) {
            map = new HashMap<>(2);
        }
        Context context = view.getContext();
        m z = this.g.z();
        GoodsMallEntity goodsMallEntity = this.i;
        if (goodsMallEntity != null) {
            mallInfo = goodsMallEntity.toMallInfo();
        }
        o.b(context, z, mallInfo, map);
    }

    public void a(ProductDetailFragment productDetailFragment, m mVar) {
        this.g = productDetailFragment;
        this.h = mVar;
        if (mVar == null) {
            return;
        }
        GoodsMallEntity goodsMallEntity = mVar.c;
        this.i = goodsMallEntity;
        if (goodsMallEntity == null) {
            return;
        }
        String mallServiceTag = goodsMallEntity.getMallServiceTag();
        if (!TextUtils.isEmpty(mallServiceTag)) {
            l.O(this.b, mallServiceTag);
        } else {
            l.O(this.b, ImString.getString((int) R.string.goods_detail_nav_service));
        }
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.b);
    }

    @Override // com.xunmeng.pinduoduo.goods.navigation.section.icon.BaseNavigationIcon
    protected void e() {
        this.d = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c07c2, (ViewGroup) this, true);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f091984);
        this.c = (IconSVGView) findViewById(R.id.pdd_res_0x7f0908f4);
        this.d.setOnClickListener(this);
        this.f = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        j(view);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
    }

    public NavigationIconService(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NavigationIconService(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
