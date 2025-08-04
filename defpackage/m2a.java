package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class m2a {
    public static final m2a a;
    public static final /* synthetic */ m2a[] b;

    /* JADX INFO: Fake field, exist only in values array */
    m2a EF0;

    static {
        m2a m2aVar = new m2a("TITLE", 0);
        m2a m2aVar2 = new m2a("SUBTITLE", 1);
        m2a m2aVar3 = new m2a("NONE", 2);
        a = m2aVar3;
        b = new m2a[]{m2aVar, m2aVar2, m2aVar3};
    }

    public static m2a valueOf(String str) {
        return (m2a) Enum.valueOf(m2a.class, str);
    }

    public static m2a[] values() {
        return (m2a[]) b.clone();
    }
}
