package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class qm1 {
    public static final qm1 X;
    public static final /* synthetic */ qm1[] Y;
    public static final qm1 a;
    public static final qm1 b;
    public static final qm1 c;
    public static final qm1 o;

    static {
        qm1 qm1Var = new qm1("MIDDLE", 0);
        a = qm1Var;
        qm1 qm1Var2 = new qm1("SMALL", 1);
        b = qm1Var2;
        qm1 qm1Var3 = new qm1("PIP", 2);
        c = qm1Var3;
        qm1 qm1Var4 = new qm1("PREVIEW", 3);
        o = qm1Var4;
        qm1 qm1Var5 = new qm1("BIG_AVATAR", 4);
        X = qm1Var5;
        Y = new qm1[]{qm1Var, qm1Var2, qm1Var3, qm1Var4, qm1Var5};
    }

    public static qm1 valueOf(String str) {
        return (qm1) Enum.valueOf(qm1.class, str);
    }

    public static qm1[] values() {
        return (qm1[]) Y.clone();
    }
}
