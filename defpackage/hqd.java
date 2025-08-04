package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class hqd {
    public static final hqd a;
    public static final hqd b;
    public static final /* synthetic */ hqd[] c;

    static {
        hqd hqdVar = new hqd("EXPANDED", 0);
        a = hqdVar;
        hqd hqdVar2 = new hqd("COLLAPSED", 1);
        b = hqdVar2;
        c = new hqd[]{hqdVar, hqdVar2};
    }

    public static hqd valueOf(String str) {
        return (hqd) Enum.valueOf(hqd.class, str);
    }

    public static hqd[] values() {
        return (hqd[]) c.clone();
    }
}
