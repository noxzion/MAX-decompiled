package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fr5 {
    public static final /* synthetic */ fr5[] X;
    public static final /* synthetic */ pz4 Y;
    public static final g02 b;
    public static final fr5 c;
    public static final fr5 o;
    public final int a;

    static {
        fr5 fr5Var = new fr5("NO_DELETE", 0, 1);
        c = fr5Var;
        fr5 fr5Var2 = new fr5("NO_TITLE_EDIT", 1, 2);
        o = fr5Var2;
        fr5[] fr5VarArr = {fr5Var, fr5Var2};
        X = fr5VarArr;
        Y = new pz4(fr5VarArr);
        b = new g02(11);
    }

    public fr5(String str, int i, int i2) {
        this.a = i2;
    }

    public static fr5 valueOf(String str) {
        return (fr5) Enum.valueOf(fr5.class, str);
    }

    public static fr5[] values() {
        return (fr5[]) X.clone();
    }
}
