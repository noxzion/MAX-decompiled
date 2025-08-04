package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ns1 {
    public static final ns1 a;
    public static final ns1 b;
    public static final ns1 c;
    public static final /* synthetic */ ns1[] o;

    static {
        ns1 ns1Var = new ns1("OFF", 0);
        a = ns1Var;
        ns1 ns1Var2 = new ns1("ON", 1);
        b = ns1Var2;
        ns1 ns1Var3 = new ns1("AUTO", 2);
        c = ns1Var3;
        o = new ns1[]{ns1Var, ns1Var2, ns1Var3, new ns1("TORCH", 3)};
    }

    public static ns1 valueOf(String str) {
        return (ns1) Enum.valueOf(ns1.class, str);
    }

    public static ns1[] values() {
        return (ns1[]) o.clone();
    }
}
