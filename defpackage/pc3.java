package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class pc3 {
    public static final pc3 a;
    public static final pc3 b;
    public static final /* synthetic */ pc3[] c;

    static {
        pc3 pc3Var = new pc3("POSITIVE", 0);
        a = pc3Var;
        pc3 pc3Var2 = new pc3("NEGATIVE", 1);
        b = pc3Var2;
        c = new pc3[]{pc3Var, pc3Var2};
    }

    public static pc3 valueOf(String str) {
        return (pc3) Enum.valueOf(pc3.class, str);
    }

    public static pc3[] values() {
        return (pc3[]) c.clone();
    }
}
