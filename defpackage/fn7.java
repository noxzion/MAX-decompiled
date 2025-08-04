package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fn7 {
    public static final lk9 a;
    public static final fn7 b;
    public static final /* synthetic */ fn7[] c;
    public static final /* synthetic */ pz4 o;

    static {
        fn7 fn7Var = new fn7("SEND_ON_ANY_NETWORK", 0);
        b = fn7Var;
        fn7[] fn7VarArr = {fn7Var};
        c = fn7VarArr;
        o = new pz4(fn7VarArr);
        a = new lk9();
    }

    public static fn7 valueOf(String str) {
        return (fn7) Enum.valueOf(fn7.class, str);
    }

    public static fn7[] values() {
        return (fn7[]) c.clone();
    }
}
