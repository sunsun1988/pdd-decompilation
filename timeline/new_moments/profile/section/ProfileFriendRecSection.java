package com.xunmeng.pinduoduo.timeline.new_moments.profile.section;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.new_moments.base.o;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ProfileFriendRecSection extends AbstractSection<e> {
    protected void handleSectionClose(int i) {
        if (i == ((e) this.sectionModel).i()) {
            MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo = ((e) this.sectionModel).p;
            if (recFriendsListInfo != null) {
                recFriendsListInfo.setShow(false);
            }
            notifySectionChangedWithReload();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection
    public void handleEvent(SectionEvent sectionEvent) {
        char c;
        super.handleEvent(sectionEvent);
        String str = (String) a.b.a(sectionEvent.name).c(com.pushsdk.a.d);
        int i = 0;
        if (l.i(str) == 1382706796 && l.R(str, "cell_action_close")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            if (sectionEvent.object instanceof JSONObject) {
                i = ((JSONObject) sectionEvent.object).optInt("module_type");
            }
            handleSectionClose(i);
        }
    }

    public ProfileFriendRecSection(e eVar, o oVar) {
        super(eVar, oVar);
    }
}
