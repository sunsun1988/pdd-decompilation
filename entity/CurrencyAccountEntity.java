package com.xunmeng.pinduoduo.entity;

import com.pushsdk.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CurrencyAccountEntity {
    private String ali_pay_account;
    private String ali_pay_name;
    private String bank_card_name;
    private String bank_card_no;
    private String bank_no;
    private int play_money_pattern;

    public String toString() {
        return "CurrencyAccountEntity{play_money_pattern=" + this.play_money_pattern + ", ali_pay_account='" + this.ali_pay_account + "', ali_pay_name='" + this.ali_pay_name + "', bank_card_name='" + this.bank_card_name + "', bank_card_no='" + this.bank_card_no + "', bank_no='" + this.bank_no + "'}";
    }

    public CurrencyAccountEntity(int i, String str, String str2, String str3, String str4, String str5) {
        this.play_money_pattern = 0;
        this.ali_pay_account = a.d;
        this.ali_pay_name = a.d;
        this.bank_card_no = a.d;
        this.bank_card_name = a.d;
        this.bank_no = a.d;
        this.play_money_pattern = i;
        this.ali_pay_account = str;
        this.ali_pay_name = str2;
        this.bank_card_name = str3;
        this.bank_card_no = str4;
        this.bank_no = str5;
    }

    public void setAli_pay_account(String str) {
        this.ali_pay_account = str;
    }

    public void setAli_pay_name(String str) {
        this.ali_pay_name = str;
    }

    public void setBank_card_name(String str) {
        this.bank_card_name = str;
    }

    public void setBank_card_no(String str) {
        this.bank_card_no = str;
    }

    public void setBank_no(String str) {
        this.bank_no = str;
    }

    public void setPlay_money_pattern(int i) {
        this.play_money_pattern = i;
    }

    public String getAli_pay_account() {
        return this.ali_pay_account;
    }

    public String getAli_pay_name() {
        return this.ali_pay_name;
    }

    public String getBank_card_name() {
        return this.bank_card_name;
    }

    public String getBank_card_no() {
        return this.bank_card_no;
    }

    public String getBank_no() {
        return this.bank_no;
    }

    public int getPlay_money_pattern() {
        return this.play_money_pattern;
    }
}
