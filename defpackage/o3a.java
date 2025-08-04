package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o3a {
    public static final o3a X;
    public static final /* synthetic */ o3a[] Y;
    public static final o3a a;
    public static final o3a b;
    public static final o3a c;
    public static final o3a o;

    static {
        o3a o3aVar = new o3a("Themed", 0);
        a = o3aVar;
        o3a o3aVar2 = new o3a("ContrastPinned", 1);
        b = o3aVar2;
        o3a o3aVar3 = new o3a("NeutralStack", 2);
        c = o3aVar3;
        o3a o3aVar4 = new o3a("AccentRed", 3);
        o = o3aVar4;
        o3a o3aVar5 = new o3a("Contrast", 4);
        X = o3aVar5;
        Y = new o3a[]{o3aVar, o3aVar2, o3aVar3, o3aVar4, o3aVar5};
    }

    public static o3a valueOf(String str) {
        return (o3a) Enum.valueOf(o3a.class, str);
    }

    public static o3a[] values() {
        return (o3a[]) Y.clone();
    }
}
