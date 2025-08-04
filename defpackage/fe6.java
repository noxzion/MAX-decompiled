package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fe6 {
    public static final fe6 X;
    public static final fe6 Y;
    public static final /* synthetic */ fe6[] Z;
    public static final fe6 a;
    public static final fe6 b;
    public static final fe6 c;
    public static final fe6 o;

    static {
        fe6 fe6Var = new fe6("TIMEOUT", 0);
        a = fe6Var;
        fe6 fe6Var2 = new fe6("BUSY", 1);
        b = fe6Var2;
        fe6 fe6Var3 = new fe6("MISSED", 2);
        fe6 fe6Var4 = new fe6("REJECTED", 3);
        c = fe6Var4;
        fe6 fe6Var5 = new fe6("FAILED", 4);
        fe6 fe6Var6 = new fe6("HUNGUP", 5);
        o = fe6Var6;
        fe6 fe6Var7 = new fe6("CANCELED", 6);
        X = fe6Var7;
        fe6 fe6Var8 = new fe6("CALL_TIMEOUT", 7);
        fe6 fe6Var9 = new fe6("REMOVED", 8);
        fe6 fe6Var10 = new fe6("OBSOLETE_CLIENT", 9);
        Y = fe6Var10;
        Z = new fe6[]{fe6Var, fe6Var2, fe6Var3, fe6Var4, fe6Var5, fe6Var6, fe6Var7, fe6Var8, fe6Var9, fe6Var10};
    }

    public static fe6 valueOf(String str) {
        return (fe6) Enum.valueOf(fe6.class, str);
    }

    public static fe6[] values() {
        return (fe6[]) Z.clone();
    }
}
