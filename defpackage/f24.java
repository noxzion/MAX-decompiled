package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class f24 extends h24 {
    public final ngb j;
    public final nfc k;

    public f24(i24 i24Var, ah0 ah0Var, z4b z4bVar, ngb ngbVar, nfc nfcVar, boolean z, int i) {
        super(i24Var, ah0Var, z4bVar, z, i);
        this.j = ngbVar;
        this.k = nfcVar;
        this.h = 0;
    }

    @Override // defpackage.h24
    public final int n(ax4 ax4Var) {
        return this.j.f;
    }

    @Override // defpackage.h24
    public final et6 o() {
        int i = this.j.e;
        ((j06) this.k.b).getClass();
        boolean z = i >= 0;
        et6 et6Var = new et6();
        et6Var.a = i;
        et6Var.b = z;
        et6Var.c = false;
        return et6Var;
    }

    @Override // defpackage.h24
    public final synchronized boolean u(ax4 ax4Var, int i) {
        int iIntValue;
        if (ax4Var == null) {
            return false;
        }
        try {
            boolean zE = this.g.e(ax4Var, i);
            if (ah0.b(i) || ah0.l(i, 8)) {
                if (!ah0.l(i, 4) && ax4.m0(ax4Var)) {
                    ax4Var.n0();
                    if (ax4Var.c == o84.a) {
                        if (!this.j.b(ax4Var)) {
                            return false;
                        }
                        int i2 = this.j.e;
                        int i3 = this.h;
                        if (i2 <= i3) {
                            return false;
                        }
                        ((j06) this.k.b).getClass();
                        List list = Collections.EMPTY_LIST;
                        if (list != null && !list.isEmpty()) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= list.size()) {
                                    iIntValue = Integer.MAX_VALUE;
                                    break;
                                }
                                if (((Integer) list.get(i4)).intValue() > i3) {
                                    iIntValue = ((Integer) list.get(i4)).intValue();
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            iIntValue = i3 + 1;
                        }
                        if (i2 < iIntValue && !this.j.g) {
                            return false;
                        }
                        this.h = i2;
                    }
                }
            }
            return zE;
        } catch (Throwable th) {
            throw th;
        }
    }
}
