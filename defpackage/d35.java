package defpackage;

import android.media.MediaCodec;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d35 extends c35 {
    public final boolean T0;
    public final k13 U0;
    public final int V0;
    public final ArrayList W0;
    public juc X0;
    public int Y0;

    public d35(boolean z, jg8 jg8Var, int i, xw2 xw2Var, zs zsVar) {
        super(2, xw2Var, zsVar);
        this.T0 = z;
        this.U0 = jg8Var;
        this.V0 = i;
        this.W0 = new ArrayList();
    }

    @Override // defpackage.c35
    public final boolean G() throws ExportException {
        if (this.J0.d()) {
            this.I0.e();
            this.K0 = true;
            return false;
        }
        w54 w54Var = this.J0;
        MediaCodec.BufferInfo bufferInfo = w54Var.f(false) ? w54Var.a : null;
        if (bufferInfo == null) {
            return false;
        }
        long j = bufferInfo.presentationTimeUs;
        long j2 = j - this.G0;
        if (j2 >= 0) {
            ArrayList arrayList = this.W0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Long) arrayList.get(i)).longValue() == j) {
                    arrayList.remove(i);
                }
            }
            if (this.I0.c() == this.Y0 || !this.I0.h(j2)) {
                return false;
            }
            this.J0.j(j2, true);
            return true;
        }
        this.J0.i();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.c35
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(defpackage.xu5 r4) {
        /*
            r3 = this;
            ojc r0 = r3.I0
            defpackage.oyb.l(r0)
            z23 r0 = r4.A
            boolean r0 = defpackage.z23.g(r0)
            if (r0 == 0) goto L13
            int r0 = r3.V0
            r1 = 1
            if (r0 != r1) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            ojc r0 = r3.I0
            android.view.Surface r0 = r0.a()
            r0.getClass()
            k13 r2 = r3.U0
            w54 r4 = r2.b(r4, r0, r1)
            r3.J0 = r4
            int r4 = r4.f
            r3.Y0 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.H(xu5):void");
    }

    @Override // defpackage.c35
    public final void J(n24 n24Var) {
        long j = n24Var.Z;
        if (j < this.A0) {
            this.W0.add(Long.valueOf(j));
        }
    }

    @Override // defpackage.c35
    public final void K(xu5 xu5Var) {
        if (this.T0) {
            this.X0 = new juc(xu5Var);
        }
    }

    @Override // defpackage.c35
    public final xu5 L(xu5 xu5Var) {
        if (this.V0 != 3 || !z23.g(xu5Var.A)) {
            return xu5Var;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.z = z23.h;
        return uu5VarA.a();
    }

    @Override // defpackage.c35
    public final xu5 M(xu5 xu5Var) {
        z23 z23Var = xu5Var.A;
        if (z23Var == null || !z23Var.e()) {
            z23Var = z23.h;
        }
        if (this.V0 == 1 && z23.g(z23Var)) {
            z23Var = z23.h;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.z = z23Var;
        return new xu5(uu5VarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ed A[EDGE_INSN: B:60:0x00ed->B:61:0x00ee BREAK  A[LOOP:1: B:52:0x00d4->B:58:0x00e8]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
    @Override // defpackage.c35
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean P(defpackage.n24 r19) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.P(n24):boolean");
    }

    @Override // defpackage.qi0
    public final String l() {
        return "ExoAssetLoaderVideoRenderer";
    }
}
