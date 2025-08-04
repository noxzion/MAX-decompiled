package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class pu3 {
    public static final pu3 a;
    public static final pu3 b;
    public static final pu3 c;
    public static final /* synthetic */ pu3[] o;

    static {
        pu3 pu3Var = new pu3("COROUTINE_SUSPENDED", 0);
        a = pu3Var;
        pu3 pu3Var2 = new pu3("UNDECIDED", 1);
        b = pu3Var2;
        pu3 pu3Var3 = new pu3("RESUMED", 2);
        c = pu3Var3;
        o = new pu3[]{pu3Var, pu3Var2, pu3Var3};
    }

    public static pu3 valueOf(String str) {
        return (pu3) Enum.valueOf(pu3.class, str);
    }

    public static pu3[] values() {
        return (pu3[]) o.clone();
    }
}
