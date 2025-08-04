package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class j10 {
    public static final j10 A0;
    public static final j10 B0;
    public static final /* synthetic */ j10[] C0;
    public static final j10 X;
    public static final j10 Y;
    public static final j10 Z;
    public static final j10 a;
    public static final j10 b;
    public static final j10 c;
    public static final j10 o;
    public static final j10 w0;
    public static final j10 x0;
    public static final j10 y0;
    public static final j10 z0;

    static {
        j10 j10Var = new j10("UNKNOWN", 0);
        a = j10Var;
        j10 j10Var2 = new j10("CONTROL", 1);
        b = j10Var2;
        j10 j10Var3 = new j10("PHOTO", 2);
        c = j10Var3;
        j10 j10Var4 = new j10("VIDEO", 3);
        o = j10Var4;
        j10 j10Var5 = new j10("AUDIO", 4);
        X = j10Var5;
        j10 j10Var6 = new j10("STICKER", 5);
        Y = j10Var6;
        j10 j10Var7 = new j10("SHARE", 6);
        Z = j10Var7;
        j10 j10Var8 = new j10("CALL", 7);
        w0 = j10Var8;
        j10 j10Var9 = new j10("APP", 8);
        x0 = j10Var9;
        j10 j10Var10 = new j10("FILE", 9);
        y0 = j10Var10;
        j10 j10Var11 = new j10("CONTACT", 10);
        z0 = j10Var11;
        j10 j10Var12 = new j10("PRESENT", 11);
        A0 = j10Var12;
        j10 j10Var13 = new j10("LOCATION", 12);
        B0 = j10Var13;
        C0 = new j10[]{j10Var, j10Var2, j10Var3, j10Var4, j10Var5, j10Var6, j10Var7, j10Var8, j10Var9, j10Var10, j10Var11, j10Var12, j10Var13};
    }

    public static j10 valueOf(String str) {
        return (j10) Enum.valueOf(j10.class, str);
    }

    public static j10[] values() {
        return (j10[]) C0.clone();
    }
}
