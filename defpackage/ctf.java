package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ctf {
    public static final ctf X;
    public static final ctf Y;
    public static final /* synthetic */ ctf[] Z;
    public static final ctf a;
    public static final ctf b;
    public static final ctf c;
    public static final ctf o;

    static {
        ctf ctfVar = new ctf("ENQUEUED", 0);
        a = ctfVar;
        ctf ctfVar2 = new ctf("RUNNING", 1);
        b = ctfVar2;
        ctf ctfVar3 = new ctf("SUCCEEDED", 2);
        c = ctfVar3;
        ctf ctfVar4 = new ctf("FAILED", 3);
        o = ctfVar4;
        ctf ctfVar5 = new ctf("BLOCKED", 4);
        X = ctfVar5;
        ctf ctfVar6 = new ctf("CANCELLED", 5);
        Y = ctfVar6;
        Z = new ctf[]{ctfVar, ctfVar2, ctfVar3, ctfVar4, ctfVar5, ctfVar6};
    }

    public static ctf valueOf(String str) {
        return (ctf) Enum.valueOf(ctf.class, str);
    }

    public static ctf[] values() {
        return (ctf[]) Z.clone();
    }

    public final boolean a() {
        return this == c || this == o || this == Y;
    }
}
