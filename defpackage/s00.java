package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s00 {
    public static final /* synthetic */ s00[] A0;
    public static final s00 X;
    public static final s00 Y;
    public static final s00 Z;
    public static final s00 a;
    public static final s00 b;
    public static final s00 c;
    public static final s00 o;
    public static final s00 w0;
    public static final s00 x0;
    public static final s00 y0;
    public static final s00 z0;

    static {
        s00 s00Var = new s00("UNKNOWN", 0);
        a = s00Var;
        s00 s00Var2 = new s00("NEW", 1);
        b = s00Var2;
        s00 s00Var3 = new s00("ADD", 2);
        c = s00Var3;
        s00 s00Var4 = new s00("REMOVE", 3);
        o = s00Var4;
        s00 s00Var5 = new s00("LEAVE", 4);
        X = s00Var5;
        s00 s00Var6 = new s00("TITLE", 5);
        Y = s00Var6;
        s00 s00Var7 = new s00("ICON", 6);
        Z = s00Var7;
        s00 s00Var8 = new s00("SYSTEM", 7);
        w0 = s00Var8;
        s00 s00Var9 = new s00("JOIN_BY_LINK", 8);
        x0 = s00Var9;
        s00 s00Var10 = new s00("PIN", 9);
        y0 = s00Var10;
        s00 s00Var11 = new s00("BOT_STARTED", 10);
        z0 = s00Var11;
        A0 = new s00[]{s00Var, s00Var2, s00Var3, s00Var4, s00Var5, s00Var6, s00Var7, s00Var8, s00Var9, s00Var10, s00Var11};
    }

    public static s00 valueOf(String str) {
        return (s00) Enum.valueOf(s00.class, str);
    }

    public static s00[] values() {
        return (s00[]) A0.clone();
    }
}
