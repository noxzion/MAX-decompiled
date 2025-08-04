package defpackage;

import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class bp8 {
    public static final bp8 X;
    public static final bp8 Y;
    public static final bp8 Z;
    public static final s59 b;
    public static final List c;
    public static final bp8 o;
    public static final bp8 w0;
    public static final /* synthetic */ bp8[] x0;
    public final int a;

    static {
        bp8 bp8Var = new bp8("UNKNOWN", 0, 0);
        o = bp8Var;
        bp8 bp8Var2 = new bp8("SENDING", 1, 10);
        X = bp8Var2;
        bp8 bp8Var3 = new bp8("SENT", 2, 20);
        Y = bp8Var3;
        bp8 bp8Var4 = new bp8("READ", 3, 30);
        Z = bp8Var4;
        bp8 bp8Var5 = new bp8("ERROR", 4, 40);
        w0 = bp8Var5;
        bp8[] bp8VarArr = {bp8Var, bp8Var2, bp8Var3, bp8Var4, bp8Var5};
        x0 = bp8VarArr;
        pz4 pz4Var = new pz4(bp8VarArr);
        b = new s59();
        c = o23.s0(pz4Var);
    }

    public bp8(String str, int i, int i2) {
        this.a = i2;
    }

    public static bp8 valueOf(String str) {
        return (bp8) Enum.valueOf(bp8.class, str);
    }

    public static bp8[] values() {
        return (bp8[]) x0.clone();
    }
}
