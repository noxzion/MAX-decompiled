package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class mvd {
    public static final mvd X;
    public static final /* synthetic */ mvd[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final gf6 b;
    public static final mvd c;
    public static final mvd o;
    public final String a;

    static {
        mvd mvdVar = new mvd("RECENT", 0, "recent");
        c = mvdVar;
        mvd mvdVar2 = new mvd("FAVORITE", 1, "favorite");
        o = mvdVar2;
        mvd mvdVar3 = new mvd("SET", 2, "set");
        X = mvdVar3;
        mvd[] mvdVarArr = {mvdVar, mvdVar2, mvdVar3};
        Y = mvdVarArr;
        Z = new pz4(mvdVarArr);
        b = new gf6(17);
    }

    public mvd(String str, int i, String str2) {
        this.a = str2;
    }

    public static mvd valueOf(String str) {
        return (mvd) Enum.valueOf(mvd.class, str);
    }

    public static mvd[] values() {
        return (mvd[]) Y.clone();
    }
}
