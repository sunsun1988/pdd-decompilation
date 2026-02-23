package com.xunmeng.pinduoduo.arch.vita.model;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ComponentData implements Serializable {
    private String compName = com.pushsdk.a.d;
    private boolean isBackup = false;
    private boolean isCompValid = false;
    private int backupType = BackupType.TYPE_INVALID.value;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum BackupType {
        TYPE_INVALID(0),
        TYPE_FLAT(1),
        TYPE_COMPRESS(2);
        
        private final int value;

        BackupType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public String toString() {
        return "ComponentData{compName='" + this.compName + "', isBackup=" + this.isBackup + ", isCompValid=" + this.isCompValid + ", backupType=" + this.backupType + '}';
    }

    public int getBackupType() {
        return this.backupType;
    }

    public String getCompName() {
        return this.compName;
    }

    public boolean isBackup() {
        return this.isBackup;
    }

    public boolean isCompValid() {
        return this.isCompValid;
    }

    public void setBackup(boolean z) {
        this.isBackup = z;
    }

    public void setBackupType(int i) {
        this.backupType = i;
    }

    public void setCompName(String str) {
        this.compName = str;
    }

    public void setCompValid(boolean z) {
        this.isCompValid = z;
    }
}
