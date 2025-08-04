package defpackage;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class vqf implements e75 {
    public static final Pattern x0 = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern y0 = Pattern.compile("MPEGTS:(-?\\d+)");
    public final boolean X;
    public i75 Y;
    public final String a;
    public final cke b;
    public final s1e o;
    public int w0;
    public final ija c = new ija();
    public byte[] Z = new byte[LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY];

    public vqf(String str, cke ckeVar, smc smcVar, boolean z) {
        this.a = str;
        this.b = ckeVar;
        this.o = smcVar;
        this.X = z;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.Y = this.X ? new it4(i75Var, this.o) : i75Var;
        i75Var.M(new wc0(-9223372036854775807L));
    }

    public final bpe a(long j) {
        bpe bpeVarMo130B = this.Y.mo130B(0, 3);
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("text/vtt");
        uu5Var.d = this.a;
        uu5Var.r = j;
        bpeVarMo130B.e(uu5Var.a());
        this.Y.w();
        return bpeVarMo130B;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        String strH;
        this.Y.getClass();
        int i = (int) ((r74) g75Var).c;
        int i2 = this.w0;
        byte[] bArr = this.Z;
        if (i2 == bArr.length) {
            this.Z = Arrays.copyOf(bArr, ((i != -1 ? i : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.Z;
        int i3 = this.w0;
        int i4 = ((r74) g75Var).read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.w0 + i4;
            this.w0 = i5;
            if (i == -1 || i5 != i) {
                return 0;
            }
        }
        ija ijaVar = new ija(this.Z);
        xqf.d(ijaVar);
        String strH2 = ijaVar.h(f22.c);
        long j = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strH2)) {
                while (true) {
                    String strH3 = ijaVar.h(f22.c);
                    if (strH3 == null) {
                        break;
                    }
                    if (xqf.a.matcher(strH3).matches()) {
                        do {
                            strH = ijaVar.h(f22.c);
                            if (strH != null) {
                            }
                        } while (!strH.isEmpty());
                    } else {
                        Matcher matcher2 = sqf.a.matcher(strH3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    a(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = xqf.c(strGroup);
                long jB = this.b.b(((((j + jC2) - jC) * 90000) / 1000000) % 8589934592L);
                bpe bpeVarA = a(jB - jC2);
                byte[] bArr3 = this.Z;
                int i6 = this.w0;
                ija ijaVar2 = this.c;
                ijaVar2.E(i6, bArr3);
                bpeVarA.b(ijaVar2, this.w0, 0);
                bpeVarA.a(jB, 1, this.w0, 0, null);
                return -1;
            }
            if (strH2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = x0.matcher(strH2);
                if (!matcher3.find()) {
                    throw ParserException.a(null, "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strH2));
                }
                Matcher matcher4 = y0.matcher(strH2);
                if (!matcher4.find()) {
                    throw ParserException.a(null, "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strH2));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = xqf.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                j = (Long.parseLong(strGroup3) * 1000000) / 90000;
            }
            strH2 = ijaVar.h(f22.c);
        }
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        r74 r74Var = (r74) g75Var;
        r74Var.r(this.Z, 0, 6, false);
        byte[] bArr = this.Z;
        ija ijaVar = this.c;
        ijaVar.E(6, bArr);
        if (xqf.a(ijaVar)) {
            return true;
        }
        r74Var.r(this.Z, 6, 3, false);
        ijaVar.E(9, this.Z);
        return xqf.a(ijaVar);
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
