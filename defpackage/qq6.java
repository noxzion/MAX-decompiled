package defpackage;

/* loaded from: classes.dex */
public interface qq6 extends q0c {
    public static final z80 z = new z80(Integer.TYPE, null, "camerax.core.imageInput.inputFormat");
    public static final z80 A = new z80(zq4.class, null, "camerax.core.imageInput.inputDynamicRange");

    default int getInputFormat() {
        return ((Integer) h(z)).intValue();
    }

    default zq4 n() {
        zq4 zq4Var = (zq4) d(A, zq4.c);
        zq4Var.getClass();
        return zq4Var;
    }
}
