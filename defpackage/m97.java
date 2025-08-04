package defpackage;

import androidx.media3.common.ParserException;
import java.util.Collections;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class m97 implements ys4 {
    public final String a;
    public final int b;
    public final ija c;
    public final wx1 d;
    public bpe e;
    public String f;
    public xu5 g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public m97(String str, int i) {
        this.a = str;
        this.b = i;
        ija ijaVar = new ija(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
        this.c = ijaVar;
        byte[] bArr = ijaVar.a;
        this.d = new wx1(bArr, bArr.length, 2, (byte) 0);
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.ys4
    public final void a() {
        this.h = 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // defpackage.ys4
    public final void f(ija ijaVar) throws ParserException {
        int i;
        int i2;
        boolean zH;
        oyb.l(this.e);
        while (ijaVar.a() > 0) {
            int i3 = this.h;
            if (i3 != 0) {
                if (i3 != 1) {
                    ija ijaVar2 = this.c;
                    wx1 wx1Var = this.d;
                    if (i3 == 2) {
                        int iU = ((this.k & (-225)) << 8) | ijaVar.u();
                        this.j = iU;
                        if (iU > ijaVar2.a.length) {
                            ijaVar2.D(iU);
                            byte[] bArr = ijaVar2.a;
                            wx1Var.getClass();
                            wx1Var.o(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = 3;
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(ijaVar.a(), this.j - this.i);
                        ijaVar.e(this.i, wx1Var.b, iMin);
                        int i4 = this.i + iMin;
                        this.i = i4;
                        if (i4 == this.j) {
                            wx1Var.q(0);
                            if (wx1Var.h()) {
                                if (this.m) {
                                }
                                this.h = 0;
                            } else {
                                this.m = true;
                                int i5 = wx1Var.i(1);
                                int i6 = i5 == 1 ? wx1Var.i(1) : 0;
                                this.n = i6;
                                if (i6 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i5 == 1) {
                                    wx1Var.i((wx1Var.i(2) + 1) * 8);
                                }
                                if (!wx1Var.h()) {
                                    throw ParserException.a(null, null);
                                }
                                this.o = wx1Var.i(6);
                                int i7 = wx1Var.i(4);
                                int i8 = wx1Var.i(3);
                                if (i7 != 0 || i8 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i5 == 0) {
                                    int iG = wx1Var.g();
                                    int iB = wx1Var.b();
                                    e eVarD = lp.D(wx1Var, true);
                                    this.v = eVarD.c;
                                    this.s = eVarD.a;
                                    this.u = eVarD.b;
                                    int iB2 = iB - wx1Var.b();
                                    wx1Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    wx1Var.j(iB2, bArr2);
                                    uu5 uu5Var = new uu5();
                                    uu5Var.a = this.f;
                                    uu5Var.m = c49.l("audio/mp4a-latm");
                                    uu5Var.i = this.v;
                                    uu5Var.A = this.u;
                                    uu5Var.B = this.s;
                                    uu5Var.p = Collections.singletonList(bArr2);
                                    uu5Var.d = this.a;
                                    uu5Var.f = this.b;
                                    xu5 xu5Var = new xu5(uu5Var);
                                    if (!xu5Var.equals(this.g)) {
                                        this.g = xu5Var;
                                        this.t = 1024000000 / xu5Var.C;
                                        this.e.e(xu5Var);
                                    }
                                } else {
                                    int iB3 = wx1Var.b();
                                    e eVarD2 = lp.D(wx1Var, true);
                                    this.v = eVarD2.c;
                                    this.s = eVarD2.a;
                                    this.u = eVarD2.b;
                                    wx1Var.t(wx1Var.i((wx1Var.i(2) + 1) * 8) - (iB3 - wx1Var.b()));
                                }
                                int i9 = wx1Var.i(3);
                                this.p = i9;
                                if (i9 == 0) {
                                    wx1Var.t(8);
                                } else if (i9 == 1) {
                                    wx1Var.t(9);
                                } else if (i9 == 3 || i9 == 4 || i9 == 5) {
                                    wx1Var.t(6);
                                } else {
                                    if (i9 != 6 && i9 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    wx1Var.t(1);
                                }
                                boolean zH2 = wx1Var.h();
                                this.q = zH2;
                                this.r = 0L;
                                if (zH2) {
                                    if (i5 == 1) {
                                        this.r = wx1Var.i((wx1Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = wx1Var.h();
                                            this.r = (this.r << 8) + wx1Var.i(8);
                                        } while (zH);
                                    }
                                }
                                if (wx1Var.h()) {
                                    wx1Var.t(8);
                                }
                            }
                            if (this.n != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.o != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.p != 0) {
                                throw ParserException.a(null, null);
                            }
                            int i10 = 0;
                            do {
                                i = wx1Var.i(8);
                                i10 += i;
                            } while (i == 255);
                            int iG2 = wx1Var.g();
                            if ((iG2 & 7) == 0) {
                                ijaVar2.G(iG2 >> 3);
                                i2 = 0;
                            } else {
                                wx1Var.j(i10 * 8, ijaVar2.a);
                                i2 = 0;
                                ijaVar2.G(0);
                            }
                            this.e.b(ijaVar2, i10, i2);
                            oyb.k(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i10, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                wx1Var.t((int) this.r);
                            }
                            this.h = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iU2 = ijaVar.u();
                    if ((iU2 & 224) == 224) {
                        this.k = iU2;
                        this.h = 2;
                    } else if (iU2 != 86) {
                        this.h = 0;
                    }
                }
            } else if (ijaVar.u() == 86) {
                this.h = 1;
            }
        }
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.e = i75Var.mo130B(pseVar.e, 1);
        pseVar.b();
        this.f = pseVar.f;
    }
}
