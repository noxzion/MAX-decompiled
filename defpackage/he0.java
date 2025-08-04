package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class he0 {
    public static final he0 a;
    public static final he0 b;
    public static final /* synthetic */ he0[] c;

    static {
        he0 he0Var = new he0("EXPONENTIAL", 0);
        a = he0Var;
        he0 he0Var2 = new he0("LINEAR", 1);
        b = he0Var2;
        c = new he0[]{he0Var, he0Var2};
    }

    public static he0 valueOf(String str) {
        return (he0) Enum.valueOf(he0.class, str);
    }

    public static he0[] values() {
        return (he0[]) c.clone();
    }
}
