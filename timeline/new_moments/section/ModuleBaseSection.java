package com.xunmeng.pinduoduo.timeline.new_moments.section;

import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ModuleBaseSection<T extends ag> extends SuspectedTrendsSection<T> {
    /* JADX INFO: Access modifiers changed from: protected */
    public void handleModuleClose(int i) {
        if (i == ((ag) this.sectionModel).i()) {
            MomentModuleData momentModuleData = ((ag) this.sectionModel).K;
            if (momentModuleData != null) {
                momentModuleData.setInvalid(true);
            }
            notifySectionChangedWithReload();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection, com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection
    public void handleEvent(SectionEvent sectionEvent) {
        char c;
        super.handleEvent(sectionEvent);
        String str = (String) a.b.a(sectionEvent.name).c(com.pushsdk.a.d);
        int i = 0;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 1382706796 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "cell_action_close")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            if (sectionEvent.object instanceof JSONObject) {
                i = ((JSONObject) sectionEvent.object).optInt("module_type");
            }
            handleModuleClose(i);
        }
    }

    public ModuleBaseSection(T t, com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar) {
        super(t, oVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection
    protected String getTag() {
        return "ModuleBaseSection";
    }
}
