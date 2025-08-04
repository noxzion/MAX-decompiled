package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class xfc {
    public static final xfc a;
    public static final xfc b;
    public static final /* synthetic */ xfc[] c;

    static {
        xfc xfcVar = new xfc("OVAL", 0);
        a = xfcVar;
        xfc xfcVar2 = new xfc("RECT", 1);
        b = xfcVar2;
        c = new xfc[]{xfcVar, xfcVar2};
    }

    public static xfc valueOf(String str) {
        return (xfc) Enum.valueOf(xfc.class, str);
    }

    public static xfc[] values() {
        return (xfc[]) c.clone();
    }
}
