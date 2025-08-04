package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t36 {
    public static final t36 a;
    public static final t36 b;
    public static final t36 c;
    public static final /* synthetic */ t36[] o;

    static {
        t36 t36Var = new t36("UNKNOWN", 0);
        a = t36Var;
        t36 t36Var2 = new t36("DEFAULT", 1);
        b = t36Var2;
        t36 t36Var3 = new t36("YUV", 2);
        c = t36Var3;
        o = new t36[]{t36Var, t36Var2, t36Var3};
    }

    public static t36 valueOf(String str) {
        return (t36) Enum.valueOf(t36.class, str);
    }

    public static t36[] values() {
        return (t36[]) o.clone();
    }
}
