package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class cm1 {
    public static final cm1 a;
    public static final cm1 b;
    public static final /* synthetic */ cm1[] c;

    static {
        cm1 cm1Var = new cm1("NEGATIVE_POSITIVE", 0);
        a = cm1Var;
        cm1 cm1Var2 = new cm1("NEUTRAL_POSITIVE", 1);
        b = cm1Var2;
        c = new cm1[]{cm1Var, cm1Var2};
    }

    public static cm1 valueOf(String str) {
        return (cm1) Enum.valueOf(cm1.class, str);
    }

    public static cm1[] values() {
        return (cm1[]) c.clone();
    }
}
