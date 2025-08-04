package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class rt7 {
    public static final /* synthetic */ rt7[] X;
    public static final rt7 a;
    public static final rt7 b;
    public static final rt7 c;
    public static final rt7 o;

    static {
        rt7 rt7Var = new rt7("ACTIVE_SMALL", 0);
        a = rt7Var;
        rt7 rt7Var2 = new rt7("ACTIVE_BIG", 1);
        b = rt7Var2;
        rt7 rt7Var3 = new rt7("PASSIVE_SMALL", 2);
        c = rt7Var3;
        rt7 rt7Var4 = new rt7("PASSIVE_BIG", 3);
        o = rt7Var4;
        X = new rt7[]{rt7Var, rt7Var2, rt7Var3, rt7Var4};
    }

    public static rt7 valueOf(String str) {
        return (rt7) Enum.valueOf(rt7.class, str);
    }

    public static rt7[] values() {
        return (rt7[]) X.clone();
    }
}
