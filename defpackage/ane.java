package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ane {
    public static final ane a;
    public static final ane b;
    public static final ane c;
    public static final /* synthetic */ ane[] o;

    static {
        ane aneVar = new ane("DUMMY", 0);
        a = aneVar;
        ane aneVar2 = new ane("DIRECT", 1);
        b = aneVar2;
        ane aneVar3 = new ane("SERVER", 2);
        c = aneVar3;
        o = new ane[]{aneVar, aneVar2, aneVar3};
    }

    public static final ane a(String str) {
        return str.equals("DIRECT") ? b : str.equals("SERVER") ? c : a;
    }

    public static ane valueOf(String str) {
        return (ane) Enum.valueOf(ane.class, str);
    }

    public static ane[] values() {
        return (ane[]) o.clone();
    }
}
