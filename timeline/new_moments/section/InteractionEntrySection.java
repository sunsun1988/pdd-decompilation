package com.xunmeng.pinduoduo.timeline.new_moments.section;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.comment.u;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.service.da;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InteractionEntrySection extends ModuleBaseSection<com.xunmeng.pinduoduo.timeline.new_moments.d.r> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection, com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection
    public void handleEvent(SectionEvent sectionEvent) {
        super.handleEvent(sectionEvent);
        String str = (String) a.C0881a.a(sectionEvent.name).c(com.pushsdk.a.d);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(str, "module_type_interaction_remind_entrance")) {
            notifyBadge();
        } else if (TextUtils.equals(str, "cell_interaction_entry_module_reload")) {
            if (!(sectionEvent.object instanceof u)) {
                PLog.logI("InteractionEntrySection", "data is " + sectionEvent.object, "0");
                return;
            }
            u uVar = (u) sectionEvent.object;
            da.z().aa(uVar);
            ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) this.sectionModel).H(uVar);
            notifyBadge();
        } else if (!TextUtils.equals(str, "cell_interaction_delete_fail_comment_reload") || !(sectionEvent.object instanceof JSONObject)) {
        } else {
            boolean I = ((com.xunmeng.pinduoduo.timeline.new_moments.d.r) this.sectionModel).I(((JSONObject) sectionEvent.object).optString("comment_sn"));
            PLog.logI("InteractionEntrySection", "removeRequestByComment success is " + I, "0");
            if (I) {
                notifyBadge();
            }
        }
    }

    public InteractionEntrySection(com.xunmeng.pinduoduo.timeline.new_moments.d.r rVar, com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar) {
        super(rVar, oVar);
    }

    private void notifyBadge() {
        notifySectionChangedWithReload();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection
    public String getTag() {
        return "InteractionEntrySection";
    }
}
