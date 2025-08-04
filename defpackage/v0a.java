package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class v0a {
    public static final v0a a;
    public static final v0a b;
    public static final v0a c;
    public static final /* synthetic */ v0a[] o;

    static {
        v0a v0aVar = new v0a("SMALL", 0);
        a = v0aVar;
        v0a v0aVar2 = new v0a("MEDIUM", 1);
        b = v0aVar2;
        v0a v0aVar3 = new v0a("LARGE", 2);
        c = v0aVar3;
        o = new v0a[]{v0aVar, v0aVar2, v0aVar3};
    }

    public static v0a valueOf(String str) {
        return (v0a) Enum.valueOf(v0a.class, str);
    }

    public static v0a[] values() {
        return (v0a[]) o.clone();
    }
}
