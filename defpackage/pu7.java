package defpackage;

import java.util.LinkedHashSet;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v0 pu7, still in use, count: 1, list:
  (r10v0 pu7) from 0x009b: FILLED_NEW_ARRAY (r10v0 pu7), (r11v0 pu7), (r12v0 pu7), (r15v0 pu7) A[WRAPPED] elemType: pu7
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class pu7 {
    /* JADX INFO: Fake field, exist only in values array */
    EF10(arb.markdown_original, cic.C0),
    /* JADX INFO: Fake field, exist only in values array */
    EF11(arb.markdown_heading, cic.z0),
    /* JADX INFO: Fake field, exist only in values array */
    EF12(arb.markdown_bold, cic.x0),
    /* JADX INFO: Fake field, exist only in values array */
    EF15(arb.markdown_code, cic.y0),
    /* JADX INFO: Fake field, exist only in values array */
    EF13(arb.markdown_italic, cic.A0),
    /* JADX INFO: Fake field, exist only in values array */
    EF14(arb.markdown_underline, cic.F0),
    /* JADX INFO: Fake field, exist only in values array */
    EF9(arb.markdown_mono, cic.B0),
    /* JADX INFO: Fake field, exist only in values array */
    EF8(arb.markdown_strikethrough, cic.E0),
    /* JADX INFO: Fake field, exist only in values array */
    EF7(arb.markdown_link, cic.w0),
    /* JADX INFO: Fake field, exist only in values array */
    EF6(arb.markdown_regular, cic.D0);

    public static final LinkedHashSet X;
    public static final om3 c;
    public static final LinkedHashSet o;
    public final int a;
    public final int b;

    static {
        pu7 pu7Var = EF11;
        pu7 pu7Var2 = EF12;
        pu7 pu7Var3 = EF15;
        c = new om3();
        o = z3d.E(pu7Var, pu7Var, pu7Var2, pu7Var3);
        X = z3d.E(pu7Var, pu7Var2, pu7Var, pu7Var, pu7Var, pu7Var, pu7Var3, pu7Var, pu7Var);
    }

    public pu7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static pu7 valueOf(String str) {
        return (pu7) Enum.valueOf(pu7.class, str);
    }

    public static pu7[] values() {
        return (pu7[]) Y.clone();
    }
}
