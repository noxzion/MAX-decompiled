package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class uib implements d75 {
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;
    public mi5 i;
    public h75 j;
    public boolean k;
    public final bke a = new bke(0);
    public final yze c = new yze(4096);
    public final SparseArray b = new SparseArray();
    public final rib d = new rib(0);

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        long j3;
        bke bkeVar = this.a;
        synchronized (bkeVar) {
            j3 = bkeVar.b;
        }
        boolean z = j3 == -9223372036854775807L;
        if (!z) {
            long jC = bkeVar.c();
            z = (jC == -9223372036854775807L || jC == 0 || jC == j2) ? false : true;
        }
        if (z) {
            bkeVar.d(j2);
        }
        mi5 mi5Var = this.i;
        if (mi5Var != null) {
            mi5Var.e(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.b;
            if (i >= sparseArray.size()) {
                return;
            }
            sib sibVar = (sib) sparseArray.valueAt(i);
            sibVar.f = false;
            sibVar.a.a();
            i++;
        }
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.j = h75Var;
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        q74 q74Var = (q74) f75Var;
        q74Var.r(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        q74Var.b(bArr[13] & 7, false);
        q74Var.r(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0233  */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r29, defpackage.le4 r30) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uib.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
