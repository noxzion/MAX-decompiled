package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class cwa {
    public static final cwa a;
    public static final cwa b;
    public static final /* synthetic */ cwa[] c;

    static {
        cwa cwaVar = new cwa("TOP", 0);
        a = cwaVar;
        cwa cwaVar2 = new cwa("BOTTOM", 1);
        b = cwaVar2;
        c = new cwa[]{cwaVar, cwaVar2};
    }

    public static cwa valueOf(String str) {
        return (cwa) Enum.valueOf(cwa.class, str);
    }

    public static cwa[] values() {
        return (cwa[]) c.clone();
    }
}
