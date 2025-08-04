package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ts1 {
    public static final ts1 X;
    public static final ts1 Y;
    public static final ts1 Z;
    public static final ts1 a;
    public static final ts1 b;
    public static final ts1 c;
    public static final ts1 o;
    public static final /* synthetic */ ts1[] w0;

    static {
        ts1 ts1Var = new ts1("UNKNOWN", 0);
        a = ts1Var;
        ts1 ts1Var2 = new ts1("INACTIVE", 1);
        b = ts1Var2;
        ts1 ts1Var3 = new ts1("SCANNING", 2);
        c = ts1Var3;
        ts1 ts1Var4 = new ts1("PASSIVE_FOCUSED", 3);
        o = ts1Var4;
        ts1 ts1Var5 = new ts1("PASSIVE_NOT_FOCUSED", 4);
        X = ts1Var5;
        ts1 ts1Var6 = new ts1("LOCKED_FOCUSED", 5);
        Y = ts1Var6;
        ts1 ts1Var7 = new ts1("LOCKED_NOT_FOCUSED", 6);
        Z = ts1Var7;
        w0 = new ts1[]{ts1Var, ts1Var2, ts1Var3, ts1Var4, ts1Var5, ts1Var6, ts1Var7};
    }

    public static ts1 valueOf(String str) {
        return (ts1) Enum.valueOf(ts1.class, str);
    }

    public static ts1[] values() {
        return (ts1[]) w0.clone();
    }
}
