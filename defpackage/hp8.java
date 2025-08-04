package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class hp8 {
    public static final hp8 A0;
    public static final /* synthetic */ hp8[] B0;
    public static final hp8 X;
    public static final hp8 Y;
    public static final hp8 Z;
    public static final hp8 a;
    public static final hp8 b;
    public static final hp8 c;
    public static final hp8 o;
    public static final hp8 w0;
    public static final hp8 x0;
    public static final hp8 y0;
    public static final hp8 z0;

    static {
        hp8 hp8Var = new hp8("UNKNOWN", 0);
        a = hp8Var;
        hp8 hp8Var2 = new hp8("USER_MENTION", 1);
        b = hp8Var2;
        hp8 hp8Var3 = new hp8("GROUP_MENTION", 2);
        c = hp8Var3;
        hp8 hp8Var4 = new hp8("MONOSPACED", 3);
        o = hp8Var4;
        hp8 hp8Var5 = new hp8("STRONG", 4);
        X = hp8Var5;
        hp8 hp8Var6 = new hp8("EMPHASIZED", 5);
        Y = hp8Var6;
        hp8 hp8Var7 = new hp8("LINK", 6);
        Z = hp8Var7;
        hp8 hp8Var8 = new hp8("STRIKETHROUGH", 7);
        w0 = hp8Var8;
        hp8 hp8Var9 = new hp8("UNDERLINE", 8);
        x0 = hp8Var9;
        hp8 hp8Var10 = new hp8("HEADING", 9);
        y0 = hp8Var10;
        hp8 hp8Var11 = new hp8("CODE", 10);
        z0 = hp8Var11;
        hp8 hp8Var12 = new hp8("ANIMOJI", 11);
        A0 = hp8Var12;
        B0 = new hp8[]{hp8Var, hp8Var2, hp8Var3, hp8Var4, hp8Var5, hp8Var6, hp8Var7, hp8Var8, hp8Var9, hp8Var10, hp8Var11, hp8Var12};
    }

    public static hp8 valueOf(String str) {
        return (hp8) Enum.valueOf(hp8.class, str);
    }

    public static hp8[] values() {
        return (hp8[]) B0.clone();
    }
}
