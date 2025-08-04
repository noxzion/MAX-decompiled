package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fj0 {
    public static final fj0 X;
    public static final /* synthetic */ fj0[] Y;
    public static final fj0 a;
    public static final fj0 b;
    public static final fj0 c;
    public static final fj0 o;

    static {
        fj0 fj0Var = new fj0("SMALLEST", 0);
        a = fj0Var;
        fj0 fj0Var2 = new fj0("SMALL", 1);
        b = fj0Var2;
        fj0 fj0Var3 = new fj0("MEDIUM", 2);
        c = fj0Var3;
        fj0 fj0Var4 = new fj0("BIG", 3);
        o = fj0Var4;
        fj0 fj0Var5 = new fj0("MAX", 4);
        X = fj0Var5;
        Y = new fj0[]{fj0Var, fj0Var2, fj0Var3, fj0Var4, fj0Var5};
    }

    public static fj0 valueOf(String str) {
        return (fj0) Enum.valueOf(fj0.class, str);
    }

    public static fj0[] values() {
        return (fj0[]) Y.clone();
    }
}
