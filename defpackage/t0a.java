package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t0a {
    public static final t0a a;
    public static final t0a b;
    public static final t0a c;
    public static final /* synthetic */ t0a[] o;

    static {
        t0a t0aVar = new t0a("STANDARD", 0);
        a = t0aVar;
        t0a t0aVar2 = new t0a("ICON", 1);
        b = t0aVar2;
        t0a t0aVar3 = new t0a("PROGRESS_BAR", 2);
        c = t0aVar3;
        o = new t0a[]{t0aVar, t0aVar2, t0aVar3};
    }

    public static t0a valueOf(String str) {
        return (t0a) Enum.valueOf(t0a.class, str);
    }

    public static t0a[] values() {
        return (t0a[]) o.clone();
    }
}
