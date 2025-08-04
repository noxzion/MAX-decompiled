package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class qx1 extends ey1 {
    public static final int[] N0 = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] O0 = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] P0 = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] Q0 = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, HttpStatus.SC_SWITCHING_PROTOCOLS, HttpStatus.SC_PROCESSING, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] R0 = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] S0 = {193, HttpStatus.SC_CREATED, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, HttpStatus.SC_ACCEPTED, HttpStatus.SC_NON_AUTHORITATIVE_INFORMATION, 235, HttpStatus.SC_PARTIAL_CONTENT, HttpStatus.SC_MULTI_STATUS, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] T0 = {195, 227, HttpStatus.SC_RESET_CONTENT, HttpStatus.SC_NO_CONTENT, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] U0 = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public List C0;
    public List D0;
    public int E0;
    public int F0;
    public boolean G0;
    public boolean H0;
    public byte I0;
    public byte J0;
    public boolean L0;
    public long M0;
    public final int w0;
    public final int x0;
    public final int y0;
    public final yze Z = new yze(3, false);
    public final ArrayList A0 = new ArrayList();
    public ox1 B0 = new ox1(0, 4);
    public int K0 = 0;
    public final long z0 = 16000000;

    public qx1(String str, int i) {
        this.w0 = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.y0 = 0;
            this.x0 = 0;
        } else if (i == 2) {
            this.y0 = 1;
            this.x0 = 0;
        } else if (i == 3) {
            this.y0 = 0;
            this.x0 = 1;
        } else if (i != 4) {
            this.y0 = 0;
            this.x0 = 0;
        } else {
            this.y0 = 1;
            this.x0 = 1;
        }
        j(0);
        i();
        this.L0 = true;
        this.M0 = -9223372036854775807L;
    }

    @Override // defpackage.ey1
    public final p87 b() {
        List list = this.C0;
        this.D0 = list;
        list.getClass();
        return new p87(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7 A[FALL_THROUGH] */
    @Override // defpackage.ey1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.ay1 r15) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx1.d(ay1):void");
    }

    @Override // defpackage.ey1, defpackage.j24
    /* renamed from: f */
    public final p1e c() {
        p1e p1eVar;
        p1e p1eVarC = super.c();
        if (p1eVarC != null) {
            return p1eVarC;
        }
        long j = this.z0;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.M0;
        if (j2 == -9223372036854775807L || this.X - j2 < j || (p1eVar = (p1e) this.b.pollFirst()) == null) {
            return null;
        }
        this.C0 = Collections.emptyList();
        this.M0 = -9223372036854775807L;
        p1eVar.w(this.X, b(), Long.MAX_VALUE);
        return p1eVar;
    }

    @Override // defpackage.ey1, defpackage.j24
    public final void flush() {
        super.flush();
        this.C0 = null;
        this.D0 = null;
        j(0);
        this.F0 = 4;
        this.B0.h = 4;
        i();
        this.G0 = false;
        this.H0 = false;
        this.I0 = (byte) 0;
        this.J0 = (byte) 0;
        this.K0 = 0;
        this.L0 = true;
        this.M0 = -9223372036854775807L;
    }

    @Override // defpackage.ey1
    public final boolean g() {
        return this.C0 != this.D0;
    }

    public final ArrayList h() {
        ArrayList arrayList = this.A0;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            tw3 tw3VarC = ((ox1) arrayList.get(i)).c(Integer.MIN_VALUE);
            arrayList2.add(tw3VarC);
            if (tw3VarC != null) {
                iMin = Math.min(iMin, tw3VarC.x0);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            tw3 tw3VarC2 = (tw3) arrayList2.get(i2);
            if (tw3VarC2 != null) {
                if (tw3VarC2.x0 != iMin) {
                    tw3VarC2 = ((ox1) arrayList.get(i2)).c(iMin);
                    tw3VarC2.getClass();
                }
                arrayList3.add(tw3VarC2);
            }
        }
        return arrayList3;
    }

    public final void i() {
        ox1 ox1Var = this.B0;
        ox1Var.g = this.E0;
        ox1Var.a.clear();
        ox1Var.b.clear();
        ox1Var.c.setLength(0);
        ox1Var.d = 15;
        ox1Var.e = 0;
        ox1Var.f = 0;
        ArrayList arrayList = this.A0;
        arrayList.clear();
        arrayList.add(this.B0);
    }

    public final void j(int i) {
        int i2 = this.E0;
        if (i2 == i) {
            return;
        }
        this.E0 = i;
        if (i != 3) {
            i();
            if (i2 == 3 || i == 1 || i == 0) {
                this.C0 = Collections.emptyList();
                return;
            }
            return;
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.A0;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((ox1) arrayList.get(i3)).g = i;
            i3++;
        }
    }

    @Override // defpackage.ey1, defpackage.j24
    public final void release() {
    }
}
