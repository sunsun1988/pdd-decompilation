package com.xunmeng.pinduoduo.pdddiinterface.network;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ResponseCode {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum ErrorCode {
        kECOK(0),
        kECLocalNoNet(-1),
        kECLocalCancel(-2),
        kECLocalClear(-3),
        kECLocalReset(-4),
        kECLocalInvalidParam(-5),
        kECLocalException(-6),
        kECLocalTaskAlreadyRunningWhenStart(-10),
        kECLocalTaskAlreadyWaitingWhenStart(-11),
        kECLocalTaskNotExistWhenCancel(-12),
        kECLocalTaskNotRunningWhenPause(-20),
        kECLocalTaskNotPauseWhenResume(-21),
        kECLocalTaskTimeout(-30),
        kECLocalFirstTimeout(-31),
        kECLocalPkgPkgTimeout(-32),
        kECLocalReadWriteTimeout(-33),
        kECDnsEmptyIP(-10010),
        kECSocketShutdown(-10090),
        kECHttpRedirectTooMuch(-20001),
        kECHttpRedirectInvalidUrl(-20002),
        kECHttpPackError(-20003),
        kECFileOpenFileFailed(-30001),
        kECOther(-90001);
        
        private int value;

        ErrorCode() {
            this(Counter.nextValue);
        }

        ErrorCode(int i) {
            this.value = i;
            int unused = Counter.nextValue = i + 1;
        }

        /* compiled from: Pdd */
        /* loaded from: classes.dex */
        private static class Counter implements Serializable {
            private static int nextValue;

            private Counter() {
            }
        }

        public int value() {
            return this.value;
        }
    }
}
