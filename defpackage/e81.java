package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e81 {
    public static final e81 a;
    public static final e81 b;
    public static final /* synthetic */ e81[] c;

    static {
        e81 e81Var = new e81("NONE", 0);
        a = e81Var;
        e81 e81Var2 = new e81("CALL", 1);
        b = e81Var2;
        c = new e81[]{e81Var, e81Var2};
    }

    public static e81 valueOf(String str) {
        return (e81) Enum.valueOf(e81.class, str);
    }

    public static e81[] values() {
        return (e81[]) c.clone();
    }
}
