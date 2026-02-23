package com.xunmeng.pinduoduo.timeline.new_moments.section;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.new_moments.d.u;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LegoTemplateBaseSection extends ModuleBaseSection<u> {
    public static com.android.efix.a efixTag;

    private void notifyTopUgcCell() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 17380).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.c.j jVar = this.sectionAdapter.f23886a;
        if (jVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
            ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) jVar).bg(28);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection, com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection
    public void handleEvent(SectionEvent sectionEvent) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{sectionEvent}, this, efixTag, false, 17378).f1422a) {
            return;
        }
        super.handleEvent(sectionEvent);
        a.C0881a a2 = a.b.a(sectionEvent.name);
        String str = com.pushsdk.a.d;
        String str2 = (String) a2.c(com.pushsdk.a.d);
        char c = 65535;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str2) == -1757360765 && com.xunmeng.pinduoduo.aop_defensor.l.R(str2, "cell_action_close_from_lego")) {
            c = 0;
        }
        if (c == 0) {
            if (sectionEvent.object instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) sectionEvent.object;
                str = jSONObject.optString("unique_key");
                z = jSONObject.optBoolean("use_activity_id");
            }
            handleModuleCloseFromLego(str, z);
        }
    }

    public void handleModuleCloseFromLego(String str, boolean z) {
        DynamicViewEntity dynamicViewEntity;
        String str2;
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17379).f1422a && (dynamicViewEntity = ((u) this.sectionModel).C) != null && !com.xunmeng.pinduoduo.social.common.util.c.b(dynamicViewEntity.getData())) {
            if (z) {
                str2 = "activity_id";
            } else {
                str2 = "identifier";
            }
            String k = com.xunmeng.pinduoduo.timeline.manager.n.k(dynamicViewEntity, str2);
            PLog.logI("LegoTemplateBaseSection", "handleModuleCloseFromLego uniqueKey = " + str + ", curUniqueKey = " + k, "0");
            if (!TextUtils.isEmpty(k) && TextUtils.equals(k, str)) {
                handleModuleClose(((u) this.sectionModel).i());
                if (this.sectionModel instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.n) {
                    notifyTopUgcCell();
                }
            }
        }
    }

    public LegoTemplateBaseSection(u uVar, com.xunmeng.pinduoduo.timeline.new_moments.base.o oVar) {
        super(uVar, oVar);
    }
}
