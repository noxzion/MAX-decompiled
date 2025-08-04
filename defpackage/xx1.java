package defpackage;

import android.text.SpannableStringBuilder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class xx1 extends ey1 {
    public ux1 A0;
    public List B0;
    public List C0;
    public yze D0;
    public int E0;
    public final yze Z = new yze(3, false);
    public final wx1 w0 = new wx1(1);
    public int x0 = -1;
    public final int y0;
    public final ux1[] z0;

    public xx1(int i, List list) {
        this.y0 = i == -1 ? 1 : i;
        if (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
            byte b = ((byte[]) list.get(0))[0];
        }
        this.z0 = new ux1[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.z0[i2] = new ux1();
        }
        this.A0 = this.z0[0];
    }

    @Override // defpackage.ey1
    public final p87 b() {
        List list = this.B0;
        this.C0 = list;
        list.getClass();
        return new p87(list);
    }

    @Override // defpackage.ey1
    public final void d(ay1 ay1Var) {
        ByteBuffer byteBuffer = ay1Var.o;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        yze yzeVar = this.Z;
        yzeVar.F(iLimit, bArrArray);
        while (yzeVar.c() >= 3) {
            int iV = yzeVar.v();
            int i = iV & 3;
            boolean z = (iV & 4) == 4;
            byte bV = (byte) yzeVar.v();
            byte bV2 = (byte) yzeVar.v();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        h();
                        int i2 = (bV & 192) >> 6;
                        int i3 = this.x0;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            j();
                        }
                        this.x0 = i2;
                        int i4 = bV & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        yze yzeVar2 = new yze();
                        yzeVar2.b = i4;
                        yzeVar2.a = new byte[(i4 * 2) - 1];
                        yzeVar2.c = 0;
                        this.D0 = yzeVar2;
                        yzeVar2.c = 1;
                        yzeVar2.a[0] = bV2;
                    } else {
                        swb.e(i == 2);
                        yze yzeVar3 = this.D0;
                        if (yzeVar3 != null) {
                            int i5 = yzeVar3.c;
                            int i6 = i5 + 1;
                            yzeVar3.c = i6;
                            byte[] bArr = yzeVar3.a;
                            bArr[i5] = bV;
                            yzeVar3.c = i5 + 2;
                            bArr[i6] = bV2;
                        }
                    }
                    yze yzeVar4 = this.D0;
                    if (yzeVar4.c == (yzeVar4.b * 2) - 1) {
                        h();
                    }
                }
            }
        }
    }

    @Override // defpackage.ey1, defpackage.j24
    public final void flush() {
        super.flush();
        this.B0 = null;
        this.C0 = null;
        this.E0 = 0;
        this.A0 = this.z0[0];
        j();
        this.D0 = null;
    }

    @Override // defpackage.ey1
    public final boolean g() {
        return this.B0 != this.C0;
    }

    public final void h() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        boolean z;
        yze yzeVar = this.D0;
        if (yzeVar == null) {
            return;
        }
        int i6 = yzeVar.c;
        byte[] bArr = yzeVar.a;
        wx1 wx1Var = this.w0;
        wx1Var.o(i6, bArr);
        int i7 = 3;
        int i8 = wx1Var.i(3);
        int i9 = wx1Var.i(5);
        int i10 = 2;
        int i11 = 7;
        if (i8 == 7) {
            wx1Var.t(2);
            i8 = wx1Var.i(6);
        }
        if (i9 != 0 && i8 == this.y0) {
            int i12 = 8;
            boolean z2 = false;
            for (int iG = (i9 * 8) + wx1Var.g(); wx1Var.b() > 0 && wx1Var.g() < iG; iG = i) {
                int i13 = wx1Var.i(i12);
                if (i13 != 16) {
                    if (i13 <= 31) {
                        if (i13 != 0) {
                            if (i13 == i7) {
                                this.B0 = i();
                            } else if (i13 != i12) {
                                switch (i13) {
                                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                                        j();
                                        break;
                                    case 13:
                                        this.A0.a('\n');
                                        break;
                                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                                        break;
                                    default:
                                        if (i13 < 17 || i13 > 23) {
                                            if (i13 >= 24 && i13 <= 31) {
                                                wx1Var.t(16);
                                                break;
                                            }
                                        } else {
                                            wx1Var.t(i12);
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                SpannableStringBuilder spannableStringBuilder = this.A0.b;
                                int length = spannableStringBuilder.length();
                                if (length > 0) {
                                    spannableStringBuilder.delete(length - 1, length);
                                }
                            }
                        }
                        i = iG;
                        i4 = i10;
                        i5 = i12;
                    } else if (i13 <= 127) {
                        if (i13 == 127) {
                            this.A0.a((char) 9835);
                        } else {
                            this.A0.a((char) (i13 & 255));
                        }
                        i = iG;
                        i4 = i10;
                        i5 = i12;
                        z2 = true;
                    } else {
                        if (i13 <= 159) {
                            ux1[] ux1VarArr = this.z0;
                            switch (i13) {
                                case 128:
                                case 129:
                                case 130:
                                case 131:
                                case 132:
                                case 133:
                                case 134:
                                case 135:
                                    i = iG;
                                    z = true;
                                    i2 = i7;
                                    int i14 = i13 - 128;
                                    if (this.E0 != i14) {
                                        this.E0 = i14;
                                        this.A0 = ux1VarArr[i14];
                                        break;
                                    }
                                    break;
                                case 136:
                                    i = iG;
                                    z = true;
                                    i2 = i7;
                                    int i15 = 1;
                                    for (int i16 = i12; i15 <= i16; i16 = 8) {
                                        if (wx1Var.h()) {
                                            ux1 ux1Var = ux1VarArr[8 - i15];
                                            ux1Var.a.clear();
                                            ux1Var.b.clear();
                                            ux1Var.p = -1;
                                            ux1Var.q = -1;
                                            ux1Var.r = -1;
                                            ux1Var.t = -1;
                                            ux1Var.v = 0;
                                        }
                                        i15++;
                                    }
                                    break;
                                case 137:
                                    i = iG;
                                    i2 = i7;
                                    int i17 = 1;
                                    for (int i18 = i12; i17 <= i18; i18 = 8) {
                                        if (wx1Var.h()) {
                                            ux1VarArr[8 - i17].d = true;
                                        }
                                        i17++;
                                    }
                                    z = true;
                                    break;
                                case 138:
                                    i = iG;
                                    i2 = i7;
                                    int i19 = 1;
                                    for (int i20 = i12; i19 <= i20; i20 = 8) {
                                        if (wx1Var.h()) {
                                            ux1VarArr[8 - i19].d = false;
                                        }
                                        i19++;
                                    }
                                    z = true;
                                    break;
                                case 139:
                                    i = iG;
                                    i2 = i7;
                                    int i21 = 1;
                                    for (int i22 = i12; i21 <= i22; i22 = 8) {
                                        if (wx1Var.h()) {
                                            ux1VarArr[8 - i21].d = !r2.d;
                                        }
                                        i21++;
                                    }
                                    z = true;
                                    break;
                                case 140:
                                    i = iG;
                                    i2 = i7;
                                    int i23 = 1;
                                    for (int i24 = i12; i23 <= i24; i24 = 8) {
                                        if (wx1Var.h()) {
                                            ux1VarArr[8 - i23].d();
                                        }
                                        i23++;
                                    }
                                    z = true;
                                    break;
                                case 141:
                                    i = iG;
                                    i2 = i7;
                                    wx1Var.t(i12);
                                    z = true;
                                    break;
                                case 142:
                                case 147:
                                case 148:
                                case 149:
                                case 150:
                                default:
                                    i = iG;
                                    z = true;
                                    i2 = i7;
                                    break;
                                case 143:
                                    i = iG;
                                    i2 = i7;
                                    j();
                                    z = true;
                                    break;
                                case 144:
                                    i = iG;
                                    if (!this.A0.c) {
                                        wx1Var.t(16);
                                        i2 = 3;
                                        z = true;
                                        break;
                                    } else {
                                        wx1Var.i(4);
                                        wx1Var.i(2);
                                        wx1Var.i(2);
                                        boolean zH = wx1Var.h();
                                        boolean zH2 = wx1Var.h();
                                        i2 = 3;
                                        wx1Var.i(3);
                                        wx1Var.i(3);
                                        this.A0.e(zH, zH2);
                                        z = true;
                                    }
                                case 145:
                                    i = iG;
                                    if (this.A0.c) {
                                        int iC = ux1.c(wx1Var.i(2), wx1Var.i(2), wx1Var.i(2), wx1Var.i(2));
                                        int iC2 = ux1.c(wx1Var.i(2), wx1Var.i(2), wx1Var.i(2), wx1Var.i(2));
                                        wx1Var.t(2);
                                        ux1.c(wx1Var.i(2), wx1Var.i(2), wx1Var.i(2), 0);
                                        this.A0.f(iC, iC2);
                                    } else {
                                        wx1Var.t(24);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 146:
                                    i = iG;
                                    if (this.A0.c) {
                                        wx1Var.t(4);
                                        int i25 = wx1Var.i(4);
                                        wx1Var.t(2);
                                        wx1Var.i(6);
                                        ux1 ux1Var2 = this.A0;
                                        if (ux1Var2.v != i25) {
                                            ux1Var2.a('\n');
                                        }
                                        ux1Var2.v = i25;
                                    } else {
                                        wx1Var.t(16);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 151:
                                    i = iG;
                                    if (this.A0.c) {
                                        int iC3 = ux1.c(wx1Var.i(2), wx1Var.i(2), wx1Var.i(2), wx1Var.i(2));
                                        wx1Var.i(2);
                                        ux1.c(wx1Var.i(2), wx1Var.i(2), wx1Var.i(2), 0);
                                        wx1Var.h();
                                        wx1Var.h();
                                        wx1Var.i(2);
                                        wx1Var.i(2);
                                        int i26 = wx1Var.i(2);
                                        wx1Var.t(8);
                                        ux1 ux1Var3 = this.A0;
                                        ux1Var3.o = iC3;
                                        ux1Var3.l = i26;
                                    } else {
                                        wx1Var.t(32);
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                                case 152:
                                case 153:
                                case 154:
                                case 155:
                                case 156:
                                case 157:
                                case 158:
                                case 159:
                                    int i27 = i13 - 152;
                                    ux1 ux1Var4 = ux1VarArr[i27];
                                    wx1Var.t(i10);
                                    boolean zH3 = wx1Var.h();
                                    boolean zH4 = wx1Var.h();
                                    wx1Var.h();
                                    int i28 = wx1Var.i(i7);
                                    boolean zH5 = wx1Var.h();
                                    int i29 = wx1Var.i(i11);
                                    int i30 = wx1Var.i(i12);
                                    int i31 = wx1Var.i(4);
                                    int i32 = wx1Var.i(4);
                                    wx1Var.t(i10);
                                    wx1Var.i(6);
                                    wx1Var.t(i10);
                                    int i33 = wx1Var.i(3);
                                    i = iG;
                                    int i34 = wx1Var.i(3);
                                    ux1Var4.c = true;
                                    ux1Var4.d = zH3;
                                    ux1Var4.k = zH4;
                                    ux1Var4.e = i28;
                                    ux1Var4.f = zH5;
                                    ux1Var4.g = i29;
                                    ux1Var4.h = i30;
                                    ux1Var4.i = i31;
                                    int i35 = i32 + 1;
                                    if (ux1Var4.j != i35) {
                                        ux1Var4.j = i35;
                                        while (true) {
                                            ArrayList arrayList = ux1Var4.a;
                                            if ((zH4 && arrayList.size() >= ux1Var4.j) || arrayList.size() >= 15) {
                                                arrayList.remove(0);
                                            }
                                        }
                                    }
                                    if (i33 != 0 && ux1Var4.m != i33) {
                                        ux1Var4.m = i33;
                                        int i36 = i33 - 1;
                                        int i37 = ux1.C[i36];
                                        boolean z3 = ux1.B[i36];
                                        int i38 = ux1.z[i36];
                                        int i39 = ux1.A[i36];
                                        int i40 = ux1.y[i36];
                                        ux1Var4.o = i37;
                                        ux1Var4.l = i40;
                                    }
                                    if (i34 != 0 && ux1Var4.n != i34) {
                                        ux1Var4.n = i34;
                                        int i41 = i34 - 1;
                                        int i42 = ux1.E[i41];
                                        int i43 = ux1.D[i41];
                                        ux1Var4.e(false, false);
                                        ux1Var4.f(ux1.w, ux1.F[i41]);
                                    }
                                    if (this.E0 != i27) {
                                        this.E0 = i27;
                                        this.A0 = ux1VarArr[i27];
                                    }
                                    i2 = 3;
                                    z = true;
                                    break;
                            }
                        } else {
                            i = iG;
                            z = true;
                            i2 = i7;
                            if (i13 <= 255) {
                                this.A0.a((char) (i13 & 255));
                            }
                            i4 = 2;
                            i3 = 7;
                            c = 6;
                            i5 = 8;
                        }
                        z2 = z;
                        i4 = 2;
                        i3 = 7;
                        c = 6;
                        i5 = 8;
                    }
                    c = 6;
                    i2 = i7;
                    i3 = i11;
                } else {
                    i = iG;
                    i2 = i7;
                    int i44 = i12;
                    int i45 = wx1Var.i(i44);
                    if (i45 <= 31) {
                        i3 = 7;
                        if (i45 > 7) {
                            if (i45 <= 15) {
                                wx1Var.t(i44);
                            } else if (i45 <= 23) {
                                wx1Var.t(16);
                            } else if (i45 <= 31) {
                                wx1Var.t(24);
                            }
                        }
                    } else {
                        i3 = 7;
                        if (i45 <= 127) {
                            if (i45 == 32) {
                                this.A0.a(' ');
                            } else if (i45 == 33) {
                                this.A0.a((char) 160);
                            } else if (i45 == 37) {
                                this.A0.a((char) 8230);
                            } else if (i45 == 42) {
                                this.A0.a((char) 352);
                            } else if (i45 == 44) {
                                this.A0.a((char) 338);
                            } else if (i45 == 63) {
                                this.A0.a((char) 376);
                            } else if (i45 == 57) {
                                this.A0.a((char) 8482);
                            } else if (i45 == 58) {
                                this.A0.a((char) 353);
                            } else if (i45 == 60) {
                                this.A0.a((char) 339);
                            } else if (i45 != 61) {
                                switch (i45) {
                                    case 48:
                                        this.A0.a((char) 9608);
                                        break;
                                    case 49:
                                        this.A0.a((char) 8216);
                                        break;
                                    case 50:
                                        this.A0.a((char) 8217);
                                        break;
                                    case 51:
                                        this.A0.a((char) 8220);
                                        break;
                                    case 52:
                                        this.A0.a((char) 8221);
                                        break;
                                    case 53:
                                        this.A0.a((char) 8226);
                                        break;
                                    default:
                                        switch (i45) {
                                            case 118:
                                                this.A0.a((char) 8539);
                                                break;
                                            case 119:
                                                this.A0.a((char) 8540);
                                                break;
                                            case 120:
                                                this.A0.a((char) 8541);
                                                break;
                                            case 121:
                                                this.A0.a((char) 8542);
                                                break;
                                            case 122:
                                                this.A0.a((char) 9474);
                                                break;
                                            case 123:
                                                this.A0.a((char) 9488);
                                                break;
                                            case 124:
                                                this.A0.a((char) 9492);
                                                break;
                                            case 125:
                                                this.A0.a((char) 9472);
                                                break;
                                            case 126:
                                                this.A0.a((char) 9496);
                                                break;
                                            case 127:
                                                this.A0.a((char) 9484);
                                                break;
                                        }
                                }
                            } else {
                                this.A0.a((char) 8480);
                            }
                            z2 = true;
                        } else if (i45 > 159) {
                            i4 = 2;
                            c = 6;
                            i5 = 8;
                            if (i45 <= 255) {
                                if (i45 == 160) {
                                    this.A0.a((char) 13252);
                                } else {
                                    this.A0.a('_');
                                }
                                z2 = true;
                            }
                        } else if (i45 <= 135) {
                            wx1Var.t(32);
                        } else if (i45 <= 143) {
                            wx1Var.t(40);
                        } else if (i45 <= 159) {
                            i4 = 2;
                            wx1Var.t(2);
                            c = 6;
                            i5 = 8;
                            wx1Var.t(wx1Var.i(6) * 8);
                        }
                    }
                    i4 = 2;
                    c = 6;
                    i5 = 8;
                }
                i10 = i4;
                i7 = i2;
                i11 = i3;
                i12 = i5;
            }
            if (z2) {
                this.B0 = i();
            }
        }
        this.D0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List i() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx1.i():java.util.List");
    }

    public final void j() {
        for (int i = 0; i < 8; i++) {
            this.z0[i].d();
        }
    }
}
