package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class l7a {
    public static final l7a a;
    public static final /* synthetic */ l7a[] b;

    /* JADX INFO: Fake field, exist only in values array */
    l7a EF0;

    static {
        l7a l7aVar = new l7a("TITLE", 0);
        l7a l7aVar2 = new l7a("SUBTITLE", 1);
        l7a l7aVar3 = new l7a("NONE", 2);
        a = l7aVar3;
        b = new l7a[]{l7aVar, l7aVar2, l7aVar3};
    }

    public static l7a valueOf(String str) {
        return (l7a) Enum.valueOf(l7a.class, str);
    }

    public static l7a[] values() {
        return (l7a[]) b.clone();
    }
}
