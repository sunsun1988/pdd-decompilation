package com.xunmeng.pinduoduo.social.common.m;

import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.e;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends e<List<FriendInfo>> {
    public static a d = new a();

    public String f(List<FriendInfo> list) {
        String str = StringUtil.get32UUID();
        a(str, list);
        return str;
    }

    @Override // com.xunmeng.pinduoduo.social.common.e
    /* renamed from: g */
    public List<FriendInfo> b(String str) {
        return (List) super.b(str);
    }

    @Override // com.xunmeng.pinduoduo.social.common.e
    public void c(String str) {
        super.c(str);
    }

    public void e(List<FriendInfo> list, String str) {
        super.a(str, list);
    }
}
