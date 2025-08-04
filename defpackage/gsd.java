package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class gsd {
    public static final gsd a;
    public static final gsd b;
    public static final gsd c;
    public static final /* synthetic */ gsd[] o;

    static {
        gsd gsdVar = new gsd("DEFAULT", 0);
        a = gsdVar;
        gsd gsdVar2 = new gsd("WITH_CALL_PIP", 1);
        b = gsdVar2;
        gsd gsdVar3 = new gsd("WITH_VIDEO_PIP", 2);
        c = gsdVar3;
        o = new gsd[]{gsdVar, gsdVar2, gsdVar3};
    }

    public static gsd valueOf(String str) {
        return (gsd) Enum.valueOf(gsd.class, str);
    }

    public static gsd[] values() {
        return (gsd[]) o.clone();
    }
}
