package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class eyb implements d75 {
    public final vu5 a;
    public ape c;
    public int e;
    public long f;
    public int g;
    public int h;
    public final yze b = new yze(9);
    public int d = 0;

    public eyb(vu5 vu5Var) {
        this.a = vu5Var;
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        this.d = 0;
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        h75Var.K(new si5(-9223372036854775807L));
        ape apeVarB = h75Var.B(0, 3);
        this.c = apeVarB;
        apeVarB.d(this.a);
        h75Var.w();
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) {
        yze yzeVar = this.b;
        yzeVar.E(8);
        ((q74) f75Var).r(yzeVar.a, 0, 8, false);
        return yzeVar.h() == 1380139777;
    }

    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws IOException {
        swb.i(this.c);
        while (true) {
            int i = this.d;
            yze yzeVar = this.b;
            if (i == 0) {
                yzeVar.E(8);
                if (!((q74) f75Var).i(yzeVar.a, 0, 8, true)) {
                    return -1;
                }
                if (yzeVar.h() != 1380139777) {
                    throw new IOException("Input not RawCC");
                }
                this.e = yzeVar.v();
                this.d = 1;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException();
                    }
                    while (this.g > 0) {
                        yzeVar.E(3);
                        ((q74) f75Var).i(yzeVar.a, 0, 3, false);
                        this.c.c(3, yzeVar);
                        this.h += 3;
                        this.g--;
                    }
                    int i2 = this.h;
                    if (i2 > 0) {
                        this.c.b(this.f, 1, i2, 0, null);
                    }
                    this.d = 1;
                    return 0;
                }
                int i3 = this.e;
                if (i3 == 0) {
                    yzeVar.E(5);
                    if (!((q74) f75Var).i(yzeVar.a, 0, 5, true)) {
                        break;
                    }
                    this.f = (yzeVar.w() * 1000) / 45;
                    this.g = yzeVar.v();
                    this.h = 0;
                    this.d = 2;
                } else {
                    if (i3 != 1) {
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("Unsupported version number: ");
                        sb.append(i3);
                        throw ParserException.a(null, sb.toString());
                    }
                    yzeVar.E(9);
                    if (!((q74) f75Var).i(yzeVar.a, 0, 9, true)) {
                        break;
                    }
                    this.f = yzeVar.p();
                    this.g = yzeVar.v();
                    this.h = 0;
                    this.d = 2;
                }
            }
        }
        this.d = 0;
        return -1;
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
