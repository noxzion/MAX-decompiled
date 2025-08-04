package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class uqc {
    public static final uqc a;
    public static final uqc b;
    public static final uqc c;
    public static final /* synthetic */ uqc[] o;

    static {
        uqc uqcVar = new uqc("hash", 0);
        a = uqcVar;
        uqc uqcVar2 = new uqc("app-update-type", 1);
        b = uqcVar2;
        uqc uqcVar3 = new uqc("has-phone", 2);
        uqc uqcVar4 = new uqc("esia-verify-botId", 3);
        c = uqcVar4;
        o = new uqc[]{uqcVar, uqcVar2, uqcVar3, uqcVar4};
    }

    public static uqc valueOf(String str) {
        return (uqc) Enum.valueOf(uqc.class, str);
    }

    public static uqc[] values() {
        return (uqc[]) o.clone();
    }
}
