package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fdd {
    public static final /* synthetic */ fdd[] X;
    public static final fdd a;
    public static final fdd b;
    public static final fdd c;
    public static final fdd o;

    static {
        fdd fddVar = new fdd("DEFAULT", 0);
        a = fddVar;
        fdd fddVar2 = new fdd("INCOMING", 1);
        b = fddVar2;
        fdd fddVar3 = new fdd("ACTIVE", 2);
        c = fddVar3;
        fdd fddVar4 = new fdd("NO_CONNECTION", 3);
        o = fddVar4;
        X = new fdd[]{fddVar, fddVar2, fddVar3, fddVar4};
    }

    public static fdd valueOf(String str) {
        return (fdd) Enum.valueOf(fdd.class, str);
    }

    public static fdd[] values() {
        return (fdd[]) X.clone();
    }
}
