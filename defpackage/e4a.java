package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e4a {
    public static final e4a a;
    public static final e4a b;
    public static final e4a c;
    public static final /* synthetic */ e4a[] o;

    static {
        e4a e4aVar = new e4a("Themed", 0);
        a = e4aVar;
        e4a e4aVar2 = new e4a("ContrastPinned", 1);
        e4a e4aVar3 = new e4a("NeutralFade", 2);
        b = e4aVar3;
        e4a e4aVar4 = new e4a("AccentRed", 3);
        c = e4aVar4;
        o = new e4a[]{e4aVar, e4aVar2, e4aVar3, e4aVar4};
    }

    public static e4a valueOf(String str) {
        return (e4a) Enum.valueOf(e4a.class, str);
    }

    public static e4a[] values() {
        return (e4a[]) o.clone();
    }
}
