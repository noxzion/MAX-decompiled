package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class yfc {
    public static final yfc X;
    public static final yfc Y;
    public static final yfc Z;
    public static final yfc a;
    public static final yfc b;
    public static final yfc c;
    public static final yfc o;
    public static final yfc w0;
    public static final /* synthetic */ yfc[] x0;

    static {
        yfc yfcVar = new yfc("NEUTRAL", 0);
        a = yfcVar;
        yfc yfcVar2 = new yfc("POSITIVE", 1);
        b = yfcVar2;
        yfc yfcVar3 = new yfc("NEGATIVE", 2);
        c = yfcVar3;
        yfc yfcVar4 = new yfc("SELECTED", 3);
        o = yfcVar4;
        yfc yfcVar5 = new yfc("CONTRAST", 4);
        X = yfcVar5;
        yfc yfcVar6 = new yfc("INACTIVE", 5);
        Y = yfcVar6;
        yfc yfcVar7 = new yfc("SELECTED_THEMED", 6);
        Z = yfcVar7;
        yfc yfcVar8 = new yfc("NONE", 7);
        w0 = yfcVar8;
        x0 = new yfc[]{yfcVar, yfcVar2, yfcVar3, yfcVar4, yfcVar5, yfcVar6, yfcVar7, yfcVar8};
    }

    public static yfc valueOf(String str) {
        return (yfc) Enum.valueOf(yfc.class, str);
    }

    public static yfc[] values() {
        return (yfc[]) x0.clone();
    }
}
