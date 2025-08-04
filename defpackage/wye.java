package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class wye {
    public static final /* synthetic */ wye[] X;
    public static final wye a;
    public static final wye b;
    public static final wye c;
    public static final wye o;

    static {
        wye wyeVar = new wye("ALL", 0);
        a = wyeVar;
        wye wyeVar2 = new wye("USER_FOLDER", 1);
        b = wyeVar2;
        wye wyeVar3 = new wye("CREATE_FOLDER", 2);
        c = wyeVar3;
        wye wyeVar4 = new wye("RECOMMENDED_FOLDER", 3);
        o = wyeVar4;
        X = new wye[]{wyeVar, wyeVar2, wyeVar3, wyeVar4};
    }

    public static wye valueOf(String str) {
        return (wye) Enum.valueOf(wye.class, str);
    }

    public static wye[] values() {
        return (wye[]) X.clone();
    }
}
