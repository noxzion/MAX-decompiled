package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class l97 implements xs4 {
    public final String a;
    public final yze b;
    public final wx1 c;
    public ape d;
    public String e;
    public vu5 f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;
    public String u;

    public l97(String str) {
        this.a = str;
        yze yzeVar = new yze(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
        this.b = yzeVar;
        byte[] bArr = yzeVar.a;
        this.c = new wx1(bArr, bArr.length, 1, (byte) 0);
        this.k = -9223372036854775807L;
    }

    @Override // defpackage.xs4
    public final void a() {
        this.g = 0;
        this.k = -9223372036854775807L;
        this.l = false;
    }

    @Override // defpackage.xs4
    public final void g(yze yzeVar) throws ParserException {
        int i;
        boolean zH;
        swb.i(this.d);
        while (yzeVar.c() > 0) {
            int i2 = this.g;
            if (i2 != 0) {
                if (i2 != 1) {
                    yze yzeVar2 = this.b;
                    wx1 wx1Var = this.c;
                    if (i2 == 2) {
                        int iV = ((this.j & (-225)) << 8) | yzeVar.v();
                        this.i = iV;
                        if (iV > yzeVar2.a.length) {
                            yzeVar2.E(iV);
                            byte[] bArr = yzeVar2.a;
                            wx1Var.getClass();
                            wx1Var.o(bArr.length, bArr);
                        }
                        this.h = 0;
                        this.g = 3;
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(yzeVar.c(), this.i - this.h);
                        yzeVar.g(this.h, wx1Var.b, iMin);
                        int i3 = this.h + iMin;
                        this.h = i3;
                        if (i3 == this.i) {
                            wx1Var.q(0);
                            if (wx1Var.h()) {
                                if (this.l) {
                                }
                                this.g = 0;
                            } else {
                                this.l = true;
                                int i4 = wx1Var.i(1);
                                int i5 = i4 == 1 ? wx1Var.i(1) : 0;
                                this.m = i5;
                                if (i5 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i4 == 1) {
                                    wx1Var.i((wx1Var.i(2) + 1) * 8);
                                }
                                if (!wx1Var.h()) {
                                    throw ParserException.a(null, null);
                                }
                                this.n = wx1Var.i(6);
                                int i6 = wx1Var.i(4);
                                int i7 = wx1Var.i(3);
                                if (i6 != 0 || i7 != 0) {
                                    throw ParserException.a(null, null);
                                }
                                if (i4 == 0) {
                                    int iG = wx1Var.g();
                                    int iB = wx1Var.b();
                                    e eVarX = d8.x(wx1Var, true);
                                    this.u = eVarX.c;
                                    this.r = eVarX.a;
                                    this.t = eVarX.b;
                                    int iB2 = iB - wx1Var.b();
                                    wx1Var.q(iG);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    wx1Var.j(iB2, bArr2);
                                    tu5 tu5Var = new tu5();
                                    tu5Var.a = this.e;
                                    tu5Var.k = "audio/mp4a-latm";
                                    tu5Var.h = this.u;
                                    tu5Var.x = this.t;
                                    tu5Var.y = this.r;
                                    tu5Var.m = Collections.singletonList(bArr2);
                                    tu5Var.c = this.a;
                                    vu5 vu5Var = new vu5(tu5Var);
                                    if (!vu5Var.equals(this.f)) {
                                        this.f = vu5Var;
                                        this.s = 1024000000 / vu5Var.O0;
                                        this.d.d(vu5Var);
                                    }
                                } else {
                                    int iB3 = wx1Var.b();
                                    e eVarX2 = d8.x(wx1Var, true);
                                    this.u = eVarX2.c;
                                    this.r = eVarX2.a;
                                    this.t = eVarX2.b;
                                    wx1Var.t(wx1Var.i((wx1Var.i(2) + 1) * 8) - (iB3 - wx1Var.b()));
                                }
                                int i8 = wx1Var.i(3);
                                this.o = i8;
                                if (i8 == 0) {
                                    wx1Var.t(8);
                                } else if (i8 == 1) {
                                    wx1Var.t(9);
                                } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                                    wx1Var.t(6);
                                } else {
                                    if (i8 != 6 && i8 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    wx1Var.t(1);
                                }
                                boolean zH2 = wx1Var.h();
                                this.p = zH2;
                                this.q = 0L;
                                if (zH2) {
                                    if (i4 == 1) {
                                        this.q = wx1Var.i((wx1Var.i(2) + 1) * 8);
                                    } else {
                                        do {
                                            zH = wx1Var.h();
                                            this.q = (this.q << 8) + wx1Var.i(8);
                                        } while (zH);
                                    }
                                }
                                if (wx1Var.h()) {
                                    wx1Var.t(8);
                                }
                            }
                            if (this.m != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.n != 0) {
                                throw ParserException.a(null, null);
                            }
                            if (this.o != 0) {
                                throw ParserException.a(null, null);
                            }
                            int i9 = 0;
                            do {
                                i = wx1Var.i(8);
                                i9 += i;
                            } while (i == 255);
                            int iG2 = wx1Var.g();
                            if ((iG2 & 7) == 0) {
                                yzeVar2.H(iG2 >> 3);
                            } else {
                                wx1Var.j(i9 * 8, yzeVar2.a);
                                yzeVar2.H(0);
                            }
                            this.d.c(i9, yzeVar2);
                            long j = this.k;
                            if (j != -9223372036854775807L) {
                                this.d.b(j, 1, i9, 0, null);
                                this.k += this.s;
                            }
                            if (this.p) {
                                wx1Var.t((int) this.q);
                            }
                            this.g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iV2 = yzeVar.v();
                    if ((iV2 & 224) == 224) {
                        this.j = iV2;
                        this.g = 2;
                    } else if (iV2 != 86) {
                        this.g = 0;
                    }
                }
            } else if (yzeVar.v() == 86) {
                this.g = 1;
            }
        }
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        if (j != -9223372036854775807L) {
            this.k = j;
        }
    }

    @Override // defpackage.xs4
    public final void i() {
    }

    @Override // defpackage.xs4
    public final void l(h75 h75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.d = h75Var.B(pseVar.e, 1);
        pseVar.b();
        this.e = pseVar.f;
    }
}
