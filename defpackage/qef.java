package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.math.RoundingMode;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class qef implements ref, sef {
    public static final int[] n = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] o = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, HttpStatus.SC_TEMPORARY_REDIRECT, 337, 371, HttpStatus.SC_REQUEST_TIMEOUT, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public static final int[] p = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] q = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, HttpStatus.SC_TEMPORARY_REDIRECT, 337, 371, HttpStatus.SC_REQUEST_TIMEOUT, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    public final /* synthetic */ int a = 0;
    public final int b;
    public final byte[] c;
    public final int d;
    public int e;
    public long f;
    public int g;
    public long h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;

    public qef(h75 h75Var, ape apeVar, wef wefVar) throws ParserException {
        this.i = h75Var;
        this.j = apeVar;
        this.k = wefVar;
        int i = wefVar.b;
        int iMax = Math.max(1, i / 10);
        this.d = iMax;
        byte[] bArr = wefVar.e;
        int length = bArr.length;
        byte b = bArr[0];
        byte b2 = bArr[1];
        int i2 = ((bArr[3] & 255) << 8) | (bArr[2] & 255);
        this.b = i2;
        int i3 = wefVar.a;
        int i4 = wefVar.c;
        int i5 = (((i4 - (i3 * 4)) * 8) / (wefVar.d * i3)) + 1;
        if (i2 != i5) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i5);
            sb.append("; got: ");
            sb.append(i2);
            throw ParserException.a(null, sb.toString());
        }
        int iG = mze.g(iMax, i2);
        this.c = new byte[iG * i4];
        this.l = new yze(i2 * 2 * i3 * iG);
        int i6 = ((i4 * i) * 8) / i2;
        tu5 tu5Var = new tu5();
        tu5Var.k = "audio/raw";
        tu5Var.f = i6;
        tu5Var.g = i6;
        tu5Var.l = iMax * 2 * i3;
        tu5Var.x = i3;
        tu5Var.y = i;
        tu5Var.z = 2;
        this.m = new vu5(tu5Var);
    }

    @Override // defpackage.ref, defpackage.sef
    public final void a(long j) {
        switch (this.a) {
            case 0:
                this.e = 0;
                this.f = j;
                this.g = 0;
                this.h = 0L;
                break;
            default:
                this.e = 0;
                this.f = j;
                this.g = 0;
                this.h = 0L;
                break;
        }
    }

    @Override // defpackage.ref, defpackage.sef
    public final void b(int i, long j) {
        switch (this.a) {
            case 0:
                ((h75) this.i).K(new xef((wef) this.k, this.b, i, j));
                ((ape) this.j).d((vu5) this.m);
                break;
            default:
                ((i75) this.i).M(new yef((wef) this.k, this.b, i, j));
                ((bpe) this.j).e((xu5) this.m);
                break;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0047 A[ADDED_TO_REGION, EDGE_INSN: B:44:0x0047->B:14:0x0047 BREAK  A[LOOP:0: B:6:0x0025->B:13:0x0041], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003e -> B:4:0x0022). Please report as a decompilation issue!!! */
    @Override // defpackage.sef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(defpackage.r74 r26, long r27) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.c(r74, long):boolean");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0047 A[ADDED_TO_REGION, EDGE_INSN: B:44:0x0047->B:14:0x0047 BREAK  A[LOOP:0: B:6:0x0025->B:13:0x0041], REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003e -> B:4:0x0022). Please report as a decompilation issue!!! */
    @Override // defpackage.ref
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(defpackage.q74 r26, long r27) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qef.d(q74, long):boolean");
    }

    public final void e(int i) {
        Object obj = this.j;
        Object obj2 = this.k;
        switch (this.a) {
            case 0:
                long J = this.f + mze.J(this.h, 1000000L, r1.b);
                int i2 = i * 2 * ((wef) obj2).a;
                ((ape) obj).b(J, 1, i2, this.g - i2, null);
                this.h += i;
                this.g -= i2;
                break;
            default:
                long j = this.f;
                long j2 = this.h;
                wef wefVar = (wef) obj2;
                long j3 = wefVar.b;
                int i3 = oze.a;
                long jA0 = j + oze.a0(j2, 1000000L, j3, RoundingMode.FLOOR);
                int i4 = i * 2 * wefVar.a;
                ((bpe) obj).a(jA0, 1, i4, this.g - i4, null);
                this.h += i;
                this.g -= i4;
                break;
        }
    }

    public qef(i75 i75Var, bpe bpeVar, wef wefVar) throws androidx.media3.common.ParserException {
        this.i = i75Var;
        this.j = bpeVar;
        this.k = wefVar;
        int i = wefVar.b;
        int iMax = Math.max(1, i / 10);
        this.d = iMax;
        ija ijaVar = new ija(wefVar.e);
        ijaVar.n();
        int iN = ijaVar.n();
        this.b = iN;
        int i2 = wefVar.a;
        int i3 = wefVar.c;
        int i4 = (((i3 - (i2 * 4)) * 8) / (wefVar.d * i2)) + 1;
        if (iN == i4) {
            int iG = oze.g(iMax, iN);
            this.c = new byte[iG * i3];
            this.l = new ija(iN * 2 * i2 * iG);
            int i5 = ((i3 * i) * 8) / iN;
            uu5 uu5Var = new uu5();
            uu5Var.m = c49.l("audio/raw");
            uu5Var.g = i5;
            uu5Var.h = i5;
            uu5Var.n = iMax * 2 * i2;
            uu5Var.A = i2;
            uu5Var.B = i;
            uu5Var.C = 2;
            this.m = new xu5(uu5Var);
            return;
        }
        throw androidx.media3.common.ParserException.a(null, "Expected frames per block: " + i4 + "; got: " + iN);
    }
}
