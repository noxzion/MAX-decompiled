package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g71 {
    public static final /* synthetic */ g71[] X;
    public static final /* synthetic */ pz4 Y;
    public static final lk9 b;
    public static final g71 c;
    public static final g71 o;
    public final int a;

    static {
        g71 g71Var = new g71("ALL", 0, ctb.call_history_call_tab_all);
        c = g71Var;
        g71 g71Var2 = new g71("MISSING", 1, ctb.call_history_call_tab_missing);
        o = g71Var2;
        g71[] g71VarArr = {g71Var, g71Var2};
        X = g71VarArr;
        Y = new pz4(g71VarArr);
        b = new lk9();
    }

    public g71(String str, int i, int i2) {
        this.a = i2;
    }

    public static g71 valueOf(String str) {
        return (g71) Enum.valueOf(g71.class, str);
    }

    public static g71[] values() {
        return (g71[]) X.clone();
    }
}
