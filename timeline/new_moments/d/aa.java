package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.AddRecUserFriends;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aa extends ag {
    public static com.android.efix.a p;
    private final List<FriendInfo> C = new ArrayList();

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void A() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 23901).f1422a) {
            return;
        }
        this.C.clear();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        if (com.android.efix.d.c(new Object[]{momentModuleData}, this, p, false, 23902).f1422a) {
            return;
        }
        momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.C));
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 23894);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (r() && !com.xunmeng.pinduoduo.social.common.util.a.c(this.C)) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.b.a(this.C, "tl_friend_rec_optimize"));
            arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
            return arrayList;
        }
        return com.xunmeng.pinduoduo.social.common.util.a.b();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 23907);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (M() || !com.xunmeng.pinduoduo.timeline.manager.k.c().d()) {
            return false;
        }
        return !com.xunmeng.pinduoduo.social.common.util.a.c(this.C);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void z(MomentModuleData momentModuleData) {
        if (!com.android.efix.d.c(new Object[]{momentModuleData}, this, p, false, 23900).f1422a && (momentModuleData.getObject() instanceof AddRecUserFriends)) {
            this.C.clear();
            AddRecUserFriends addRecUserFriends = (AddRecUserFriends) momentModuleData.getObject();
            if (addRecUserFriends.getRecUserFriendList() != null && !com.xunmeng.pinduoduo.social.common.util.a.c(addRecUserFriends.getRecUserFriendList())) {
                this.C.addAll(addRecUserFriends.getRecUserFriendList());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 100;
    }

    public List<FriendInfo> q() {
        return this.C;
    }
}
