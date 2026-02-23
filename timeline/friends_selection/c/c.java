package com.xunmeng.pinduoduo.timeline.friends_selection.c;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final String f23180a;
    private final List<FriendInfo> c;

    public c(String str, List<FriendInfo> list) {
        this.f23180a = str;
        if (list != null) {
            this.c = new ArrayList(list);
        } else {
            this.c = null;
        }
    }

    public List<FriendInfo> b() {
        return this.c;
    }
}
