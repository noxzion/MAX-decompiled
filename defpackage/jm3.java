package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class jm3 {
    public static final jm3 a;
    public static final jm3 b;
    public static final jm3 c;
    public static final /* synthetic */ jm3[] o;

    static {
        jm3 jm3Var = new jm3("CUSTOM", 0);
        a = jm3Var;
        jm3 jm3Var2 = new jm3("DEVICE", 1);
        jm3 jm3Var3 = new jm3("ONEME", 2);
        b = jm3Var3;
        jm3 jm3Var4 = new jm3("UNKNOWN", 3);
        c = jm3Var4;
        o = new jm3[]{jm3Var, jm3Var2, jm3Var3, jm3Var4};
    }

    public static jm3 valueOf(String str) {
        return (jm3) Enum.valueOf(jm3.class, str);
    }

    public static jm3[] values() {
        return (jm3[]) o.clone();
    }
}
