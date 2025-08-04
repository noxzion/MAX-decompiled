package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class g10 {
    public static final g10 X;
    public static final /* synthetic */ g10[] Y;
    public static final g10 a;
    public static final g10 b;
    public static final g10 c;
    public static final g10 o;

    static {
        g10 g10Var = new g10("NOT_LOADED", 0);
        a = g10Var;
        g10 g10Var2 = new g10("CANCELLED", 1);
        b = g10Var2;
        g10 g10Var3 = new g10("LOADED", 2);
        c = g10Var3;
        g10 g10Var4 = new g10("ERROR", 3);
        o = g10Var4;
        g10 g10Var5 = new g10("LOADING", 4);
        X = g10Var5;
        Y = new g10[]{g10Var, g10Var2, g10Var3, g10Var4, g10Var5};
    }

    public static g10 valueOf(String str) {
        return (g10) Enum.valueOf(g10.class, str);
    }

    public static g10[] values() {
        return (g10[]) Y.clone();
    }

    public final boolean a() {
        return this == b;
    }

    public final boolean b() {
        return this == o;
    }

    public final boolean c() {
        return this == c;
    }

    public final boolean d() {
        return this == X;
    }

    public final boolean e() {
        return this == a;
    }
}
