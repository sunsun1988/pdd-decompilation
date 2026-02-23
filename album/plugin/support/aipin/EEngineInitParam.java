package com.xunmeng.pinduoduo.album.plugin.support.aipin;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.pushsdk.a;
import com.xunmeng.effect.aipin_wrapper.External;
import com.xunmeng.effect.aipin_wrapper.core.AipinDefinition;
import com.xunmeng.effect.aipin_wrapper.core.EngineInitParam;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EEngineInitParam {

    /* renamed from: a  reason: collision with root package name */
    private int f6215a;
    private String b;
    private int c;
    private String d = a.d;
    private String e;
    private EAipinAiMode f;
    private List<String> g;
    private final boolean h;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class Builder {
        public EAipinAiMode f;

        /* renamed from: a  reason: collision with root package name */
        public int f6216a = 0;
        public String b = a.d;
        public int c = 0;
        private String d = a.d;
        public String e = a.d;
        public List<String> g = new ArrayList();
        public boolean h = true;

        public static Builder builder() {
            return new Builder();
        }

        public EEngineInitParam build() {
            return new EEngineInitParam(this);
        }

        public Builder setBiztype(String str) {
            this.e = External.Holder.impl.getEffectBizFromBusinessID(str);
            return this;
        }

        public Builder setAlgoType(int i) {
            this.f6216a = i;
            return this;
        }

        public Builder setImmediateDownload(boolean z) {
            this.h = z;
            return this;
        }

        public Builder setModelId(String str) {
            this.b = str;
            return this;
        }

        public Builder setModelIdList(List<String> list) {
            this.g = list;
            return this;
        }

        @Deprecated
        public Builder setModelParam(String str) {
            this.d = str;
            return this;
        }

        public Builder setRunningMode(EAipinAiMode eAipinAiMode) {
            this.f = eAipinAiMode;
            return this;
        }

        public Builder setSceneId(int i) {
            this.c = i;
            return this;
        }
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("algoType", this.f6215a);
            jSONObject.put("algoName", AipinDefinition.EngineType.formatAlgoType(this.f6215a));
            jSONObject.put("modelId", this.b);
            jSONObject.put("sceneId", this.c);
            jSONObject.put("modelList", this.g);
            jSONObject.put("biztype", this.e);
            jSONObject.put("immediateDownload", this.h);
            EAipinAiMode eAipinAiMode = this.f;
            if (eAipinAiMode != null) {
                jSONObject.put("aiMode", eAipinAiMode.value);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject.toString();
    }

    public EEngineInitParam(Builder builder) {
        this.b = a.d;
        this.c = 0;
        this.e = a.d;
        this.g = new ArrayList();
        this.f6215a = builder.f6216a;
        this.b = builder.b;
        this.c = builder.c;
        this.e = builder.e;
        this.g = builder.g;
        this.h = builder.h;
        if (this.f6215a == 2) {
            this.b = (String) l.h(AipinDefinition.SegmentModelLibrary.SCENE_MODEL_TABLE, Integer.valueOf(builder.c));
        }
        this.f = builder.f;
    }

    public EngineInitParam toEngineInitParam() {
        return EngineInitParam.Builder.builder().setAlgoType(this.f6215a).setModelId(this.b).setSceneId(this.c).setBiztype(this.e).setModelIdList(this.g).setImmediateDownload(this.h).build();
    }

    public String toString() {
        return toJsonString();
    }

    public int getAlgoType() {
        return this.f6215a;
    }

    public String getBiztype() {
        return this.e;
    }

    @Deprecated
    public String getModelParam() {
        return this.d;
    }

    public int getSceneId() {
        return this.c;
    }

    public boolean isImmediateDownload() {
        return this.h;
    }
}
