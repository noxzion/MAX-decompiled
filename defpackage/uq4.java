package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class uq4 implements xs4, ys4 {
    public final /* synthetic */ int a;
    public final Object b;
    public boolean c;
    public int d;
    public int e;
    public long f;
    public Object g;

    public uq4(int i, List list) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = list;
                this.g = new bpe[list.size()];
                this.f = -9223372036854775807L;
                break;
            default:
                this.b = list;
                this.g = new ape[list.size()];
                this.f = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.xs4
    public final void a() {
        switch (this.a) {
            case 0:
                this.c = false;
                this.f = -9223372036854775807L;
                break;
            case 1:
                this.c = false;
                this.f = -9223372036854775807L;
                break;
            case 2:
                this.c = false;
                this.f = -9223372036854775807L;
                break;
            default:
                this.c = false;
                this.f = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.ys4
    public void f(ija ijaVar) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 1:
                if (this.c) {
                    if (this.d == 2) {
                        if (ijaVar.a() == 0) {
                            z2 = false;
                        } else {
                            if (ijaVar.u() != 32) {
                                this.c = false;
                            }
                            this.d--;
                            z2 = this.c;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (ijaVar.a() == 0) {
                            z = false;
                        } else {
                            if (ijaVar.u() != 0) {
                                this.c = false;
                            }
                            this.d--;
                            z = this.c;
                        }
                        if (!z) {
                        }
                    }
                    int i = ijaVar.b;
                    int iA = ijaVar.a();
                    for (bpe bpeVar : (bpe[]) this.g) {
                        ijaVar.G(i);
                        bpeVar.b(ijaVar, iA, 0);
                    }
                    this.e += iA;
                    break;
                }
                break;
            default:
                oyb.l((bpe) this.g);
                if (this.c) {
                    int iA2 = ijaVar.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iA2, 10 - i2);
                        byte[] bArr = ijaVar.a;
                        int i3 = ijaVar.b;
                        ija ijaVar2 = (ija) this.b;
                        System.arraycopy(bArr, i3, ijaVar2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            ijaVar2.G(0);
                            if (73 != ijaVar2.u() || 68 != ijaVar2.u() || 51 != ijaVar2.u()) {
                                ez3.j0("Discarding invalid ID3 tag");
                                this.c = false;
                                break;
                            } else {
                                ijaVar2.H(3);
                                this.d = ijaVar2.t() + 10;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((bpe) this.g).b(ijaVar, iMin2, 0);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xs4
    public void g(yze yzeVar) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.c) {
                    if (this.d == 2) {
                        if (yzeVar.c() == 0) {
                            z2 = false;
                        } else {
                            if (yzeVar.v() != 32) {
                                this.c = false;
                            }
                            this.d--;
                            z2 = this.c;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (yzeVar.c() == 0) {
                            z = false;
                        } else {
                            if (yzeVar.v() != 0) {
                                this.c = false;
                            }
                            this.d--;
                            z = this.c;
                        }
                        if (!z) {
                        }
                    }
                    int i = yzeVar.b;
                    int iC = yzeVar.c();
                    for (ape apeVar : (ape[]) this.g) {
                        yzeVar.H(i);
                        apeVar.c(iC, yzeVar);
                    }
                    this.e += iC;
                    break;
                }
                break;
            default:
                swb.i((ape) this.g);
                if (this.c) {
                    int iC2 = yzeVar.c();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iC2, 10 - i2);
                        byte[] bArr = yzeVar.a;
                        int i3 = yzeVar.b;
                        yze yzeVar2 = (yze) this.b;
                        System.arraycopy(bArr, i3, yzeVar2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            yzeVar2.H(0);
                            if (73 != yzeVar2.v() || 68 != yzeVar2.v() || 51 != yzeVar2.v()) {
                                this.c = false;
                                break;
                            } else {
                                yzeVar2.I(3);
                                this.d = yzeVar2.u() + 10;
                            }
                        }
                    }
                    int iMin2 = Math.min(iC2, this.d - this.e);
                    ((ape) this.g).c(iMin2, yzeVar);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        switch (this.a) {
            case 0:
                if ((i & 4) != 0) {
                    this.c = true;
                    if (j != -9223372036854775807L) {
                        this.f = j;
                    }
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            case 1:
                if ((i & 4) != 0) {
                    this.c = true;
                    this.f = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            case 2:
                if ((i & 4) != 0) {
                    this.c = true;
                    if (j != -9223372036854775807L) {
                        this.f = j;
                    }
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.c = true;
                    this.f = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xs4
    public void i() {
        int i;
        switch (this.a) {
            case 0:
                if (this.c) {
                    if (this.f != -9223372036854775807L) {
                        for (ape apeVar : (ape[]) this.g) {
                            apeVar.b(this.f, 1, this.e, 0, null);
                        }
                    }
                    this.c = false;
                    break;
                }
                break;
            default:
                swb.i((ape) this.g);
                if (this.c && (i = this.d) != 0 && this.e == i) {
                    long j = this.f;
                    if (j != -9223372036854775807L) {
                        ((ape) this.g).b(j, 1, i, 0, null);
                    }
                    this.c = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ys4
    public void j(boolean z) {
        int i;
        switch (this.a) {
            case 1:
                if (this.c) {
                    oyb.k(this.f != -9223372036854775807L);
                    for (bpe bpeVar : (bpe[]) this.g) {
                        bpeVar.a(this.f, 1, this.e, 0, null);
                    }
                    this.c = false;
                    break;
                }
                break;
            default:
                oyb.l((bpe) this.g);
                if (this.c && (i = this.d) != 0 && this.e == i) {
                    oyb.k(this.f != -9223372036854775807L);
                    ((bpe) this.g).a(this.f, 1, this.d, 0, null);
                    this.c = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ys4
    public void k(i75 i75Var, pse pseVar) {
        switch (this.a) {
            case 1:
                int i = 0;
                while (true) {
                    bpe[] bpeVarArr = (bpe[]) this.g;
                    if (i >= bpeVarArr.length) {
                        break;
                    } else {
                        ose oseVar = (ose) ((List) this.b).get(i);
                        pseVar.a();
                        pseVar.b();
                        bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 3);
                        uu5 uu5Var = new uu5();
                        pseVar.b();
                        uu5Var.a = pseVar.f;
                        uu5Var.m = c49.l("application/dvbsubs");
                        uu5Var.p = Collections.singletonList(oseVar.b);
                        uu5Var.d = oseVar.a;
                        bpeVarMo130B.e(new xu5(uu5Var));
                        bpeVarArr[i] = bpeVarMo130B;
                        i++;
                    }
                }
            default:
                pseVar.a();
                pseVar.b();
                bpe bpeVarMo130B2 = i75Var.mo130B(pseVar.e, 5);
                this.g = bpeVarMo130B2;
                uu5 uu5Var2 = new uu5();
                pseVar.b();
                uu5Var2.a = pseVar.f;
                uu5Var2.m = c49.l("application/id3");
                bpeVarMo130B2.e(new xu5(uu5Var2));
                break;
        }
    }

    @Override // defpackage.xs4
    public void l(h75 h75Var, pse pseVar) {
        switch (this.a) {
            case 0:
                int i = 0;
                while (true) {
                    ape[] apeVarArr = (ape[]) this.g;
                    if (i >= apeVarArr.length) {
                        break;
                    } else {
                        nse nseVar = (nse) ((List) this.b).get(i);
                        pseVar.a();
                        pseVar.b();
                        ape apeVarB = h75Var.B(pseVar.e, 3);
                        tu5 tu5Var = new tu5();
                        pseVar.b();
                        tu5Var.a = pseVar.f;
                        tu5Var.k = "application/dvbsubs";
                        tu5Var.m = Collections.singletonList(nseVar.b);
                        tu5Var.c = nseVar.a;
                        apeVarB.d(new vu5(tu5Var));
                        apeVarArr[i] = apeVarB;
                        i++;
                    }
                }
            default:
                pseVar.a();
                pseVar.b();
                ape apeVarB2 = h75Var.B(pseVar.e, 5);
                this.g = apeVarB2;
                tu5 tu5Var2 = new tu5();
                pseVar.b();
                tu5Var2.a = pseVar.f;
                tu5Var2.k = "application/id3";
                apeVarB2.d(new vu5(tu5Var2));
                break;
        }
    }

    public uq4(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = new ija(10);
                this.f = -9223372036854775807L;
                break;
            default:
                this.b = new yze(10);
                this.f = -9223372036854775807L;
                break;
        }
    }
}
