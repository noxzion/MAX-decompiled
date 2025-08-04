package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class tn7 {
    public static final tn7 X;
    public static final tn7 Y;
    public static final tn7 Z;
    public static final mk9 c;
    public static final tn7 o;
    public static final tn7 w0;
    public static final tn7 x0;
    public static final /* synthetic */ tn7[] y0;
    public static final /* synthetic */ pz4 z0;
    public final int a;
    public final char b;

    static {
        tn7 tn7Var = new tn7('V', 0, 2, "VERBOSE");
        o = tn7Var;
        tn7 tn7Var2 = new tn7('D', 1, 3, "DEBUG");
        X = tn7Var2;
        tn7 tn7Var3 = new tn7('I', 2, 4, "INFO");
        Y = tn7Var3;
        tn7 tn7Var4 = new tn7('W', 3, 5, "WARN");
        Z = tn7Var4;
        tn7 tn7Var5 = new tn7('E', 4, 6, "ERROR");
        w0 = tn7Var5;
        tn7 tn7Var6 = new tn7('A', 5, 7, "ASSERT");
        x0 = tn7Var6;
        tn7[] tn7VarArr = {tn7Var, tn7Var2, tn7Var3, tn7Var4, tn7Var5, tn7Var6};
        y0 = tn7VarArr;
        z0 = new pz4(tn7VarArr);
        c = new mk9(12);
    }

    public tn7(char c2, int i, int i2, String str) {
        this.a = i2;
        this.b = c2;
    }

    public static tn7 valueOf(String str) {
        return (tn7) Enum.valueOf(tn7.class, str);
    }

    public static tn7[] values() {
        return (tn7[]) y0.clone();
    }
}
