package defpackage;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class uqf implements d75 {
    public static final Pattern g = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern h = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final bke b;
    public h75 d;
    public int f;
    public final yze c = new yze(3, false);
    public byte[] e = new byte[LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY];

    public uqf(String str, bke bkeVar) {
        this.a = str;
        this.b = bkeVar;
    }

    public final ape a(long j) {
        ape apeVarB = this.d.B(0, 3);
        tu5 tu5Var = new tu5();
        tu5Var.k = "text/vtt";
        tu5Var.c = this.a;
        tu5Var.o = j;
        apeVarB.d(tu5Var.a());
        this.d.w();
        return apeVarB;
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.d = h75Var;
        h75Var.K(new si5(-9223372036854775807L));
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) {
        q74 q74Var = (q74) f75Var;
        q74Var.r(this.e, 0, 6, false);
        byte[] bArr = this.e;
        yze yzeVar = this.c;
        yzeVar.F(6, bArr);
        if (wqf.a(yzeVar)) {
            return true;
        }
        q74Var.r(this.e, 6, 3, false);
        yzeVar.F(9, this.e);
        return wqf.a(yzeVar);
    }

    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws ParserException, EOFException, InterruptedIOException {
        String strI;
        this.d.getClass();
        int i = (int) ((q74) f75Var).c;
        int i2 = this.f;
        byte[] bArr = this.e;
        if (i2 == bArr.length) {
            this.e = Arrays.copyOf(bArr, ((i != -1 ? i : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.e;
        int i3 = this.f;
        int i4 = ((q74) f75Var).read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.f + i4;
            this.f = i5;
            if (i == -1 || i5 != i) {
                return 0;
            }
        }
        yze yzeVar = new yze(this.e);
        wqf.d(yzeVar);
        String strI2 = yzeVar.i();
        long j = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strI2)) {
                while (true) {
                    String strI3 = yzeVar.i();
                    if (strI3 == null) {
                        break;
                    }
                    if (wqf.a.matcher(strI3).matches()) {
                        do {
                            strI = yzeVar.i();
                            if (strI != null) {
                            }
                        } while (!strI.isEmpty());
                    } else {
                        Matcher matcher2 = rqf.a.matcher(strI3);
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
                long jC2 = wqf.c(strGroup);
                long jB = this.b.b(((((j + jC2) - jC) * 90000) / 1000000) % 8589934592L);
                ape apeVarA = a(jB - jC2);
                byte[] bArr3 = this.e;
                int i6 = this.f;
                yze yzeVar2 = this.c;
                yzeVar2.F(i6, bArr3);
                apeVarA.c(this.f, yzeVar2);
                apeVarA.b(jB, 1, this.f, 0, null);
                return -1;
            }
            if (strI2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = g.matcher(strI2);
                if (!matcher3.find()) {
                    throw ParserException.a(null, strI2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strI2) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                }
                Matcher matcher4 = h.matcher(strI2);
                if (!matcher4.find()) {
                    throw ParserException.a(null, strI2.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strI2) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = wqf.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                j = (Long.parseLong(strGroup3) * 1000000) / 90000;
            }
            strI2 = yzeVar.i();
        }
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
