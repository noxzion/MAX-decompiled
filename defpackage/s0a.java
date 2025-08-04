package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class s0a {
    public static final s0a X;
    public static final /* synthetic */ s0a[] Y;
    public static final s0a a;
    public static final s0a b;
    public static final s0a c;
    public static final s0a o;

    static {
        s0a s0aVar = new s0a("ACCENT", 0);
        a = s0aVar;
        s0a s0aVar2 = new s0a("NEGATIVE", 1);
        b = s0aVar2;
        s0a s0aVar3 = new s0a("NEUTRAL", 2);
        c = s0aVar3;
        s0a s0aVar4 = new s0a("NEUTRAL_THEMED", 3);
        o = s0aVar4;
        s0a s0aVar5 = new s0a("CONTRAST_STATIC", 4);
        X = s0aVar5;
        Y = new s0a[]{s0aVar, s0aVar2, s0aVar3, s0aVar4, s0aVar5};
    }

    public static s0a valueOf(String str) {
        return (s0a) Enum.valueOf(s0a.class, str);
    }

    public static s0a[] values() {
        return (s0a[]) Y.clone();
    }
}
