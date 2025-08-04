package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class lee {
    public static final lee X;
    public static final /* synthetic */ lee[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final om3 b;
    public static final lee c;
    public static final lee o;
    public final int a;

    static {
        lee leeVar = new lee("WAITING", 0, 0);
        c = leeVar;
        lee leeVar2 = new lee("PROCESSING", 1, 10);
        o = leeVar2;
        lee leeVar3 = new lee("FAILED", 2, 20);
        X = leeVar3;
        lee[] leeVarArr = {leeVar, leeVar2, leeVar3};
        Y = leeVarArr;
        Z = new pz4(leeVarArr);
        b = new om3();
    }

    public lee(String str, int i, int i2) {
        this.a = i2;
    }

    public static lee valueOf(String str) {
        return (lee) Enum.valueOf(lee.class, str);
    }

    public static lee[] values() {
        return (lee[]) Y.clone();
    }
}
