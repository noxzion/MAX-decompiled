package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class paa {
    public static final /* synthetic */ paa[] X;
    public static final paa a;
    public static final paa b;
    public static final paa c;
    public static final paa o;

    static {
        paa paaVar = new paa("COLLAPSED", 0);
        a = paaVar;
        paa paaVar2 = new paa("ANIMATING_COLLAPSE", 1);
        b = paaVar2;
        paa paaVar3 = new paa("EXPANDED", 2);
        c = paaVar3;
        paa paaVar4 = new paa("ANIMATING_EXPAND", 3);
        o = paaVar4;
        X = new paa[]{paaVar, paaVar2, paaVar3, paaVar4};
    }

    public static paa valueOf(String str) {
        return (paa) Enum.valueOf(paa.class, str);
    }

    public static paa[] values() {
        return (paa[]) X.clone();
    }
}
