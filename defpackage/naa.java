package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class naa {
    public static final naa a;
    public static final naa b;
    public static final /* synthetic */ naa[] c;

    static {
        naa naaVar = new naa("BUTTON", 0);
        a = naaVar;
        naa naaVar2 = new naa("ICON", 1);
        b = naaVar2;
        c = new naa[]{naaVar, naaVar2};
    }

    public static naa valueOf(String str) {
        return (naa) Enum.valueOf(naa.class, str);
    }

    public static naa[] values() {
        return (naa[]) c.clone();
    }
}
