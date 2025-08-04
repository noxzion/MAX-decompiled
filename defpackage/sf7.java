package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class sf7 {
    public static final sf7 X;
    public static final sf7 Y;
    public static final /* synthetic */ sf7[] Z;
    public static final sf7 a;
    public static final sf7 b;
    public static final sf7 c;
    public static final sf7 o;
    public static final /* synthetic */ pz4 w0;

    static {
        sf7 sf7Var = new sf7("URL", 0);
        a = sf7Var;
        sf7 sf7Var2 = new sf7("HASH_TAG", 1);
        b = sf7Var2;
        sf7 sf7Var3 = new sf7("BOT_COMMAND", 2);
        c = sf7Var3;
        sf7 sf7Var4 = new sf7("PROFILE_TAG", 3);
        o = sf7Var4;
        sf7 sf7Var5 = new sf7("MENTION", 4);
        X = sf7Var5;
        sf7 sf7Var6 = new sf7("ML_ENTRY", 5);
        sf7 sf7Var7 = new sf7("MARKDOWN_LINK", 6);
        Y = sf7Var7;
        sf7[] sf7VarArr = {sf7Var, sf7Var2, sf7Var3, sf7Var4, sf7Var5, sf7Var6, sf7Var7};
        Z = sf7VarArr;
        w0 = new pz4(sf7VarArr);
    }

    public static sf7 valueOf(String str) {
        return (sf7) Enum.valueOf(sf7.class, str);
    }

    public static sf7[] values() {
        return (sf7[]) Z.clone();
    }
}
