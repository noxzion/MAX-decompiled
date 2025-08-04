package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class xv0 {
    public static final xv0 X;
    public static final xv0 Y;
    public static final xv0 Z;
    public static final xv0 a;
    public static final xv0 b;
    public static final xv0 c;
    public static final xv0 o;
    public static final xv0 w0;
    public static final xv0 x0;
    public static final /* synthetic */ xv0[] y0;

    static {
        xv0 xv0Var = new xv0("ROOT", 0);
        a = xv0Var;
        xv0 xv0Var2 = new xv0("IMAGES", 1);
        b = xv0Var2;
        xv0 xv0Var3 = new xv0("AUDIO", 2);
        c = xv0Var3;
        xv0 xv0Var4 = new xv0("GIF", 3);
        o = xv0Var4;
        xv0 xv0Var5 = new xv0("STICKERS", 4);
        X = xv0Var5;
        xv0 xv0Var6 = new xv0("UPLOAD", 5);
        Y = xv0Var6;
        xv0 xv0Var7 = new xv0("MUSIC", 6);
        Z = xv0Var7;
        xv0 xv0Var8 = new xv0("VIDEO", 7);
        w0 = xv0Var8;
        xv0 xv0Var9 = new xv0("OTHERS", 8);
        x0 = xv0Var9;
        y0 = new xv0[]{xv0Var, xv0Var2, xv0Var3, xv0Var4, xv0Var5, xv0Var6, xv0Var7, xv0Var8, xv0Var9};
    }

    public static xv0 valueOf(String str) {
        return (xv0) Enum.valueOf(xv0.class, str);
    }

    public static xv0[] values() {
        return (xv0[]) y0.clone();
    }
}
