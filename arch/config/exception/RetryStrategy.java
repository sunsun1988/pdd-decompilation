package com.xunmeng.pinduoduo.arch.config.exception;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RetryStrategy {

    /* renamed from: a  reason: collision with root package name */
    public StrategyCode f8159a;
    String b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum StrategyCode {
        NO_MORE,
        SLEEP
    }

    public static RetryStrategy c(StrategyCode strategyCode) {
        return new RetryStrategy(strategyCode, null);
    }

    public static RetryStrategy d() {
        return new RetryStrategy(StrategyCode.NO_MORE, null);
    }

    private RetryStrategy(StrategyCode strategyCode, String str) {
        this.f8159a = strategyCode;
        this.b = str;
    }
}
