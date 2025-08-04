package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class t7a {
    public static final t7a a;
    public static final /* synthetic */ t7a[] b;

    /* JADX INFO: Fake field, exist only in values array */
    t7a EF0;

    static {
        t7a t7aVar = new t7a("SMALL", 0);
        t7a t7aVar2 = new t7a("MEDIUM", 1);
        a = t7aVar2;
        b = new t7a[]{t7aVar, t7aVar2};
    }

    public static t7a valueOf(String str) {
        return (t7a) Enum.valueOf(t7a.class, str);
    }

    public static t7a[] values() {
        return (t7a[]) b.clone();
    }
}
