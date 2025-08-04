package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class je1 {
    public static final je1 a;
    public static final je1 b;
    public static final je1 c;
    public static final /* synthetic */ je1[] o;

    static {
        je1 je1Var = new je1("CREATOR", 0);
        a = je1Var;
        je1 je1Var2 = new je1("ADMIN", 1);
        b = je1Var2;
        je1 je1Var3 = new je1("SPEAKER", 2);
        c = je1Var3;
        o = new je1[]{je1Var, je1Var2, je1Var3};
    }

    public static je1 valueOf(String str) {
        return (je1) Enum.valueOf(je1.class, str);
    }

    public static je1[] values() {
        return (je1[]) o.clone();
    }
}
