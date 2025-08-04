package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class gdd {
    public static final gdd a;
    public static final gdd b;
    public static final /* synthetic */ gdd[] c;

    static {
        gdd gddVar = new gdd("CLOCKWISE", 0);
        a = gddVar;
        gdd gddVar2 = new gdd("COUNTERCLOCKWISE", 1);
        b = gddVar2;
        c = new gdd[]{gddVar, gddVar2};
    }

    public static gdd valueOf(String str) {
        return (gdd) Enum.valueOf(gdd.class, str);
    }

    public static gdd[] values() {
        return (gdd[]) c.clone();
    }
}
