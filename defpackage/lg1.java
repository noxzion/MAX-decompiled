package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lg1 {
    public static final /* synthetic */ lg1[] a;
    public static final /* synthetic */ pz4 b;

    static {
        lg1[] lg1VarArr = {new lg1("LINK", 0), new lg1("CHAT", 1), new lg1("ONE_TO_ONE", 2), new lg1("ACTIVE", 3)};
        a = lg1VarArr;
        b = new pz4(lg1VarArr);
    }

    public static lg1 valueOf(String str) {
        return (lg1) Enum.valueOf(lg1.class, str);
    }

    public static lg1[] values() {
        return (lg1[]) a.clone();
    }
}
