package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ha3 {
    public static final /* synthetic */ ha3[] X;
    public static final ha3 a;
    public static final ha3 b;
    public static final ha3 c;
    public static final ha3 o;

    static {
        ha3 ha3Var = new ha3("ALWAYS_OVERRIDE", 0);
        a = ha3Var;
        ha3 ha3Var2 = new ha3("HIGH_PRIORITY_REQUIRED", 1);
        b = ha3Var2;
        ha3 ha3Var3 = new ha3("REQUIRED", 2);
        c = ha3Var3;
        ha3 ha3Var4 = new ha3("OPTIONAL", 3);
        o = ha3Var4;
        X = new ha3[]{ha3Var, ha3Var2, ha3Var3, ha3Var4};
    }

    public static ha3 valueOf(String str) {
        return (ha3) Enum.valueOf(ha3.class, str);
    }

    public static ha3[] values() {
        return (ha3[]) X.clone();
    }
}
