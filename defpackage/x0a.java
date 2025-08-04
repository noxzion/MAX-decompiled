package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class x0a {
    public static final x0a a;
    public static final x0a b;
    public static final /* synthetic */ x0a[] c;

    static {
        x0a x0aVar = new x0a("PRIMARY", 0);
        a = x0aVar;
        x0a x0aVar2 = new x0a("SECONDARY", 1);
        b = x0aVar2;
        c = new x0a[]{x0aVar, x0aVar2};
    }

    public static x0a valueOf(String str) {
        return (x0a) Enum.valueOf(x0a.class, str);
    }

    public static x0a[] values() {
        return (x0a[]) c.clone();
    }
}
