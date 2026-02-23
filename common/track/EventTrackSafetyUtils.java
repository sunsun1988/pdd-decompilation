package com.xunmeng.pinduoduo.common.track;

import android.content.Context;
import android.content.ContextWrapper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.interfaces.c;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.basekit.a.b;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class EventTrackSafetyUtils {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class Builder implements IEventTrack.Builder<JsonElement> {
        private Context context;
        private final Map<String, String> eventData;
        private Fragment fragment;
        private FragmentType fragmentType;
        private Map<String, String> localExtra;
        private EventStat.Op op;
        private boolean realTime;
        private boolean secureReport;
        private String subOp;

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public IEventTrack.Builder realTime() {
            this.realTime = true;
            return this;
        }

        public Builder secureReport() {
            this.secureReport = true;
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder append(String str, int i) {
            this.eventData.put(str, String.valueOf(i));
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder append(String str, Object obj) {
            this.eventData.put(str, String.valueOf(obj));
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder append(String str, String str2) {
            this.eventData.put(str, str2);
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder append(String str, boolean z) {
            String str2;
            Map<String, String> map = this.eventData;
            if (z) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            map.put(str, str2);
            return this;
        }

        public Builder append(Map<String, String> map) {
            if (map != null) {
                this.eventData.putAll(map);
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder appendIf(boolean z, String str, String str2) {
            if (!z) {
                return this;
            }
            return appendSafely(str, str2);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder appendTrans(JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
            appendTrans("ad", jsonElement);
            appendTrans("p_rec", jsonElement2);
            appendTrans("p_search", jsonElement3);
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder appendTrans(String str, JsonElement jsonElement) {
            if (jsonElement != null && !TextUtils.isEmpty(str)) {
                String jsonElement2 = jsonElement.toString();
                if (!TextUtils.isEmpty(jsonElement2)) {
                    this.eventData.put(str, jsonElement2);
                }
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder click() {
            return op(EventStat.Op.CLICK);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder idx(int i) {
            this.eventData.put("idx", String.valueOf(i));
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder impr() {
            return op(EventStat.Op.IMPR);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder leftSlide() {
            return op(EventStat.Op.LEFT_SLIDE);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder listId(String str) {
            this.eventData.put("list_id", str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder mainSection() {
            return pageSection("main");
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public IEventTrack.Builder op(IEventTrack.Op op) {
            switch (AnonymousClass1.f13797a[op.ordinal()]) {
                case 1:
                    this.op = EventStat.Op.CLICK;
                    break;
                case 2:
                    this.op = EventStat.Op.EVENT;
                    break;
                case 3:
                    this.op = EventStat.Op.PV;
                    break;
                case 4:
                    this.op = EventStat.Op.PERF;
                    break;
                case 5:
                    this.op = EventStat.Op.IMPR;
                    break;
                case 6:
                    this.op = EventStat.Op.EPV;
                    break;
                case 7:
                    this.op = EventStat.Op.DBCLICK;
                    break;
                case 8:
                    this.op = EventStat.Op.CLICK_AD;
                    break;
                case 9:
                    this.op = EventStat.Op.IMPR_AD;
                    break;
                case 10:
                    this.op = EventStat.Op.PASTE;
                    break;
                case 11:
                    this.op = EventStat.Op.RIGHT_SLIDE;
                    break;
                case 12:
                    this.op = EventStat.Op.LEFT_SLIDE;
                    break;
                case 13:
                    this.op = EventStat.Op.UP_SLIDE;
                    break;
                case 14:
                    this.op = EventStat.Op.DOWN_SLIDE;
                    break;
                case 15:
                    this.op = EventStat.Op.PRESS;
                    break;
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder pageElSn(int i) {
            this.eventData.put("page_el_sn", String.valueOf(i));
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder pageElement(String str) {
            this.eventData.put("page_element", str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder pageSection(String str) {
            this.eventData.put("page_section", str);
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder rightSlide() {
            return op(EventStat.Op.RIGHT_SLIDE);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Map<String, String> track() {
            if (this.op == null && com.aimi.android.common.build.a.f883a) {
                throw new IllegalArgumentException("event track op is null");
            }
            EventWrapper wrap = EventWrapper.wrap(this.op, this.realTime);
            if (wrap != null) {
                wrap.subOp(this.subOp).secureReport(this.secureReport).localExtra(this.localExtra);
                Context context = this.context;
                if (context != null) {
                    EventTrackSafetyUtils.trackEvent(context, wrap, this.eventData);
                } else {
                    Fragment fragment = this.fragment;
                    if (fragment != null) {
                        EventTrackSafetyUtils.trackEvent(fragment, this.fragmentType, wrap, this.eventData);
                    }
                }
            }
            return this.eventData;
        }

        private Builder(Context context) {
            this.fragmentType = FragmentType.ROOT;
            this.eventData = new HashMap();
            this.context = context;
        }

        private Builder(Fragment fragment) {
            this.fragmentType = FragmentType.ROOT;
            this.eventData = new HashMap();
            this.fragment = fragment;
        }

        private Builder(Fragment fragment, FragmentType fragmentType) {
            this.fragmentType = FragmentType.ROOT;
            this.eventData = new HashMap();
            this.fragment = fragment;
            this.fragmentType = fragmentType;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder appendSafely(String str, Object obj) {
            if (!TextUtils.isEmpty(str) && obj != null) {
                this.eventData.put(str, String.valueOf(obj));
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder appendSafely(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.eventData.put(str, str2);
            }
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder pddId() {
            try {
                String digest = MD5Utils.digest(b.b().e());
                if (!TextUtils.isEmpty(digest)) {
                    this.eventData.put("pdd_id", digest.toLowerCase());
                }
            } catch (Throwable unused) {
            }
            return this;
        }

        /* synthetic */ Builder(Fragment fragment, FragmentType fragmentType, AnonymousClass1 anonymousClass1) {
            this(fragment, fragmentType);
        }

        /* synthetic */ Builder(Context context, AnonymousClass1 anonymousClass1) {
            this(context);
        }

        /* synthetic */ Builder(Fragment fragment, AnonymousClass1 anonymousClass1) {
            this(fragment);
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Map<String, String> getEventMap() {
            return this.eventData;
        }

        public Builder localExtra(Map<String, String> map) {
            this.localExtra = map;
            return this;
        }

        public Builder op(EventStat.Op op) {
            this.op = op;
            return this;
        }

        @Override // com.xunmeng.core.track.api.IEventTrack.Builder
        public Builder subOp(String str) {
            this.subOp = str;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum FragmentType {
        ROOT,
        CURRENT
    }

    private static Fragment findFragment(Fragment fragment) {
        Fragment eventDelegate = getEventDelegate(fragment, true);
        if (eventDelegate != null) {
            return eventDelegate;
        }
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment != null) {
            return findFragment(parentFragment);
        }
        return fragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13797a;

        static {
            int[] iArr = new int[IEventTrack.Op.values().length];
            f13797a = iArr;
            try {
                iArr[IEventTrack.Op.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13797a[IEventTrack.Op.EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13797a[IEventTrack.Op.PV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13797a[IEventTrack.Op.PERF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13797a[IEventTrack.Op.IMPR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13797a[IEventTrack.Op.EPV.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13797a[IEventTrack.Op.DBCLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13797a[IEventTrack.Op.CLICK_AD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13797a[IEventTrack.Op.IMPR_AD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13797a[IEventTrack.Op.PASTE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13797a[IEventTrack.Op.RIGHT_SLIDE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13797a[IEventTrack.Op.LEFT_SLIDE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13797a[IEventTrack.Op.UP_SLIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13797a[IEventTrack.Op.DOWN_SLIDE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13797a[IEventTrack.Op.PRESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public static Map<String, String> getContextInfo(Context context) {
        HashMap hashMap = new HashMap();
        if (context != null) {
            boolean z = context instanceof c;
            if (!z && (context instanceof ContextWrapper)) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                boolean z2 = contextWrapper.getBaseContext() instanceof c;
                if (z2) {
                    context = contextWrapper.getBaseContext();
                }
                z = z2;
            }
            if (z) {
                c cVar = (c) context;
                hashMap.putAll(cVar.getPageContext());
                hashMap.putAll(cVar.getReferPageContext());
                Map<String, String> passThroughContext = cVar.getPassThroughContext();
                if (passThroughContext != null) {
                    hashMap.putAll(passThroughContext);
                }
            }
        }
        return hashMap;
    }

    public static Map<String, String> getContextInfo(Fragment fragment) {
        HashMap hashMap = new HashMap();
        if (fragment instanceof c) {
            Fragment findFragment = findFragment(fragment);
            if (findFragment instanceof c) {
                c cVar = (c) findFragment;
                hashMap.putAll(cVar.getPageContext());
                hashMap.putAll(cVar.getReferPageContext());
                Map<String, String> passThroughContext = ((c) fragment).getPassThroughContext();
                if (passThroughContext != null) {
                    hashMap.putAll(passThroughContext);
                    return hashMap;
                }
                return hashMap;
            }
            return getContextInfo(fragment.getContext());
        }
        return hashMap;
    }

    private static Fragment getEventDelegate(Fragment fragment, boolean z) {
        if (!(fragment instanceof c)) {
            return null;
        }
        c eventTrackDelegate = ((c) fragment).getEventTrackDelegate();
        if (eventTrackDelegate instanceof Fragment) {
            if (eventTrackDelegate == fragment) {
                return fragment;
            }
            return getEventDelegate((Fragment) eventTrackDelegate, false);
        } else if (z) {
            return null;
        } else {
            return fragment;
        }
    }

    @Deprecated
    public static void trackError(Context context, int i, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("app_error_code", String.valueOf(i));
        ITracker.error().c(context).e(30526).g(map).l();
    }

    public static final void trackEvent(Context context, IEvent iEvent, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (context != null) {
            boolean z = context instanceof c;
            if (!z && (context instanceof ContextWrapper)) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                boolean z2 = contextWrapper.getBaseContext() instanceof c;
                if (z2) {
                    context = contextWrapper.getBaseContext();
                }
                z = z2;
            }
            if (z) {
                c cVar = (c) context;
                Map<String, String> pageContext = cVar.getPageContext();
                if (map == null) {
                    map = new HashMap<>();
                }
                if (pageContext != null) {
                    hashMap.putAll(pageContext);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073co", "0");
                }
                Map<String, String> referPageContext = cVar.getReferPageContext();
                if (referPageContext != null) {
                    hashMap.putAll(referPageContext);
                }
                Map<String, String> passThroughContext = cVar.getPassThroughContext();
                if (passThroughContext != null) {
                    hashMap.putAll(passThroughContext);
                }
            }
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        NewEventTrackerUtils.trackEvent(context, iEvent, hashMap);
    }

    public static void trackEvent(Context context, IEvent iEvent, Map<String, String> map, boolean z) {
        if (z) {
            trackEvent(context, EventWrapper.toAd(iEvent), map);
        } else {
            trackEvent(context, iEvent, map);
        }
    }

    public static void trackEvent(Fragment fragment, IEvent iEvent, Map<String, String> map) {
        trackEvent(fragment, FragmentType.ROOT, iEvent, map);
    }

    public static void trackEvent(Fragment fragment, IEvent iEvent, Map<String, String> map, boolean z) {
        if (z) {
            trackEvent(fragment, EventWrapper.toAd(iEvent), map);
        } else {
            trackEvent(fragment, iEvent, map);
        }
    }

    public static void trackEvent(Fragment fragment, FragmentType fragmentType, IEvent iEvent, Map<String, String> map) {
        Fragment fragment2;
        HashMap hashMap = new HashMap();
        if (fragment instanceof c) {
            if (fragmentType == FragmentType.ROOT) {
                fragment2 = findFragment(fragment);
            } else {
                fragment2 = fragment;
            }
            if (fragment2 instanceof c) {
                c cVar = (c) fragment2;
                Map<String, String> pageContext = cVar.getPageContext();
                if (pageContext != null) {
                    hashMap.putAll(pageContext);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073co", "0");
                }
                Map<String, String> referPageContext = cVar.getReferPageContext();
                if (referPageContext != null) {
                    hashMap.putAll(referPageContext);
                }
                Map<String, String> passThroughContext = ((c) fragment).getPassThroughContext();
                if (passThroughContext != null) {
                    hashMap.putAll(passThroughContext);
                }
                if (map != null) {
                    hashMap.putAll(map);
                }
                NewEventTrackerUtils.trackEvent(fragment.getContext(), iEvent, hashMap);
                return;
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            trackEvent(fragment.getContext(), iEvent, hashMap);
        }
    }

    public static Builder with(Context context) {
        return new Builder(context, (AnonymousClass1) null);
    }

    public static Builder with(Fragment fragment) {
        return new Builder(fragment, (AnonymousClass1) null);
    }

    public static Builder with(Fragment fragment, FragmentType fragmentType) {
        return new Builder(fragment, fragmentType, null);
    }
}
