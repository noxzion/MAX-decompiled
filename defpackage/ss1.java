package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ss1 {
    public static final ss1 X;
    public static final ss1 Y;
    public static final /* synthetic */ ss1[] Z;
    public static final ss1 a;
    public static final ss1 b;
    public static final ss1 c;
    public static final ss1 o;

    static {
        ss1 ss1Var = new ss1("UNKNOWN", 0);
        a = ss1Var;
        ss1 ss1Var2 = new ss1("INACTIVE", 1);
        b = ss1Var2;
        ss1 ss1Var3 = new ss1("SEARCHING", 2);
        c = ss1Var3;
        ss1 ss1Var4 = new ss1("FLASH_REQUIRED", 3);
        o = ss1Var4;
        ss1 ss1Var5 = new ss1("CONVERGED", 4);
        X = ss1Var5;
        ss1 ss1Var6 = new ss1("LOCKED", 5);
        Y = ss1Var6;
        Z = new ss1[]{ss1Var, ss1Var2, ss1Var3, ss1Var4, ss1Var5, ss1Var6};
    }

    public static ss1 valueOf(String str) {
        return (ss1) Enum.valueOf(ss1.class, str);
    }

    public static ss1[] values() {
        return (ss1[]) Z.clone();
    }
}
