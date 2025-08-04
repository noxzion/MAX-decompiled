package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class x47 implements d75 {
    public h75 b;
    public int c;
    public int d;
    public int e;
    public o69 g;
    public f75 h;
    public xw2 i;
    public p79 j;
    public final yze a = new yze(6);
    public long f = -1;

    public final void a() {
        b(new w29[0]);
        h75 h75Var = this.b;
        h75Var.getClass();
        h75Var.w();
        this.b.K(new si5(-9223372036854775807L));
        this.c = 6;
    }

    public final void b(w29... w29VarArr) {
        h75 h75Var = this.b;
        h75Var.getClass();
        ape apeVarB = h75Var.B(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 4);
        tu5 tu5Var = new tu5();
        tu5Var.j = "image/jpeg";
        tu5Var.i = new y29(w29VarArr);
        apeVarB.d(new vu5(tu5Var));
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            p79 p79Var = this.j;
            p79Var.getClass();
            p79Var.d(j, j2);
        }
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.b = h75Var;
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        q74 q74Var = (q74) f75Var;
        yze yzeVar = this.a;
        yzeVar.E(2);
        q74Var.r(yzeVar.a, 0, 2, false);
        if (yzeVar.A() != 65496) {
            return false;
        }
        yzeVar.E(2);
        q74Var.r(yzeVar.a, 0, 2, false);
        int iA = yzeVar.A();
        this.d = iA;
        if (iA == 65504) {
            yzeVar.E(2);
            q74Var.r(yzeVar.a, 0, 2, false);
            q74Var.b(yzeVar.A() - 2, false);
            yzeVar.E(2);
            q74Var.r(yzeVar.a, 0, 2, false);
            this.d = yzeVar.A();
        }
        if (this.d != 65505) {
            return false;
        }
        q74Var.b(2, false);
        yzeVar.E(6);
        q74Var.r(yzeVar.a, 0, 6, false);
        return yzeVar.w() == 1165519206 && yzeVar.A() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015d  */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r26, defpackage.le4 r27) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x47.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
        p79 p79Var = this.j;
        if (p79Var != null) {
            p79Var.getClass();
        }
    }
}
