package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class wd3 implements Comparable {
    public static final wd3 X;
    public static final wd3 Y;
    public static final /* synthetic */ wd3[] Z;
    public static final dr9 a;
    public static final wd3 b;
    public static final wd3 c;
    public static final wd3 o;
    public static final /* synthetic */ pz4 w0;

    static {
        wd3 wd3Var = new wd3("TYPE_UNKNOWN", 0);
        b = wd3Var;
        wd3 wd3Var2 = new wd3("TYPE_WIFI", 1);
        c = wd3Var2;
        wd3 wd3Var3 = new wd3("TYPE_MOBILE_SLOW", 2);
        o = wd3Var3;
        wd3 wd3Var4 = new wd3("TYPE_MOBILE_NORMAL", 3);
        X = wd3Var4;
        wd3 wd3Var5 = new wd3("TYPE_MOBILE_FAST", 4);
        Y = wd3Var5;
        wd3[] wd3VarArr = {wd3Var, wd3Var2, wd3Var3, wd3Var4, wd3Var5};
        Z = wd3VarArr;
        w0 = new pz4(wd3VarArr);
        a = new dr9(8);
    }

    public static wd3 valueOf(String str) {
        return (wd3) Enum.valueOf(wd3.class, str);
    }

    public static wd3[] values() {
        return (wd3[]) Z.clone();
    }

    public final String a() {
        a.getClass();
        int i = vd3.$EnumSwitchMapping$0[ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "4G" : "3G" : "2G" : "WIFI";
    }
}
