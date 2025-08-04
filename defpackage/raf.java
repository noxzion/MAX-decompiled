package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class raf {
    public static final raf a;
    public static final raf b;
    public static final raf c;
    public static final /* synthetic */ raf[] o;

    static {
        raf rafVar = new raf("SPEAKER", 0);
        a = rafVar;
        raf rafVar2 = new raf("SHARING", 1);
        b = rafVar2;
        raf rafVar3 = new raf("GRID", 2);
        c = rafVar3;
        o = new raf[]{rafVar, rafVar2, rafVar3};
    }

    public static raf valueOf(String str) {
        return (raf) Enum.valueOf(raf.class, str);
    }

    public static raf[] values() {
        return (raf[]) o.clone();
    }
}
