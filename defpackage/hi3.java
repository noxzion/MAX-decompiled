package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class hi3 {
    public static final /* synthetic */ hi3[] X;
    public static final hi3 a;
    public static final hi3 b;
    public static final hi3 c;
    public static final hi3 o;

    static {
        hi3 hi3Var = new hi3("CUSTOM", 0);
        a = hi3Var;
        hi3 hi3Var2 = new hi3("DEVICE", 1);
        b = hi3Var2;
        hi3 hi3Var3 = new hi3("ONEME", 2);
        c = hi3Var3;
        hi3 hi3Var4 = new hi3("UNKNOWN", 3);
        o = hi3Var4;
        X = new hi3[]{hi3Var, hi3Var2, hi3Var3, hi3Var4};
    }

    public static hi3 valueOf(String str) {
        return (hi3) Enum.valueOf(hi3.class, str);
    }

    public static hi3[] values() {
        return (hi3[]) X.clone();
    }
}
