package defpackage;

import android.os.Parcelable;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ti5 {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public final Object l;
    public final Parcelable m;

    public ti5(byte[] bArr, int i, int i2) {
        byte b = 0;
        int i3 = 1;
        this.a = i2;
        switch (i2) {
            case 1:
                wx1 wx1Var = new wx1(bArr, bArr.length, 2, b);
                wx1Var.q(i * 8);
                this.b = wx1Var.i(16);
                this.c = wx1Var.i(16);
                this.d = wx1Var.i(24);
                this.e = wx1Var.i(24);
                int i4 = wx1Var.i(20);
                this.f = i4;
                this.g = g(i4);
                this.h = wx1Var.i(3) + 1;
                int i5 = wx1Var.i(5) + 1;
                this.i = i5;
                this.j = b(i5);
                this.k = wx1Var.k(36);
                this.l = null;
                this.m = null;
                break;
            default:
                wx1 wx1Var2 = new wx1(bArr, bArr.length, i3, b);
                wx1Var2.q(i * 8);
                this.b = wx1Var2.i(16);
                this.c = wx1Var2.i(16);
                this.d = wx1Var2.i(24);
                this.e = wx1Var2.i(24);
                int i6 = wx1Var2.i(20);
                this.f = i6;
                this.g = f(i6);
                this.h = wx1Var2.i(3) + 1;
                int i7 = wx1Var2.i(5) + 1;
                this.i = i7;
                this.j = a(i7);
                int i8 = wx1Var2.i(4);
                int i9 = wx1Var2.i(32);
                int i10 = mze.a;
                this.k = ((i8 & 4294967295L) << 32) | (i9 & 4294967295L);
                this.l = null;
                this.m = null;
                break;
        }
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int b(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int f(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public static int g(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long c() {
        switch (this.a) {
            case 0:
                long j = this.k;
                if (j == 0) {
                    return -9223372036854775807L;
                }
                return (j * 1000000) / this.f;
            default:
                long j2 = this.k;
                if (j2 == 0) {
                    return -9223372036854775807L;
                }
                return (j2 * 1000000) / this.f;
        }
    }

    public vu5 d(byte[] bArr, y29 y29Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.e;
        if (i <= 0) {
            i = -1;
        }
        y29 y29Var2 = (y29) this.m;
        if (y29Var2 != null) {
            if (y29Var != null) {
                w29[] w29VarArr = y29Var.a;
                if (w29VarArr.length != 0) {
                    int i2 = mze.a;
                    w29[] w29VarArr2 = y29Var2.a;
                    Object[] objArrCopyOf = Arrays.copyOf(w29VarArr2, w29VarArr2.length + w29VarArr.length);
                    System.arraycopy(w29VarArr, 0, objArrCopyOf, w29VarArr2.length, w29VarArr.length);
                    y29Var2 = new y29((w29[]) objArrCopyOf);
                }
            }
            y29Var = y29Var2;
        }
        tu5 tu5Var = new tu5();
        tu5Var.k = "audio/flac";
        tu5Var.l = i;
        tu5Var.x = this.h;
        tu5Var.y = this.f;
        tu5Var.m = Collections.singletonList(bArr);
        tu5Var.i = y29Var;
        return new vu5(tu5Var);
    }

    public xu5 e(byte[] bArr, a39 a39Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.e;
        if (i <= 0) {
            i = -1;
        }
        a39 a39Var2 = (a39) this.m;
        if (a39Var2 != null) {
            a39Var = a39Var2.b(a39Var);
        }
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("audio/flac");
        uu5Var.n = i;
        uu5Var.A = this.h;
        uu5Var.B = this.f;
        uu5Var.C = oze.C(this.i);
        uu5Var.p = Collections.singletonList(bArr);
        uu5Var.j = a39Var;
        return new xu5(uu5Var);
    }

    public ti5(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, b2b b2bVar, y29 y29Var) {
        this.a = 0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = f(i5);
        this.h = i6;
        this.i = i7;
        this.j = a(i7);
        this.k = j;
        this.l = b2bVar;
        this.m = y29Var;
    }

    public ti5(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, afc afcVar, a39 a39Var) {
        this.a = 1;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = g(i5);
        this.h = i6;
        this.i = i7;
        this.j = b(i7);
        this.k = j;
        this.l = afcVar;
        this.m = a39Var;
    }
}
