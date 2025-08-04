package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class fh1 {
    public static final fh1 a;
    public static final fh1 b;
    public static final fh1 c;
    public static final /* synthetic */ fh1[] o;

    static {
        fh1 fh1Var = new fh1("LOW", 0);
        a = fh1Var;
        fh1 fh1Var2 = new fh1("MIDDLE", 1);
        b = fh1Var2;
        fh1 fh1Var3 = new fh1("HIGH", 2);
        c = fh1Var3;
        o = new fh1[]{fh1Var, fh1Var2, fh1Var3};
    }

    public static fh1 valueOf(String str) {
        return (fh1) Enum.valueOf(fh1.class, str);
    }

    public static fh1[] values() {
        return (fh1[]) o.clone();
    }
}
