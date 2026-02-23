package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad extends Trackable<PropertyItem> implements l {

    /* renamed from: a  reason: collision with root package name */
    private final int f16322a;

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        PropertyItem propertyItem = (PropertyItem) this.t;
        if (propertyItem == null) {
            return;
        }
        PropertyItem.IconBean icon = propertyItem.getIcon();
        String str = null;
        if (icon != null) {
            str = icon.getIconName();
        }
        if (TextUtils.isEmpty(str)) {
            str = propertyItem.getKey();
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(7500139).f("index", this.f16322a).h("property_name", str).o().p();
    }

    public ad(PropertyItem propertyItem, int i) {
        super(propertyItem);
        this.f16322a = i;
    }
}
