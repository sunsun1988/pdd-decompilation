package com.xunmeng.pinduoduo.timeline.moment_detail.section;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.social.common.util.c;
import com.xunmeng.pinduoduo.timeline.manager.n;
import com.xunmeng.pinduoduo.timeline.new_moments.base.o;
import com.xunmeng.pinduoduo.timeline.new_moments.d.u;
import com.xunmeng.pinduoduo.timeline.new_moments.section.LegoTemplateBaseSection;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentDetailLegoTemplateSection extends LegoTemplateBaseSection {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection
    public void handleModuleClose(int i) {
        if (i == ((u) this.sectionModel).i()) {
            ((u) this.sectionModel).C = null;
            notifySectionChangedWithReload();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.LegoTemplateBaseSection
    public void handleModuleCloseFromLego(String str, boolean z) {
        String str2;
        DynamicViewEntity dynamicViewEntity = ((u) this.sectionModel).C;
        if (dynamicViewEntity != null && !c.b(dynamicViewEntity.getData())) {
            if (z) {
                str2 = "activity_id";
            } else {
                str2 = "identifier";
            }
            String k = n.k(dynamicViewEntity, str2);
            PLog.logI("MomentDetailLegoTemplateSection", "handleModuleCloseFromLego legoKey = " + str + ", dataKey = " + k, "0");
            if (!TextUtils.isEmpty(k) && TextUtils.equals(k, str)) {
                handleModuleClose(((u) this.sectionModel).i());
            }
        }
    }

    public MomentDetailLegoTemplateSection(u uVar, o oVar) {
        super(uVar, oVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection, com.xunmeng.pinduoduo.timeline.new_moments.section.SuspectedTrendsSection
    protected String getTag() {
        return "MomentDetailLegoTemplateSection";
    }
}
