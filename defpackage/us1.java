package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class us1 {
    public static final us1 X;
    public static final /* synthetic */ us1[] Y;
    public static final us1 a;
    public static final us1 b;
    public static final us1 c;
    public static final us1 o;

    static {
        us1 us1Var = new us1("UNKNOWN", 0);
        a = us1Var;
        us1 us1Var2 = new us1("INACTIVE", 1);
        b = us1Var2;
        us1 us1Var3 = new us1("METERING", 2);
        c = us1Var3;
        us1 us1Var4 = new us1("CONVERGED", 3);
        o = us1Var4;
        us1 us1Var5 = new us1("LOCKED", 4);
        X = us1Var5;
        Y = new us1[]{us1Var, us1Var2, us1Var3, us1Var4, us1Var5};
    }

    public static us1 valueOf(String str) {
        return (us1) Enum.valueOf(us1.class, str);
    }

    public static us1[] values() {
        return (us1[]) Y.clone();
    }
}
