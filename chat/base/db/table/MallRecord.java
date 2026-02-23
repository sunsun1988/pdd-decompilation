package com.xunmeng.pinduoduo.chat.base.db.table;

import com.orm.dsl.Column;
import com.orm.dsl.Table;
import com.orm.e;

/* compiled from: Pdd */
@Table(name = "t_mall", primary = false)
/* loaded from: classes3.dex */
public class MallRecord extends e {
    @Column(name = "s_2")
    private String data2;
    @Column(name = "s_3")
    private String data3;
    @Column(name = "l_0")
    private long data4;
    @Column(name = "l_1")
    private long data5;
    @Column(name = "i_0")
    private int data6;
    @Column(name = "i_1")
    private int data7;
    @Column(name = "s_0")
    public String extInfo;
    @Column(name = "s_1")
    public String functionControl;
    @Column(name = "mall_avatar")
    public String mallAvatar;
    @Column(name = "mall_id", notNull = true, unique = true)
    public String mallId;
    @Column(name = "mall_name")
    public String mallName;

    public void setData2(String str) {
        this.data2 = str;
    }

    public void setData3(String str) {
        this.data3 = str;
    }

    public void setData4(long j) {
        this.data4 = j;
    }

    public void setData5(long j) {
        this.data5 = j;
    }

    public void setData6(int i) {
        this.data6 = i;
    }

    public void setData7(int i) {
        this.data7 = i;
    }

    public String getData2() {
        return this.data2;
    }

    public String getData3() {
        return this.data3;
    }

    public long getData4() {
        return this.data4;
    }

    public long getData5() {
        return this.data5;
    }

    public int getData6() {
        return this.data6;
    }

    public int getData7() {
        return this.data7;
    }
}
