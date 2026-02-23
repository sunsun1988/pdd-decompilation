package com.xunmeng.pinduoduo.app_bubble;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends a {
    public h c;
    private d e;
    private q f;
    private String g;

    private void h(Context context, String str, String str2, Map<String, String> map) {
        d dVar = new d(context);
        this.e = dVar;
        dVar.addObserver(this);
        h hVar = new h(context, str, str2, map);
        this.c = hVar;
        this.f = new af(this.e, hVar);
        if (map != null && map.containsKey("goods_id")) {
            this.g = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "goods_id");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.n
    public l d() {
        l a2 = this.e.a();
        if (!TextUtils.isEmpty(this.g)) {
            if (a2 instanceof r) {
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(this.g, ((r) a2).getGoodsId())) {
                    return d();
                }
            } else if (a2 instanceof u) {
                String goodsId = ((u) a2).getGoodsId();
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(this.g, goodsId)) {
                    i.g(this.c, this.g, goodsId);
                }
            }
        }
        return a2;
    }

    public g(Context context, String str, String str2, Map<String, String> map) {
        h(context, str, str2, map);
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.a, com.xunmeng.pinduoduo.base.lifecycle.a
    public void S(boolean z, VisibleType visibleType) {
        super.S(z, visibleType);
        this.f.a(z, visibleType);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
    }
}
