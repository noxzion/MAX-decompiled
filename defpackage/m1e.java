package defpackage;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class m1e implements e75 {
    public bpe Z;
    public final u1e a;
    public final xu5 c;
    public final ArrayList o;
    public int w0;
    public int x0;
    public long[] y0;
    public long z0;
    public final m54 b = new m54();
    public byte[] Y = oze.f;
    public final ija X = new ija();

    public m1e(u1e u1eVar, xu5 xu5Var) {
        this.a = u1eVar;
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.m = c49.l("application/x-media3-cues");
        uu5VarA.i = xu5Var.n;
        uu5VarA.G = u1eVar.R();
        this.c = new xu5(uu5VarA);
        this.o = new ArrayList();
        this.x0 = 0;
        this.y0 = oze.g;
        this.z0 = -9223372036854775807L;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        oyb.k(this.x0 == 0);
        bpe bpeVarMo130B = i75Var.mo130B(0, 3);
        this.Z = bpeVarMo130B;
        bpeVarMo130B.e(this.c);
        i75Var.w();
        i75Var.M(new rv6(-9223372036854775807L, new long[]{0}, new long[]{0}));
        this.x0 = 1;
    }

    public final void a(l1e l1eVar) {
        oyb.l(this.Z);
        byte[] bArr = l1eVar.b;
        int length = bArr.length;
        ija ijaVar = this.X;
        ijaVar.getClass();
        ijaVar.E(bArr.length, bArr);
        this.Z.b(ijaVar, length, 0);
        this.Z.a(l1eVar.a, 1, length, 0, null);
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        int i = this.x0;
        oyb.k((i == 0 || i == 5) ? false : true);
        this.z0 = j2;
        if (this.x0 == 2) {
            this.x0 = 1;
        }
        if (this.x0 == 4) {
            this.x0 = 3;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        int i = this.x0;
        oyb.k((i == 0 || i == 5) ? false : true);
        if (this.x0 == 1) {
            int iL = ((r74) g75Var).c != -1 ? xie.l(((r74) g75Var).c) : 1024;
            if (iL > this.Y.length) {
                this.Y = new byte[iL];
            }
            this.w0 = 0;
            this.x0 = 2;
        }
        int i2 = this.x0;
        ArrayList arrayList = this.o;
        if (i2 == 2) {
            byte[] bArr = this.Y;
            if (bArr.length == this.w0) {
                this.Y = Arrays.copyOf(bArr, bArr.length + LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
            }
            byte[] bArr2 = this.Y;
            int i3 = this.w0;
            r74 r74Var = (r74) g75Var;
            int i4 = r74Var.read(bArr2, i3, bArr2.length - i3);
            if (i4 != -1) {
                this.w0 += i4;
            }
            long j = r74Var.c;
            if ((j != -1 && this.w0 == j) || i4 == -1) {
                try {
                    long j2 = this.z0;
                    this.a.Q(this.Y, 0, this.w0, j2 != -9223372036854775807L ? new t1e(j2, true) : t1e.c, new sic(19, this));
                    Collections.sort(arrayList);
                    this.y0 = new long[arrayList.size()];
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        this.y0[i5] = ((l1e) arrayList.get(i5)).a;
                    }
                    this.Y = oze.f;
                    this.x0 = 4;
                } catch (RuntimeException e) {
                    throw ParserException.a(e, "SubtitleParser failed.");
                }
            }
        }
        if (this.x0 == 3) {
            if (((r74) g75Var).f(((r74) g75Var).c != -1 ? xie.l(((r74) g75Var).c) : LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) == -1) {
                long j3 = this.z0;
                for (int iF = j3 == -9223372036854775807L ? 0 : oze.f(this.y0, j3, true); iF < arrayList.size(); iF++) {
                    a((l1e) arrayList.get(iF));
                }
                this.x0 = 4;
            }
        }
        return this.x0 == 4 ? -1 : 0;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        return true;
    }

    @Override // defpackage.e75
    public final void release() {
        if (this.x0 == 5) {
            return;
        }
        this.a.reset();
        this.x0 = 5;
    }
}
