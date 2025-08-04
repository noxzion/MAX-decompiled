package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class a35 {
    public static final /* synthetic */ a35[] X;
    public static final a35 a;
    public static final a35 b;
    public static final a35 c;
    public static final a35 o;

    static {
        a35 a35Var = new a35("REPLACE", 0);
        a = a35Var;
        a35 a35Var2 = new a35("KEEP", 1);
        b = a35Var2;
        a35 a35Var3 = new a35("APPEND", 2);
        c = a35Var3;
        a35 a35Var4 = new a35("APPEND_OR_REPLACE", 3);
        o = a35Var4;
        X = new a35[]{a35Var, a35Var2, a35Var3, a35Var4};
    }

    public static a35 valueOf(String str) {
        return (a35) Enum.valueOf(a35.class, str);
    }

    public static a35[] values() {
        return (a35[]) X.clone();
    }
}
