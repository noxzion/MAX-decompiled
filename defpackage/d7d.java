package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d7d {
    public static final d7d X;
    public static final /* synthetic */ d7d[] Y;
    public static final d7d a;
    public static final d7d b;
    public static final d7d c;
    public static final d7d o;

    static {
        d7d d7dVar = new d7d("ACTION", 0);
        a = d7dVar;
        d7d d7dVar2 = new d7d("SIMPLE", 1);
        b = d7dVar2;
        d7d d7dVar3 = new d7d("NEGATIVE", 2);
        c = d7dVar3;
        d7d d7dVar4 = new d7d("DISABLE", 3);
        o = d7dVar4;
        d7d d7dVar5 = new d7d("SIMPLE_TEXT_ONLY", 4);
        X = d7dVar5;
        Y = new d7d[]{d7dVar, d7dVar2, d7dVar3, d7dVar4, d7dVar5};
    }

    public static d7d valueOf(String str) {
        return (d7d) Enum.valueOf(d7d.class, str);
    }

    public static d7d[] values() {
        return (d7d[]) Y.clone();
    }
}
