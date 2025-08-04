package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class yq4 {
    public static final yq4 X;
    public static final yq4 Y;
    public static final /* synthetic */ yq4[] Z;
    public static final yq4 a;
    public static final yq4 b;
    public static final yq4 c;
    public static final yq4 o;

    static {
        yq4 yq4Var = new yq4("MEDIUM", 0);
        a = yq4Var;
        yq4 yq4Var2 = new yq4("LARGE", 1);
        b = yq4Var2;
        yq4 yq4Var3 = new yq4("XLARGE", 2);
        c = yq4Var3;
        yq4 yq4Var4 = new yq4("XXLARGE", 3);
        o = yq4Var4;
        yq4 yq4Var5 = new yq4("XXXLARGE", 4);
        X = yq4Var5;
        yq4 yq4Var6 = new yq4("XXXXLARGE", 5);
        Y = yq4Var6;
        Z = new yq4[]{yq4Var, yq4Var2, yq4Var3, yq4Var4, yq4Var5, yq4Var6};
    }

    public static yq4 valueOf(String str) {
        return (yq4) Enum.valueOf(yq4.class, str);
    }

    public static yq4[] values() {
        return (yq4[]) Z.clone();
    }
}
