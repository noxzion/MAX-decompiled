package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class foc {
    public static final /* synthetic */ foc[] X;
    public static final foc a;
    public static final foc b;
    public static final foc c;
    public static final foc o;

    static {
        foc focVar = new foc("STARTED", 0);
        a = focVar;
        foc focVar2 = new foc("ERROR", 1);
        b = focVar2;
        foc focVar3 = new foc("FINISHED", 2);
        c = focVar3;
        foc focVar4 = new foc("INIT", 3);
        o = focVar4;
        X = new foc[]{focVar, focVar2, focVar3, focVar4};
    }

    public static foc valueOf(String str) {
        return (foc) Enum.valueOf(foc.class, str);
    }

    public static foc[] values() {
        return (foc[]) X.clone();
    }
}
