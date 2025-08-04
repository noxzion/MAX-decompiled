package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class kje {
    public static final kje a;
    public static final kje b;
    public static final /* synthetic */ kje[] c;

    static {
        kje kjeVar = new kje("UPTIME", 0);
        a = kjeVar;
        kje kjeVar2 = new kje("REALTIME", 1);
        b = kjeVar2;
        c = new kje[]{kjeVar, kjeVar2};
    }

    public static kje valueOf(String str) {
        return (kje) Enum.valueOf(kje.class, str);
    }

    public static kje[] values() {
        return (kje[]) c.clone();
    }
}
