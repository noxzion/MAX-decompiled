package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ql3 {
    public static final ql3 a;
    public static final ql3 b;
    public static final /* synthetic */ ql3[] c;

    static {
        ql3 ql3Var = new ql3("CALL", 0);
        a = ql3Var;
        ql3 ql3Var2 = new ql3("CONTACT", 1);
        b = ql3Var2;
        c = new ql3[]{ql3Var, ql3Var2};
    }

    public static ql3 valueOf(String str) {
        return (ql3) Enum.valueOf(ql3.class, str);
    }

    public static ql3[] values() {
        return (ql3[]) c.clone();
    }
}
