package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class u3b {
    public static final u3b a;
    public static final u3b b;
    public static final u3b c;
    public static final /* synthetic */ u3b[] o;

    static {
        u3b u3bVar = new u3b("LOW", 0);
        a = u3bVar;
        u3b u3bVar2 = new u3b("MEDIUM", 1);
        b = u3bVar2;
        u3b u3bVar3 = new u3b("HIGH", 2);
        c = u3bVar3;
        o = new u3b[]{u3bVar, u3bVar2, u3bVar3};
    }

    public static u3b valueOf(String str) {
        return (u3b) Enum.valueOf(u3b.class, str);
    }

    public static u3b[] values() {
        return (u3b[]) o.clone();
    }
}
