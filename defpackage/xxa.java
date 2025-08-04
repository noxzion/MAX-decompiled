package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class xxa {
    public static final xxa X;
    public static final /* synthetic */ xxa[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final zl3 b;
    public static final xxa c;
    public static final xxa o;
    public final float a;

    static {
        xxa xxaVar = new xxa(1.0f, 0, "X1");
        c = xxaVar;
        xxa xxaVar2 = new xxa(1.5f, 1, "X1_5");
        o = xxaVar2;
        xxa xxaVar3 = new xxa(2.0f, 2, "X2");
        X = xxaVar3;
        xxa[] xxaVarArr = {xxaVar, xxaVar2, xxaVar3};
        Y = xxaVarArr;
        Z = new pz4(xxaVarArr);
        b = new zl3();
    }

    public xxa(float f, int i, String str) {
        this.a = f;
    }

    public static xxa valueOf(String str) {
        return (xxa) Enum.valueOf(xxa.class, str);
    }

    public static xxa[] values() {
        return (xxa[]) Y.clone();
    }
}
