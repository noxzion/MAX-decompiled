package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class un2 {
    public static final un2 X;
    public static final un2 Y;
    public static final un2 Z;
    public static final un2 a;
    public static final un2 b;
    public static final un2 c;
    public static final un2 o;
    public static final un2 w0;
    public static final un2 x0;
    public static final /* synthetic */ un2[] y0;

    static {
        un2 un2Var = new un2("UNBLOCK", 0);
        a = un2Var;
        un2 un2Var2 = new un2("REMOVE_CHAT", 1);
        b = un2Var2;
        un2 un2Var3 = new un2("LEAVE_CHAT", 2);
        c = un2Var3;
        un2 un2Var4 = new un2("JOIN_CHAT", 3);
        o = un2Var4;
        un2 un2Var5 = new un2("START_BOT", 4);
        X = un2Var5;
        un2 un2Var6 = new un2("POST_RESTRICTED", 5);
        Y = un2Var6;
        un2 un2Var7 = new un2("UNMUTE_CHAT", 6);
        Z = un2Var7;
        un2 un2Var8 = new un2("MUTE_CHAT", 7);
        w0 = un2Var8;
        un2 un2Var9 = new un2("SUBSCRIBE", 8);
        x0 = un2Var9;
        y0 = new un2[]{un2Var, un2Var2, un2Var3, un2Var4, un2Var5, un2Var6, un2Var7, un2Var8, un2Var9};
    }

    public static un2 valueOf(String str) {
        return (un2) Enum.valueOf(un2.class, str);
    }

    public static un2[] values() {
        return (un2[]) y0.clone();
    }
}
