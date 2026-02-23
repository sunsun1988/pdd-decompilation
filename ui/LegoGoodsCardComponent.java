package com.xunmeng.pinduoduo.ui;

import android.view.LayoutInflater;
import android.view.View;
import com.xunmeng.android_ui.util.d;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.e;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LegoGoodsCardComponent extends e {
    private static a.b sNodeDescription = new a.b("com.xunmeng.pinduoduo.ui.LegoGoodsCardComponent", -1);
    private int mCardWidth;
    private int mTitleWidth;
    private a mViewHolder;

    public static e.a createComponentBuilder() {
        return new e.a() { // from class: com.xunmeng.pinduoduo.ui.LegoGoodsCardComponent.1
            @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
            public com.xunmeng.pinduoduo.lego.v8.component.a b(c cVar, Node node) {
                return new LegoGoodsCardComponent(cVar, node);
            }

            @Override // com.xunmeng.pinduoduo.lego.v8.component.e.a
            public Class<?> a() {
                return LegoGoodsCardComponent.class;
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    protected void applyCustomProperty(JSONObject jSONObject, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        Goods goods;
        NearbyGroup nearbyGroup;
        if (jSONObject == null || (goods = (Goods) JSONFormatUtils.fromJson(jSONObject.optString("goods_data"), Goods.class)) == null) {
            return;
        }
        boolean z = false;
        boolean optBoolean = jSONObject.optBoolean("keep_tag_space", false);
        if (aVar != null && aVar.gd() != 0.0f) {
            int gd = (int) aVar.gd();
            this.mCardWidth = gd;
            this.mTitleWidth = gd - com.xunmeng.android_ui.a.a.o;
        }
        a aVar2 = this.mViewHolder;
        if (aVar2 != null) {
            aVar2.e(this.mTitleWidth);
            this.mViewHolder.bindTagWithStyle(goods, optBoolean);
            this.mViewHolder.a(goods, this.mCardWidth);
            a aVar3 = this.mViewHolder;
            if (goods.getPriceType() == 2) {
                nearbyGroup = null;
            } else {
                nearbyGroup = goods.nearbyGroup;
            }
            aVar3.bindNearby(nearbyGroup);
            a aVar4 = this.mViewHolder;
            if (goods.getPriceType() == 2) {
                z = true;
            }
            aVar4.c(z);
            this.mViewHolder.bindPriceAndScalesWithoutNearbyGroup(goods, d.d(goods), null);
            this.mViewHolder.g(goods);
        }
    }

    public LegoGoodsCardComponent(c cVar, Node node) {
        super(cVar, node);
        int displayWidth = (ScreenUtil.getDisplayWidth(cVar.bI()) / 2) - com.xunmeng.android_ui.a.a.c;
        this.mCardWidth = displayWidth;
        this.mTitleWidth = displayWidth - com.xunmeng.android_ui.a.a.o;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected View createView(c cVar, Node node) {
        a d = a.d(LayoutInflater.from(cVar.bI()), null, this.mCardWidth - com.xunmeng.android_ui.a.a.o);
        this.mViewHolder = d;
        return d.itemView;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.e
    public Parser.Node onDomAction(String str, List list) {
        return Parser.Node.undefinedNode();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return sNodeDescription;
    }
}
