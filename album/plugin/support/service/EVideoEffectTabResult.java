package com.xunmeng.pinduoduo.album.plugin.support.service;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabResult;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EVideoEffectTabResult {

    /* renamed from: a  reason: collision with root package name */
    private List<EVideoEffectTabData> f6272a;

    public List<EVideoEffectTabData> getResult() {
        if (this.f6272a == null) {
            this.f6272a = new ArrayList(0);
        }
        return this.f6272a;
    }

    public EVideoEffectTabResult(VideoEffectTabResult videoEffectTabResult) {
        if (videoEffectTabResult.getResult() != null) {
            this.f6272a = new ArrayList();
            for (int i = 0; i < l.u(this.f6272a); i++) {
                this.f6272a.add(new EVideoEffectTabData((VideoEffectTabData) l.y(videoEffectTabResult.getResult(), i)));
            }
        }
    }
}
