package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ep8 {
    public static final /* synthetic */ ep8[] A0;
    public static final ep8 X;
    public static final ep8 Y;
    public static final ep8 Z;
    public static final ep8 a;
    public static final ep8 b;
    public static final ep8 c;
    public static final ep8 o;
    public static final ep8 w0;
    public static final ep8 x0;
    public static final ep8 y0;
    public static final ep8 z0;

    static {
        ep8 ep8Var = new ep8("USER_MENTION", 0);
        a = ep8Var;
        ep8 ep8Var2 = new ep8("GROUP_MENTION", 1);
        b = ep8Var2;
        ep8 ep8Var3 = new ep8("MONOSPACED", 2);
        c = ep8Var3;
        ep8 ep8Var4 = new ep8("STRONG", 3);
        o = ep8Var4;
        ep8 ep8Var5 = new ep8("EMPHASIZED", 4);
        X = ep8Var5;
        ep8 ep8Var6 = new ep8("LINK", 5);
        Y = ep8Var6;
        ep8 ep8Var7 = new ep8("STRIKETHROUGH", 6);
        Z = ep8Var7;
        ep8 ep8Var8 = new ep8("CODE", 7);
        w0 = ep8Var8;
        ep8 ep8Var9 = new ep8("UNDERLINE", 8);
        x0 = ep8Var9;
        ep8 ep8Var10 = new ep8("HEADING", 9);
        y0 = ep8Var10;
        ep8 ep8Var11 = new ep8("ANIMOJI", 10);
        z0 = ep8Var11;
        A0 = new ep8[]{ep8Var, ep8Var2, ep8Var3, ep8Var4, ep8Var5, ep8Var6, ep8Var7, ep8Var8, ep8Var9, ep8Var10, ep8Var11};
    }

    public static ep8 valueOf(String str) {
        return (ep8) Enum.valueOf(ep8.class, str);
    }

    public static ep8[] values() {
        return (ep8[]) A0.clone();
    }
}
