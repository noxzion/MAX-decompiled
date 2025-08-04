package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class vh5 {
    public static final /* synthetic */ pz4 X;
    public static final vh5 a;
    public static final vh5 b;
    public static final vh5 c;
    public static final /* synthetic */ vh5[] o;

    static {
        vh5 vh5Var = new vh5("FIT_XY", 0);
        vh5 vh5Var2 = new vh5("FILL", 1);
        a = vh5Var2;
        vh5 vh5Var3 = new vh5("CENTER_INSIDE", 2);
        b = vh5Var3;
        vh5 vh5Var4 = new vh5("CENTER", 3);
        c = vh5Var4;
        vh5[] vh5VarArr = {vh5Var, vh5Var2, vh5Var3, vh5Var4};
        o = vh5VarArr;
        X = new pz4(vh5VarArr);
    }

    public static vh5 valueOf(String str) {
        return (vh5) Enum.valueOf(vh5.class, str);
    }

    public static vh5[] values() {
        return (vh5[]) o.clone();
    }
}
