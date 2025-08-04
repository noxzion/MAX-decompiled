package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class rhb {
    public static final rhb a;
    public static final /* synthetic */ rhb[] b;

    static {
        rhb rhbVar = new rhb("DEFAULT", 0);
        a = rhbVar;
        b = new rhb[]{rhbVar, new rhb("SIGNED", 1), new rhb("FIXED", 2)};
    }

    public static rhb valueOf(String str) {
        return (rhb) Enum.valueOf(rhb.class, str);
    }

    public static rhb[] values() {
        return (rhb[]) b.clone();
    }
}
