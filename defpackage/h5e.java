package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class h5e {
    public static final h5e a;
    public static final h5e b;
    public static final h5e c;
    public static final /* synthetic */ h5e[] o;

    static {
        h5e h5eVar = new h5e("ALREADY_DOWNLOADING_BY_OTHER", 0);
        a = h5eVar;
        h5e h5eVar2 = new h5e("FINISH", 1);
        b = h5eVar2;
        h5e h5eVar3 = new h5e("ERROR", 2);
        c = h5eVar3;
        o = new h5e[]{h5eVar, h5eVar2, h5eVar3};
    }

    public static h5e valueOf(String str) {
        return (h5e) Enum.valueOf(h5e.class, str);
    }

    public static h5e[] values() {
        return (h5e[]) o.clone();
    }
}
