package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class wfd {
    public static final mk9 b;
    public static final /* synthetic */ wfd[] c;
    public static final /* synthetic */ pz4 o;
    public final String a;

    static {
        wfd[] wfdVarArr = {new wfd("CANCELED", 0, "CANCELED"), new wfd("REJECTED", 1, "REJECTED"), new wfd("HUNGUP", 2, "HUNGUP"), new wfd("MISSED", 3, "MISSED"), new wfd("TIMEOUT", 4, "TIMEOUT"), new wfd("BUSY", 5, "BUSY"), new wfd("FAILED", 6, "FAILED"), new wfd("REMOVED", 7, "REMOVED"), new wfd("ANOTHER_DEVICE", 8, "ANOTHER_DEVICE"), new wfd("KILLED", 9, "KILLED"), new wfd("CALL_TIMEOUT", 10, "CALL_TIMEOUT")};
        c = wfdVarArr;
        o = new pz4(wfdVarArr);
        b = new mk9(16);
    }

    public wfd(String str, int i, String str2) {
        this.a = str2;
    }

    public static final wfd a(String str) {
        Object next;
        b.getClass();
        pz4 pz4Var = o;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (hhd.f(((wfd) next).a, str)) {
                break;
            }
        }
        return (wfd) next;
    }

    public static wfd valueOf(String str) {
        return (wfd) Enum.valueOf(wfd.class, str);
    }

    public static wfd[] values() {
        return (wfd[]) c.clone();
    }
}
