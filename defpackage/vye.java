package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vye {
    public static final /* synthetic */ vye[] X;
    public static final vye a;
    public static final vye b;
    public static final vye c;
    public static final vye o;

    static {
        vye vyeVar = new vye("ENABLED", 0);
        a = vyeVar;
        vye vyeVar2 = new vye("DISABLED", 1);
        b = vyeVar2;
        vye vyeVar3 = new vye("USER_IGNORED", 2);
        c = vyeVar3;
        vye vyeVar4 = new vye("UNKNOWN", 3);
        o = vyeVar4;
        X = new vye[]{vyeVar, vyeVar2, vyeVar3, vyeVar4};
    }

    public static vye valueOf(String str) {
        return (vye) Enum.valueOf(vye.class, str);
    }

    public static vye[] values() {
        return (vye[]) X.clone();
    }
}
