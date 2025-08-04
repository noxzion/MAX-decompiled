package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fq1 implements hq1 {
    public static final fq1 a;
    public static final /* synthetic */ fq1[] b;

    static {
        fq1 fq1Var = new fq1("CALL_BY_LINK", 0);
        a = fq1Var;
        b = new fq1[]{fq1Var};
    }

    public static fq1 valueOf(String str) {
        return (fq1) Enum.valueOf(fq1.class, str);
    }

    public static fq1[] values() {
        return (fq1[]) b.clone();
    }

    @Override // defpackage.hq1
    public final String a() {
        return "CALL_BY_LINK";
    }
}
