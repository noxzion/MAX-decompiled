package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yta {
    public static final yta a;
    public static final yta b;
    public static final yta c;
    public static final /* synthetic */ yta[] o;

    static {
        yta ytaVar = new yta("CHAT", 0);
        a = ytaVar;
        yta ytaVar2 = new yta("CONTACT", 1);
        b = ytaVar2;
        yta ytaVar3 = new yta("PHONE", 2);
        c = ytaVar3;
        o = new yta[]{ytaVar, ytaVar2, ytaVar3};
    }

    public static yta valueOf(String str) {
        return (yta) Enum.valueOf(yta.class, str);
    }

    public static yta[] values() {
        return (yta[]) o.clone();
    }
}
