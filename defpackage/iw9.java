package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class iw9 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public boolean d;
    public final Object e;
    public final Object f;

    public iw9(nxf nxfVar, qwf qwfVar) {
        this.a = 2;
        this.f = nxfVar;
        this.b = qwfVar.c;
        this.d |= (qwfVar.a & 4) != 0;
        if ((qwfVar.a & 4) != 0) {
            this.e = new ByteArrayOutputStream(600000);
        } else {
            this.e = new ByteArrayOutputStream(34000);
        }
        while (true) {
            ByteBuffer byteBuffer = qwfVar.e;
            int iMin = Math.min(byteBuffer.remaining(), ((nxf) this.f).c.length);
            if (iMin == 0) {
                this.c = 1;
                return;
            } else {
                byteBuffer.get(((nxf) this.f).c, 0, iMin);
                ((ByteArrayOutputStream) this.e).write(((nxf) this.f).c, 0, iMin);
            }
        }
    }

    public int a(int i) {
        int i2;
        int i3;
        switch (this.a) {
            case 0:
                int i4 = 0;
                this.c = 0;
                do {
                    int i5 = this.c;
                    int i6 = i + i5;
                    jw9 jw9Var = (jw9) this.e;
                    if (i6 < jw9Var.c) {
                        int[] iArr = jw9Var.f;
                        this.c = i5 + 1;
                        i2 = iArr[i5 + i];
                        i4 += i2;
                    }
                    return i4;
                } while (i2 == 255);
                return i4;
            default:
                int i7 = 0;
                this.c = 0;
                do {
                    int i8 = this.c;
                    int i9 = i + i8;
                    jw9 jw9Var2 = (jw9) this.e;
                    if (i9 < jw9Var2.c) {
                        int[] iArr2 = jw9Var2.f;
                        this.c = i8 + 1;
                        i3 = iArr2[i8 + i];
                        i7 += i3;
                    }
                    return i7;
                } while (i3 == 255);
                return i7;
        }
    }

    public boolean b(q74 q74Var) {
        int i;
        swb.h(q74Var != null);
        boolean z = this.d;
        yze yzeVar = (yze) this.f;
        if (z) {
            this.d = false;
            yzeVar.E(0);
        }
        while (!this.d) {
            int i2 = this.b;
            jw9 jw9Var = (jw9) this.e;
            if (i2 < 0) {
                if (jw9Var.c(q74Var, -1L) && jw9Var.a(q74Var, true)) {
                    int iA = jw9Var.d;
                    if ((jw9Var.a & 1) == 1 && yzeVar.c == 0) {
                        iA += a(0);
                        i = this.c;
                    } else {
                        i = 0;
                    }
                    try {
                        q74Var.z(iA);
                        this.b = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.b);
            int i3 = this.b + this.c;
            if (iA2 > 0) {
                yzeVar.d(yzeVar.c + iA2);
                try {
                    q74Var.i(yzeVar.a, yzeVar.c, iA2, false);
                    yzeVar.G(yzeVar.c + iA2);
                    this.d = jw9Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == jw9Var.c) {
                i3 = -1;
            }
            this.b = i3;
        }
        return true;
    }

    public boolean c(r74 r74Var) throws InterruptedIOException {
        int i;
        oyb.k(r74Var != null);
        boolean z = this.d;
        ija ijaVar = (ija) this.f;
        if (z) {
            this.d = false;
            ijaVar.D(0);
        }
        while (!this.d) {
            int i2 = this.b;
            jw9 jw9Var = (jw9) this.e;
            if (i2 < 0) {
                if (jw9Var.d(r74Var, -1L) && jw9Var.b(r74Var, true)) {
                    int iA = jw9Var.d;
                    if ((jw9Var.a & 1) == 1 && ijaVar.c == 0) {
                        iA += a(0);
                        i = this.c;
                    } else {
                        i = 0;
                    }
                    try {
                        r74Var.z(iA);
                        this.b = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.b);
            int i3 = this.b + this.c;
            if (iA2 > 0) {
                ijaVar.b(ijaVar.c + iA2);
                try {
                    r74Var.i(ijaVar.a, ijaVar.c, iA2, false);
                    ijaVar.F(ijaVar.c + iA2);
                    this.d = jw9Var.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == jw9Var.c) {
                i3 = -1;
            }
            this.b = i3;
        }
        return true;
    }

    public iw9(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.e = new jw9(1);
                this.f = new ija(0, new byte[65025]);
                this.b = -1;
                break;
            default:
                this.e = new jw9(0);
                this.f = new yze(0, new byte[65025]);
                this.b = -1;
                break;
        }
    }
}
