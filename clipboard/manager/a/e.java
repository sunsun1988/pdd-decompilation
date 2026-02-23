package com.xunmeng.pinduoduo.clipboard.manager.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e extends a {
    private final List<Pattern> d;

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected boolean a(com.xunmeng.pinduoduo.clipboard.a aVar) {
        List<Pattern> list = this.d;
        if (list == null || list.isEmpty() || aVar == null) {
            return false;
        }
        String i = aVar.i();
        if (!TextUtils.isEmpty(i)) {
            Iterator V = l.V(this.d);
            while (V.hasNext()) {
                if (((Pattern) V.next()).matcher(i).find()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.a.a
    protected com.xunmeng.pinduoduo.clipboard.a b(com.xunmeng.pinduoduo.clipboard.a aVar) {
        if (aVar != null) {
            aVar.j(null);
        }
        return aVar;
    }

    public e(List<Pattern> list) {
        if (list != null) {
            CollectionUtils.removeNull(list);
        }
        this.d = list;
    }
}
