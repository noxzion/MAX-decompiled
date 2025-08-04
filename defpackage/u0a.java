package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class u0a {
    public static final /* synthetic */ u0a[] X;
    public static final u0a a;
    public static final u0a b;
    public static final u0a c;
    public static final u0a o;

    static {
        u0a u0aVar = new u0a("PRIMARY", 0);
        a = u0aVar;
        u0a u0aVar2 = new u0a("SECONDARY", 1);
        b = u0aVar2;
        u0a u0aVar3 = new u0a("TERTIARY", 2);
        c = u0aVar3;
        u0a u0aVar4 = new u0a("LINK", 3);
        o = u0aVar4;
        X = new u0a[]{u0aVar, u0aVar2, u0aVar3, u0aVar4};
    }

    public static u0a valueOf(String str) {
        return (u0a) Enum.valueOf(u0a.class, str);
    }

    public static u0a[] values() {
        return (u0a[]) X.clone();
    }
}
