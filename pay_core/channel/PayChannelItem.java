package com.xunmeng.pinduoduo.pay_core.channel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PayChannelItem {
    public int appId;
    public boolean defaultSelected;
    public boolean display;
    public boolean enable;
    public Content payContent;
    public Content paySubContent;
    public boolean signed;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Content {
        public String content;
        public CssVO cssVO;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CssVO {
        public String fontColor;
        public int fontSize;
    }
}
