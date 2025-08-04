package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w49 {
    public static final w49 X;
    public static final w49 Y;
    public static final w49 Z;
    public static final w49 b;
    public static final w49 c;
    public static final w49 o;
    public static final /* synthetic */ w49[] w0;
    public static final /* synthetic */ pz4 x0;
    public final int a;

    static {
        w49 w49Var = new w49("PLAYBACK", 0, qhc.d0);
        b = w49Var;
        w49 w49Var2 = new w49("TITLE", 1, qhc.h0);
        c = w49Var2;
        w49 w49Var3 = new w49("SUBTITLE", 2, qhc.g0);
        o = w49Var3;
        w49 w49Var4 = new w49("SPEED", 3, qhc.f0);
        X = w49Var4;
        w49 w49Var5 = new w49("CLOSE", 4, qhc.c0);
        Y = w49Var5;
        w49 w49Var6 = new w49("PROGRESS", 5, qhc.e0);
        Z = w49Var6;
        w49[] w49VarArr = {w49Var, w49Var2, w49Var3, w49Var4, w49Var5, w49Var6};
        w0 = w49VarArr;
        x0 = new pz4(w49VarArr);
    }

    public w49(String str, int i, int i2) {
        this.a = i2;
    }

    public static w49 valueOf(String str) {
        return (w49) Enum.valueOf(w49.class, str);
    }

    public static w49[] values() {
        return (w49[]) w0.clone();
    }
}
