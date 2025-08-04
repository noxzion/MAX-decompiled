package defpackage;

/* loaded from: classes.dex */
public final class e1e extends hcd implements zqd {
    @Override // defpackage.zqd
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) icd.c(this.w0, (this.x0 + ((int) ((r() + this.z0) - this.x0))) - 1)).intValue());
        }
        return numValueOf;
    }

    public final void y(int i) {
        synchronized (this) {
            g(Integer.valueOf(((Number) icd.c(this.w0, (this.x0 + ((int) ((r() + this.z0) - this.x0))) - 1)).intValue() + i));
        }
    }
}
