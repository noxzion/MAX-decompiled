package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class pyb {
    public static final pyb a;
    public static final pyb b;
    public static final pyb c;
    public static final /* synthetic */ pyb[] o;

    static {
        pyb pybVar = new pyb("NONE", 0);
        a = pybVar;
        pyb pybVar2 = new pyb("READ", 1);
        b = pybVar2;
        pyb pybVar3 = new pyb("WRITE", 2);
        c = pybVar3;
        o = new pyb[]{pybVar, pybVar2, pybVar3};
    }

    public static pyb valueOf(String str) {
        return (pyb) Enum.valueOf(pyb.class, str);
    }

    public static pyb[] values() {
        return (pyb[]) o.clone();
    }
}
