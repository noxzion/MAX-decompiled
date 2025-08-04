package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class kva {
    public static final kva a;
    public static final kva b;
    public static final /* synthetic */ kva[] c;

    static {
        kva kvaVar = new kva("COVER", 0);
        a = kvaVar;
        kva kvaVar2 = new kva("FIT", 1);
        b = kvaVar2;
        c = new kva[]{kvaVar, kvaVar2};
    }

    public static kva valueOf(String str) {
        return (kva) Enum.valueOf(kva.class, str);
    }

    public static kva[] values() {
        return (kva[]) c.clone();
    }
}
