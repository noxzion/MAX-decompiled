package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s07 {
    public static final s07 a;
    public static final s07 b;
    public static final s07 c;
    public static final /* synthetic */ s07[] o;

    static {
        s07 s07Var = new s07("INVITE_BY_PHONE", 0);
        a = s07Var;
        s07 s07Var2 = new s07("INVITE_BY_QR", 1);
        b = s07Var2;
        s07 s07Var3 = new s07("INVITE_BY_LINK", 2);
        c = s07Var3;
        o = new s07[]{s07Var, s07Var2, s07Var3};
    }

    public static s07 valueOf(String str) {
        return (s07) Enum.valueOf(s07.class, str);
    }

    public static s07[] values() {
        return (s07[]) o.clone();
    }
}
