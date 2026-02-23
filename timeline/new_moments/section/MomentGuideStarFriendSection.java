package com.xunmeng.pinduoduo.timeline.new_moments.section;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ae;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentGuideStarFriendSection extends ModuleBaseSection<ae> {
    private void removeOneAmongMulti(String str) {
        ModuleGuideStarFriendData moduleGuideStarFriendData = ((ae) this.sectionModel).p;
        if (moduleGuideStarFriendData != null && TextUtils.equals(str, moduleGuideStarFriendData.getBroadcastSn())) {
            PLog.logI("Pdd.MomentGuideStarFriendSection", "removeOneAmongMulti: " + str, "0");
            MomentModuleData momentModuleData = ((ae) this.sectionModel).K;
            if (momentModuleData != null) {
                momentModuleData.setInvalid(true);
            }
            notifySectionChangedWithReload();
        }
    }

    public void handleStarFriendEvent(String str, List<StarFriendEntity> list) {
        ModuleGuideStarFriendData moduleGuideStarFriendData;
        if (list != null && ((ae) this.sectionModel).r() && (moduleGuideStarFriendData = ((ae) this.sectionModel).p) != null && !TextUtils.isEmpty(moduleGuideStarFriendData.getScid())) {
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i != -1881281404) {
                if (i != 96417) {
                    if (i == 835260333 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "manager")) {
                        c = 2;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "add")) {
                    c = 0;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "REMOVE")) {
                c = 1;
            }
            if (c == 0) {
                String scid = moduleGuideStarFriendData.getScid();
                if (com.xunmeng.pinduoduo.social.common.star_friend.b.a(scid, list)) {
                    PLog.logI("Pdd.MomentGuideStarFriendSection", "add star friend, remove guide cell, friend scid: " + scid, "0");
                    MomentModuleData momentModuleData = ((ae) this.sectionModel).K;
                    if (momentModuleData != null) {
                        momentModuleData.setInvalid(true);
                    }
                    notifySectionChangedWithReload();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection, com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection
    public void handleEvent(SectionEvent sectionEvent) {
        char c;
        super.handleEvent(sectionEvent);
        a.C0881a a2 = a.b.a(sectionEvent.name);
        String str = com.pushsdk.a.d;
        String str2 = (String) a2.c(com.pushsdk.a.d);
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        if (i != -349501798) {
            if (i == -232039621 && com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "cell_action_handle_star_friend_event")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "cell_action_remove_one_guide_star_friend_multi")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1) {
                handleStarFriendEvent((String) a.C0881a.a(sectionEvent.extInfo).g(c.f24359a).b(), (List) sectionEvent.object);
                return;
            }
            return;
        }
        if (sectionEvent.object instanceof JSONObject) {
            str = ((JSONObject) sectionEvent.object).optString("broadcast_sn");
        }
        removeOneAmongMulti(str);
    }

    public MomentGuideStarFriendSection(ae aeVar, com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar) {
        super(aeVar, oVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection
    public String getTag() {
        return "Pdd.MomentGuideStarFriendSection";
    }
}
