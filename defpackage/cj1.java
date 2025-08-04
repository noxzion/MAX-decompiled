package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class cj1 {
    public static final /* synthetic */ cj1[] X;
    public static final /* synthetic */ pz4 Y;
    public static final cj1 a;
    public static final cj1 b;
    public static final cj1 c;
    public static final cj1 o;

    static {
        cj1 cj1Var = new cj1("CALL", 0);
        a = cj1Var;
        cj1 cj1Var2 = new cj1("STOP", 1);
        b = cj1Var2;
        cj1 cj1Var3 = new cj1("UPDATE_ACTIVE_NOTIFICATION", 2);
        cj1 cj1Var4 = new cj1("RESTART_FOREGROUND", 3);
        c = cj1Var4;
        cj1 cj1Var5 = new cj1("UPDATE_INCOMING_NOTIFICATION", 4);
        cj1 cj1Var6 = new cj1("RESTART_FOREGROUND_SCREENSHARING", 5);
        o = cj1Var6;
        cj1[] cj1VarArr = {cj1Var, cj1Var2, cj1Var3, cj1Var4, cj1Var5, cj1Var6};
        X = cj1VarArr;
        Y = new pz4(cj1VarArr);
    }

    public static cj1 valueOf(String str) {
        return (cj1) Enum.valueOf(cj1.class, str);
    }

    public static cj1[] values() {
        return (cj1[]) X.clone();
    }
}
