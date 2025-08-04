package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class gs0 {
    public static final gs0 a;
    public static final gs0 b;
    public static final /* synthetic */ gs0[] c;

    static {
        gs0 gs0Var = new gs0("ACTIVE", 0);
        a = gs0Var;
        gs0 gs0Var2 = new gs0("INACTIVE", 1);
        b = gs0Var2;
        c = new gs0[]{gs0Var, gs0Var2};
    }

    public static gs0 valueOf(String str) {
        return (gs0) Enum.valueOf(gs0.class, str);
    }

    public static gs0[] values() {
        return (gs0[]) c.clone();
    }
}
