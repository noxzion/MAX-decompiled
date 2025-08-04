package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s7a {
    public static final s7a a;
    public static final s7a b;
    public static final /* synthetic */ s7a[] c;

    static {
        s7a s7aVar = new s7a("FILED", 0);
        a = s7aVar;
        s7a s7aVar2 = new s7a("PLAIN", 1);
        b = s7aVar2;
        c = new s7a[]{s7aVar, s7aVar2};
    }

    public static s7a valueOf(String str) {
        return (s7a) Enum.valueOf(s7a.class, str);
    }

    public static s7a[] values() {
        return (s7a[]) c.clone();
    }
}
