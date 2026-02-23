package com.xunmeng.pinduoduo.wallet.patternlock;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public String f25742a;
    public int b;
    public boolean c;
    private final com.xunmeng.pinduoduo.mmkv.a e;

    private String f() {
        return "PDD_WALLET_PATTERN_LOCK_LEFT_INPUT_TIMES" + com.aimi.android.common.auth.b.g();
    }

    public void d() {
        com.xunmeng.pinduoduo.mmkv.a aVar = this.e;
        if (aVar != null) {
            aVar.putInt(f(), this.b).commit();
        }
    }

    public j() {
        this.b = PatternLockHelper.patternLockMaxInputTimes;
        com.xunmeng.pinduoduo.mmkv.a a2 = com.xunmeng.pinduoduo.wallet.common.util.g.a();
        this.e = a2;
        if (a2 != null) {
            this.b = a2.getInt(f(), 5);
        }
    }
}
