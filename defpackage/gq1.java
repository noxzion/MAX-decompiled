package defpackage;

/* loaded from: classes2.dex */
public enum gq1 implements hq1 {
    CHAT_HEAD("CHAT_HEAD"),
    PROFILE("PROFILE"),
    ATTACH("ATTACH"),
    HISTORY("HISTORY"),
    CALL_CONTACT("CALL_CONTACT"),
    CONTACT("CONTACT"),
    RECALL("RECALL");

    public final String a;

    gq1(String str) {
        this.a = str;
    }

    @Override // defpackage.hq1
    public final String a() {
        return this.a;
    }
}
