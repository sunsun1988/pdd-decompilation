package com.xunmeng.pinduoduo.timeline.videoalbum.service;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialComponentService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SocialComponentService implements ISocialComponentService {
    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialComponentService
    public String getCDNResourceAbsPath(String str) {
        String configuration = Configuration.getInstance().getConfiguration("timeline.social_cdn_res_component_host", "https://promotion.pddpic.com/upload/timeline/");
        return configuration + str;
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialComponentService
    public String getSocialResourceAbsPath(String str) {
        return getCDNResourceAbsPath(str);
    }
}
