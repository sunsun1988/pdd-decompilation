package com.xunmeng.pinduoduo.appinit.annotations;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum PROCESS {
    ALL("all"),
    MAIN("main"),
    TITAN("titan"),
    LIFECYCLE("lifecycle"),
    PATCH("patch"),
    SUPPORT("support"),
    DEXOPT("dexopt"),
    ASSISTS("assists"),
    XG_SERVICE_V4("xg_service_v4"),
    IME("ime"),
    THIRD_PARTY_WEB_PROCESS("third_party_web_process");
    
    private final String name;

    public boolean include(PROCESS process) {
        if (this != process && this != ALL) {
            return false;
        }
        return true;
    }

    PROCESS(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
