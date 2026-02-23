package com.xunmeng.pinduoduo.adapter_sdk.track;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.google.gson.JsonElement;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements IBotEventTrack {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements IBotEventTrack.Builder<JsonElement> {

        /* renamed from: a  reason: collision with root package name */
        IEventTrack.Builder f6069a;

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder append(String str, int i) {
            this.f6069a.append(str, i);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder append(String str, Object obj) {
            this.f6069a.append(str, obj);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder append(String str, String str2) {
            this.f6069a.append(str, str2);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder append(String str, boolean z) {
            this.f6069a.append(str, z);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder appendIf(boolean z, String str, String str2) {
            this.f6069a.appendIf(z, str, str2);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder appendSafely(String str, Object obj) {
            this.f6069a.appendSafely(str, obj);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder appendSafely(String str, String str2) {
            this.f6069a.append(str, str2);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        /* renamed from: b */
        public IBotEventTrack.Builder appendTrans(String str, JsonElement jsonElement) {
            this.f6069a.appendTrans(str, jsonElement);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        /* renamed from: c */
        public IBotEventTrack.Builder appendTrans(JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
            this.f6069a.appendTrans(jsonElement, jsonElement2, jsonElement3);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder click() {
            this.f6069a.click();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public Map<String, String> getEventMap() {
            return this.f6069a.getEventMap();
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder idx(int i) {
            this.f6069a.idx(i);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder impr() {
            this.f6069a.impr();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder leftSlide() {
            this.f6069a.leftSlide();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder listId(String str) {
            this.f6069a.listId(str);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder mainSection() {
            return pageSection("main");
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder op(IBotEventTrack.Op op) {
            switch (AnonymousClass1.f6068a[op.ordinal()]) {
                case 1:
                    this.f6069a.op(IEventTrack.Op.CLICK);
                    break;
                case 2:
                    this.f6069a.op(IEventTrack.Op.EVENT);
                    break;
                case 3:
                    this.f6069a.op(IEventTrack.Op.PV);
                    break;
                case 4:
                    this.f6069a.op(IEventTrack.Op.PERF);
                    break;
                case 5:
                    this.f6069a.op(IEventTrack.Op.IMPR);
                    break;
                case 6:
                    this.f6069a.op(IEventTrack.Op.EPV);
                    break;
                case 7:
                    this.f6069a.op(IEventTrack.Op.DBCLICK);
                    break;
                case 8:
                    this.f6069a.op(IEventTrack.Op.CLICK_AD);
                    break;
                case 9:
                    this.f6069a.op(IEventTrack.Op.IMPR_AD);
                    break;
                case 10:
                    this.f6069a.op(IEventTrack.Op.PASTE);
                    break;
                case 11:
                    this.f6069a.op(IEventTrack.Op.RIGHT_SLIDE);
                    break;
                case 12:
                    this.f6069a.op(IEventTrack.Op.LEFT_SLIDE);
                    break;
                case 13:
                    this.f6069a.op(IEventTrack.Op.UP_SLIDE);
                    break;
                case 14:
                    this.f6069a.op(IEventTrack.Op.DOWN_SLIDE);
                    break;
                case 15:
                    this.f6069a.op(IEventTrack.Op.PRESS);
                    break;
            }
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder pageElSn(int i) {
            this.f6069a.pageElSn(i);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder pageElement(String str) {
            this.f6069a.pageElement(str);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder pageSection(String str) {
            this.f6069a.pageSection(str);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder pddId() {
            this.f6069a.pddId();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder realTime() {
            this.f6069a.realTime();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder rightSlide() {
            this.f6069a.rightSlide();
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public IBotEventTrack.Builder subOp(String str) {
            this.f6069a.subOp(str);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack.Builder
        public Map<String, String> track() {
            return this.f6069a.track();
        }

        public a(Context context) {
            this.f6069a = ITracker.event().with(context);
        }

        public a(Fragment fragment) {
            this.f6069a = ITracker.event().with(fragment);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.adapter_sdk.track.c$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6068a;

        static {
            int[] iArr = new int[IBotEventTrack.Op.values().length];
            f6068a = iArr;
            try {
                iArr[IBotEventTrack.Op.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6068a[IBotEventTrack.Op.EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6068a[IBotEventTrack.Op.PV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6068a[IBotEventTrack.Op.PERF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6068a[IBotEventTrack.Op.IMPR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6068a[IBotEventTrack.Op.EPV.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6068a[IBotEventTrack.Op.DBCLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6068a[IBotEventTrack.Op.CLICK_AD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6068a[IBotEventTrack.Op.IMPR_AD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6068a[IBotEventTrack.Op.PASTE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6068a[IBotEventTrack.Op.RIGHT_SLIDE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6068a[IBotEventTrack.Op.LEFT_SLIDE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6068a[IBotEventTrack.Op.UP_SLIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6068a[IBotEventTrack.Op.DOWN_SLIDE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6068a[IBotEventTrack.Op.PRESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack
    /* renamed from: a */
    public a with(Context context) {
        return new a(context);
    }

    @Override // com.xunmeng.pinduoduo.adapter_sdk.track.IBotEventTrack
    /* renamed from: b */
    public a with(Fragment fragment) {
        return new a(fragment);
    }
}
