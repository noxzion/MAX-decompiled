package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class xcd {
    public static final xcd a;
    public static final xcd b;
    public static final /* synthetic */ xcd[] c;

    static {
        xcd xcdVar = new xcd("NONE", 0);
        a = xcdVar;
        xcd xcdVar2 = new xcd("SURFACE", 1);
        b = xcdVar2;
        c = new xcd[]{xcdVar, xcdVar2};
    }

    public static xcd valueOf(String str) {
        return (xcd) Enum.valueOf(xcd.class, str);
    }

    public static xcd[] values() {
        return (xcd[]) c.clone();
    }
}
