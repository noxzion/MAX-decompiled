package defpackage;

import java.util.LinkedHashSet;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class r72 {
    public static final r72 A0;
    public static final r72 B0;
    public static final r72 C0;
    public static final r72 D0;
    public static final r72 E0;
    public static final /* synthetic */ r72[] F0;
    public static final r72 X;
    public static final r72 Y;
    public static final r72 Z;
    public static final LinkedHashSet a;
    public static final LinkedHashSet b;
    public static final LinkedHashSet c;
    public static final r72 o;
    public static final r72 w0;
    public static final r72 x0;
    public static final r72 y0;
    public static final r72 z0;

    static {
        r72 r72Var = new r72("CHANNEL", 0);
        o = r72Var;
        r72 r72Var2 = new r72("CHAT", 1);
        X = r72Var2;
        r72 r72Var3 = new r72("DIALOG", 2);
        Y = r72Var3;
        r72 r72Var4 = new r72("CONTACT", 3);
        Z = r72Var4;
        r72 r72Var5 = new r72("NOT_CONTACT", 4);
        w0 = r72Var5;
        r72 r72Var6 = new r72("BOT", 5);
        x0 = r72Var6;
        r72 r72Var7 = new r72("OWNER", 6);
        y0 = r72Var7;
        r72 r72Var8 = new r72("ADMIN", 7);
        z0 = r72Var8;
        r72 r72Var9 = new r72("MUTED", 8);
        A0 = r72Var9;
        r72 r72Var10 = new r72("NOT_MUTED", 9);
        B0 = r72Var10;
        r72 r72Var11 = new r72("UNREAD", 10);
        C0 = r72Var11;
        r72 r72Var12 = new r72("MARKED_UNREAD", 11);
        D0 = r72Var12;
        r72 r72Var13 = new r72("ORG", 12);
        E0 = r72Var13;
        F0 = new r72[]{r72Var, r72Var2, r72Var3, r72Var4, r72Var5, r72Var6, r72Var7, r72Var8, r72Var9, r72Var10, r72Var11, r72Var12, r72Var13};
        a = z3d.E(r72Var11, r72Var9, r72Var10, r72Var12);
        b = z3d.E(r72Var8, r72Var7);
        c = z3d.E(r72Var4, r72Var5, r72Var2, r72Var, r72Var6, r72Var13);
    }

    public static r72 valueOf(String str) {
        return (r72) Enum.valueOf(r72.class, str);
    }

    public static r72[] values() {
        return (r72[]) F0.clone();
    }
}
