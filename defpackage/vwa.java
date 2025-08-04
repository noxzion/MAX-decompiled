package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class vwa {
    public static final g02 b;
    public static final /* synthetic */ vwa[] c;
    public static final /* synthetic */ pz4 o;
    public final int a;

    static {
        vwa[] vwaVarArr = {new vwa("CALL", 0, 1), new vwa("VIDEO", 1, 2)};
        c = vwaVarArr;
        o = new pz4(vwaVarArr);
        b = new g02(15);
    }

    public vwa(String str, int i, int i2) {
        this.a = i2;
    }

    public static vwa valueOf(String str) {
        return (vwa) Enum.valueOf(vwa.class, str);
    }

    public static vwa[] values() {
        return (vwa[]) c.clone();
    }
}
