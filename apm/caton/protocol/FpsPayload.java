package com.xunmeng.pinduoduo.apm.caton.protocol;

import com.xunmeng.pinduoduo.apm.caton.FpsAndDropFrameInfo;
import com.xunmeng.pinduoduo.apm.common.protocol.ExtraInfo;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FpsPayload {
    private List<FpsAndDropFrameInfo> dataInfo;
    private ExtraInfo extraInfo;
    private Map<String, String> otherData;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        FpsPayload f6526a = new FpsPayload();

        public static a b() {
            return new a();
        }

        public a c(List<FpsAndDropFrameInfo> list) {
            this.f6526a.dataInfo = list;
            return this;
        }

        public a d(ExtraInfo extraInfo) {
            this.f6526a.extraInfo = extraInfo;
            return this;
        }

        public a e(Map<String, String> map) {
            this.f6526a.otherData = map;
            return this;
        }

        private a() {
        }

        public FpsPayload f() {
            return this.f6526a;
        }
    }
}
