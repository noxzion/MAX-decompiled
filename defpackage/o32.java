package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o32 {
    public static final o32 X;
    public static final /* synthetic */ o32[] Y;
    public static final o32 a;
    public static final o32 b;
    public static final o32 c;
    public static final o32 o;

    static {
        o32 o32Var = new o32("NONE", 0);
        a = o32Var;
        o32 o32Var2 = new o32("IN_PROGRESS", 1);
        b = o32Var2;
        o32 o32Var3 = new o32("SENT", 2);
        c = o32Var3;
        o32 o32Var4 = new o32("READ", 3);
        o = o32Var4;
        o32 o32Var5 = new o32("ERROR", 4);
        X = o32Var5;
        Y = new o32[]{o32Var, o32Var2, o32Var3, o32Var4, o32Var5};
    }

    public static o32 valueOf(String str) {
        return (o32) Enum.valueOf(o32.class, str);
    }

    public static o32[] values() {
        return (o32[]) Y.clone();
    }
}
