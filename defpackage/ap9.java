package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ap9 {
    public static final ap9 a;
    public static final /* synthetic */ ap9[] b;

    static {
        ap9 ap9Var = new ap9("COMPLETE", 0);
        a = ap9Var;
        b = new ap9[]{ap9Var};
    }

    public static boolean a(bw9 bw9Var, Object obj) {
        if (obj == a) {
            bw9Var.b();
            return true;
        }
        if (obj instanceof yo9) {
            bw9Var.onError(((yo9) obj).a);
            return true;
        }
        bw9Var.c(obj);
        return false;
    }

    public static boolean b(bw9 bw9Var, Object obj) {
        if (obj == a) {
            bw9Var.b();
            return true;
        }
        if (obj instanceof yo9) {
            bw9Var.onError(((yo9) obj).a);
            return true;
        }
        if (obj instanceof xo9) {
            bw9Var.d(((xo9) obj).a);
            return false;
        }
        bw9Var.c(obj);
        return false;
    }

    public static ap9 valueOf(String str) {
        return (ap9) Enum.valueOf(ap9.class, str);
    }

    public static ap9[] values() {
        return (ap9[]) b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
