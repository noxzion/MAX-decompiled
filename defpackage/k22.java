package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class k22 {
    public static final k22 A0;
    public static final k22 B0;
    public static final k22 C0;
    public static final k22 D0;
    public static final k22 E0;
    public static final k22 F0;
    public static final k22 G0;
    public static final k22 H0;
    public static final k22 I0;
    public static final k22 J0;
    public static final /* synthetic */ k22[] K0;
    public static final k22 X;
    public static final k22 Y;
    public static final k22 Z;
    public static final k22 a;
    public static final k22 b;
    public static final k22 c;
    public static final k22 o;
    public static final k22 w0;
    public static final k22 x0;
    public static final k22 y0;
    public static final k22 z0;

    static {
        k22 k22Var = new k22("ADD_TO_FOLDER", 0);
        a = k22Var;
        k22 k22Var2 = new k22("REMOVE_FROM_FOLDER", 1);
        b = k22Var2;
        k22 k22Var3 = new k22("ADD_FAVORITE", 2);
        c = k22Var3;
        k22 k22Var4 = new k22("REMOVE_FAVORITE", 3);
        o = k22Var4;
        k22 k22Var5 = new k22("MARK_AS_UNREAD", 4);
        X = k22Var5;
        k22 k22Var6 = new k22("MARK_AS_READ", 5);
        Y = k22Var6;
        k22 k22Var7 = new k22("MUTE", 6);
        Z = k22Var7;
        k22 k22Var8 = new k22("UNMUTE", 7);
        w0 = k22Var8;
        k22 k22Var9 = new k22("LEAVE_CHAT", 8);
        x0 = k22Var9;
        k22 k22Var10 = new k22("LEAVE_CHANNEL", 9);
        y0 = k22Var10;
        k22 k22Var11 = new k22("UNSUBSCRIBE_CHANNEL", 10);
        z0 = k22Var11;
        k22 k22Var12 = new k22("DELETE_CHANNEL", 11);
        A0 = k22Var12;
        k22 k22Var13 = new k22("DELETE_FOR_ALL", 12);
        B0 = k22Var13;
        k22 k22Var14 = new k22("DELETE_CHAT", 13);
        C0 = k22Var14;
        k22 k22Var15 = new k22("BLOCK", 14);
        D0 = k22Var15;
        k22 k22Var16 = new k22("SELECT", 15);
        E0 = k22Var16;
        k22 k22Var17 = new k22("REPORT", 16);
        F0 = k22Var17;
        k22 k22Var18 = new k22("CLEAR_HISTORY", 17);
        G0 = k22Var18;
        k22 k22Var19 = new k22("SUSPEND_BOT", 18);
        H0 = k22Var19;
        k22 k22Var20 = new k22("SUSPEND_AND_DELETE_BOT", 19);
        I0 = k22Var20;
        k22 k22Var21 = new k22("CLEAR_SAVED_MESSAGES", 20);
        J0 = k22Var21;
        K0 = new k22[]{k22Var, k22Var2, k22Var3, k22Var4, k22Var5, k22Var6, k22Var7, k22Var8, k22Var9, k22Var10, k22Var11, k22Var12, k22Var13, k22Var14, k22Var15, k22Var16, k22Var17, k22Var18, k22Var19, k22Var20, k22Var21};
    }

    public static k22 valueOf(String str) {
        return (k22) Enum.valueOf(k22.class, str);
    }

    public static k22[] values() {
        return (k22[]) K0.clone();
    }
}
