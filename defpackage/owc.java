package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class owc {
    public static final owc a;
    public static final owc b;
    public static final /* synthetic */ owc[] c;

    static {
        owc owcVar = new owc("START", 0);
        a = owcVar;
        owc owcVar2 = new owc("FINISH", 1);
        b = owcVar2;
        c = new owc[]{owcVar, owcVar2};
    }

    public static owc valueOf(String str) {
        return (owc) Enum.valueOf(owc.class, str);
    }

    public static owc[] values() {
        return (owc[]) c.clone();
    }
}
