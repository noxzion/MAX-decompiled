package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class to5 implements d75 {
    public final yze a = new yze(4);
    public final yze b = new yze(9);
    public final yze c = new yze(11);
    public final yze d = new yze(3, false);
    public final ooc e;
    public h75 f;
    public int g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public h60 o;
    public u8f p;

    public to5() {
        ooc oocVar = new ooc(10, new xp4());
        oocVar.c = -9223372036854775807L;
        oocVar.o = new long[0];
        oocVar.X = new long[0];
        this.e = oocVar;
        this.g = 1;
    }

    public final yze a(q74 q74Var) {
        int i = this.l;
        yze yzeVar = this.d;
        byte[] bArr = yzeVar.a;
        if (i > bArr.length) {
            yzeVar.F(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            yzeVar.H(0);
        }
        yzeVar.G(this.l);
        q74Var.i(yzeVar.a, 0, this.l, false);
        return yzeVar;
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.f = h75Var;
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        yze yzeVar = this.a;
        q74 q74Var = (q74) f75Var;
        q74Var.r(yzeVar.a, 0, 3, false);
        yzeVar.H(0);
        if (yzeVar.x() != 4607062) {
            return false;
        }
        q74Var.r(yzeVar.a, 0, 2, false);
        yzeVar.H(0);
        if ((yzeVar.A() & 250) != 0) {
            return false;
        }
        q74Var.r(yzeVar.a, 0, 4, false);
        yzeVar.H(0);
        int iH = yzeVar.h();
        q74Var.Y = 0;
        q74Var.b(iH, false);
        q74Var.r(yzeVar.a, 0, 4, false);
        yzeVar.H(0);
        return yzeVar.h() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0006 A[SYNTHETIC] */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r16, defpackage.le4 r17) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to5.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
