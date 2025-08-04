package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class n2f {
    public static final /* synthetic */ n2f[] X;
    public static final /* synthetic */ pz4 Y;
    public static final n2f b;
    public static final n2f c;
    public static final n2f o;
    public final qjb a;

    static {
        n2f n2fVar = new n2f("WITHOUT_COMPRESS", 0, qjb.P_1080);
        b = n2fVar;
        n2f n2fVar2 = new n2f("OPTIMAL", 1, qjb.P_720);
        c = n2fVar2;
        n2f n2fVar3 = new n2f("MAXIMUM", 2, qjb.P_480);
        o = n2fVar3;
        n2f[] n2fVarArr = {n2fVar, n2fVar2, n2fVar3};
        X = n2fVarArr;
        Y = new pz4(n2fVarArr);
    }

    public n2f(String str, int i, qjb qjbVar) {
        this.a = qjbVar;
    }

    public static n2f valueOf(String str) {
        return (n2f) Enum.valueOf(n2f.class, str);
    }

    public static n2f[] values() {
        return (n2f[]) X.clone();
    }
}
