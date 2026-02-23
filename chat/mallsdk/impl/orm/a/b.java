package com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.db.table.MallRecord;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public List<MallRecord> a(List<String> list) {
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallDBDao", "get mall info from db, mallId: %s", list.toString());
        List k = m.b.i(list).o(c.f11947a).k();
        final StringBuilder sb = new StringBuilder();
        m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(sb) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.d

            /* renamed from: a  reason: collision with root package name */
            private final StringBuilder f11948a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                b.d(this.f11948a, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11948a = sb;
            }
        });
        try {
            return MallRecord.find(MallRecord.class, "mall_id in (" + sb.toString() + ")", new String[0]);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MallDBDao", "getChatInfoListFromDB " + e.toString());
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.b(e);
            return null;
        }
    }

    public void c(MallRecord mallRecord) {
        if (mallRecord == null) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MallDBDao", "saveLocalMallInfo null ");
            return;
        }
        try {
            mallRecord.save();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.api.a.d.b().j(e);
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MallDBDao", "getRemoteMallInfo Exception " + l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append(",");
        }
        sb.append("'");
        sb.append(str);
        sb.append("'");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean e(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "null")) {
            return true;
        }
        return false;
    }

    public MallRecord b(String str) {
        List list;
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            return null;
        }
        try {
            list = MallRecord.find(MallRecord.class, "mall_id = ?", str);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.d("MallDBDao", "getLocalMallInfo Exception", l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.b(e);
            list = null;
        }
        if (list == null || l.u(list) <= 0) {
            return null;
        }
        return (MallRecord) l.y(list, 0);
    }
}
