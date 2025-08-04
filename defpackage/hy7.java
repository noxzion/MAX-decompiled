package defpackage;

import org.apache.http.util.VersionInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class hy7 {
    public static final hy7 X;
    public static final /* synthetic */ hy7[] Y;
    public static final hy7 a;
    public static final hy7 b;
    public static final hy7 c;
    public static final hy7 o;

    static {
        hy7 hy7Var = new hy7("OFF", 0);
        a = hy7Var;
        hy7 hy7Var2 = new hy7("ON", 1);
        b = hy7Var2;
        hy7 hy7Var3 = new hy7("DISABLED", 2);
        c = hy7Var3;
        hy7 hy7Var4 = new hy7("HIDE", 3);
        o = hy7Var4;
        hy7 hy7Var5 = new hy7(VersionInfo.UNAVAILABLE, 4);
        X = hy7Var5;
        Y = new hy7[]{hy7Var, hy7Var2, hy7Var3, hy7Var4, hy7Var5};
    }

    public static hy7 valueOf(String str) {
        return (hy7) Enum.valueOf(hy7.class, str);
    }

    public static hy7[] values() {
        return (hy7[]) Y.clone();
    }
}
