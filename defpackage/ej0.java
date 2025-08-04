package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ej0 {
    public static final ej0 a;
    public static final ej0 b;
    public static final /* synthetic */ ej0[] c;

    static {
        ej0 ej0Var = new ej0("SQUARE", 0);
        a = ej0Var;
        ej0 ej0Var2 = new ej0("ORIGINAL", 1);
        b = ej0Var2;
        c = new ej0[]{ej0Var, ej0Var2};
    }

    public static ej0 valueOf(String str) {
        return (ej0) Enum.valueOf(ej0.class, str);
    }

    public static ej0[] values() {
        return (ej0[]) c.clone();
    }
}
