package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class hve {
    public static final hve a;
    public static final hve b;
    public static final /* synthetic */ hve[] c;

    static {
        hve hveVar = new hve("UNKNOWN", 0);
        a = hveVar;
        hve hveVar2 = new hve("NOT_ENOUGH_VIDEO_TRACKS", 1);
        b = hveVar2;
        c = new hve[]{hveVar, hveVar2};
    }

    public static hve valueOf(String str) {
        return (hve) Enum.valueOf(hve.class, str);
    }

    public static hve[] values() {
        return (hve[]) c.clone();
    }
}
