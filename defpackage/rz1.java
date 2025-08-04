package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class rz1 {
    public static final /* synthetic */ pz4 X;
    public static final m54 a;
    public static final rz1 b;
    public static final rz1 c;
    public static final /* synthetic */ rz1[] o;

    static {
        rz1 rz1Var = new rz1("PUBLIC", 0);
        b = rz1Var;
        rz1 rz1Var2 = new rz1("PRIVATE", 1);
        c = rz1Var2;
        rz1[] rz1VarArr = {rz1Var, rz1Var2};
        o = rz1VarArr;
        X = new pz4(rz1VarArr);
        a = new m54();
    }

    public static rz1 valueOf(String str) {
        return (rz1) Enum.valueOf(rz1.class, str);
    }

    public static rz1[] values() {
        return (rz1[]) o.clone();
    }
}
