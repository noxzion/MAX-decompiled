package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class nna {
    public static final nna a;
    public static final nna b;
    public static final /* synthetic */ nna[] c;

    static {
        nna nnaVar = new nna("GRANTED", 0);
        a = nnaVar;
        nna nnaVar2 = new nna("DENIED", 1);
        b = nnaVar2;
        c = new nna[]{nnaVar, nnaVar2};
    }

    public static nna valueOf(String str) {
        return (nna) Enum.valueOf(nna.class, str);
    }

    public static nna[] values() {
        return (nna[]) c.clone();
    }
}
