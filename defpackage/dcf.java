package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class dcf {
    public static final dcf X;
    public static final dcf Y;
    public static final /* synthetic */ dcf[] Z;
    public static final dcf b;
    public static final dcf c;
    public static final dcf o;
    public static final /* synthetic */ pz4 w0;
    public final Integer a;

    static {
        dcf dcfVar = new dcf("None", 0, null);
        b = dcfVar;
        dcf dcfVar2 = new dcf("Timer", 1, Integer.valueOf(phc.p));
        c = dcfVar2;
        dcf dcfVar3 = new dcf("Send", 2, Integer.valueOf(phc.k));
        o = dcfVar3;
        dcf dcfVar4 = new dcf("Seen", 3, Integer.valueOf(phc.i));
        X = dcfVar4;
        dcf dcfVar5 = new dcf("Error", 4, Integer.valueOf(phc.I));
        Y = dcfVar5;
        dcf[] dcfVarArr = {dcfVar, dcfVar2, dcfVar3, dcfVar4, dcfVar5};
        Z = dcfVarArr;
        w0 = new pz4(dcfVarArr);
    }

    public dcf(String str, int i, Integer num) {
        this.a = num;
    }

    public static dcf valueOf(String str) {
        return (dcf) Enum.valueOf(dcf.class, str);
    }

    public static dcf[] values() {
        return (dcf[]) Z.clone();
    }
}
