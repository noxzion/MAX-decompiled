package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c10 {
    public static final c10 a;
    public static final c10 b;
    public static final c10 c;
    public static final /* synthetic */ c10[] o;

    static {
        c10 c10Var = new c10("DEFAULT", 0);
        a = c10Var;
        c10 c10Var2 = new c10("PROCESSING", 1);
        b = c10Var2;
        c10 c10Var3 = new c10("PROCESSED", 2);
        c = c10Var3;
        o = new c10[]{c10Var, c10Var2, c10Var3};
    }

    public static c10 valueOf(String str) {
        return (c10) Enum.valueOf(c10.class, str);
    }

    public static c10[] values() {
        return (c10[]) o.clone();
    }
}
