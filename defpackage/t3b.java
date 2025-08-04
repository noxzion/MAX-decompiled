package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t3b {
    public static final t3b a;
    public static final t3b b;
    public static final t3b c;
    public static final /* synthetic */ t3b[] o;

    static {
        t3b t3bVar = new t3b("DEFAULT", 0);
        a = t3bVar;
        t3b t3bVar2 = new t3b("VERY_LOW", 1);
        b = t3bVar2;
        t3b t3bVar3 = new t3b("HIGHEST", 2);
        c = t3bVar3;
        o = new t3b[]{t3bVar, t3bVar2, t3bVar3};
    }

    public static t3b valueOf(String str) {
        return (t3b) Enum.valueOf(t3b.class, str);
    }

    public static t3b[] values() {
        return (t3b[]) o.clone();
    }
}
