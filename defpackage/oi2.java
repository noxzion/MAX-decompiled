package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class oi2 {
    public static final oi2 X;
    public static final /* synthetic */ oi2[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final oi2 a;
    public static final oi2 b;
    public static final oi2 c;
    public static final oi2 o;

    static {
        oi2 oi2Var = new oi2("NONE", 0);
        a = oi2Var;
        oi2 oi2Var2 = new oi2("IN_PROGRESS", 1);
        b = oi2Var2;
        oi2 oi2Var3 = new oi2("SENT", 2);
        c = oi2Var3;
        oi2 oi2Var4 = new oi2("READ", 3);
        o = oi2Var4;
        oi2 oi2Var5 = new oi2("ERROR", 4);
        X = oi2Var5;
        oi2[] oi2VarArr = {oi2Var, oi2Var2, oi2Var3, oi2Var4, oi2Var5};
        Y = oi2VarArr;
        Z = new pz4(oi2VarArr);
    }

    public static oi2 valueOf(String str) {
        return (oi2) Enum.valueOf(oi2.class, str);
    }

    public static oi2[] values() {
        return (oi2[]) Y.clone();
    }
}
