package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class oxb {
    public static final oxb a;
    public static final oxb b;
    public static final /* synthetic */ oxb[] c;

    static {
        oxb oxbVar = new oxb("SMALL", 0);
        a = oxbVar;
        oxb oxbVar2 = new oxb("BIG", 1);
        b = oxbVar2;
        c = new oxb[]{oxbVar, oxbVar2};
    }

    public static oxb valueOf(String str) {
        return (oxb) Enum.valueOf(oxb.class, str);
    }

    public static oxb[] values() {
        return (oxb[]) c.clone();
    }
}
