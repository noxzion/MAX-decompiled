package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class xh9 {
    public static final xh9 a;
    public static final xh9 b;
    public static final xh9 c;
    public static final /* synthetic */ xh9[] o;

    static {
        xh9 xh9Var = new xh9("GOOD", 0);
        a = xh9Var;
        xh9 xh9Var2 = new xh9("MEDIUM", 1);
        b = xh9Var2;
        xh9 xh9Var3 = new xh9("BAD", 2);
        c = xh9Var3;
        o = new xh9[]{xh9Var, xh9Var2, xh9Var3};
    }

    public static xh9 valueOf(String str) {
        return (xh9) Enum.valueOf(xh9.class, str);
    }

    public static xh9[] values() {
        return (xh9[]) o.clone();
    }
}
