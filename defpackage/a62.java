package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.List;
import org.apache.http.HttpStatus;

/* loaded from: classes2.dex */
public final class a62 implements hx9 {
    public Object X;
    public int a;
    public long b;
    public long c;
    public Object o;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0032 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ud3 b(defpackage.dzf r4, com.google.android.gms.common.internal.a r5, int r6) {
        /*
            p4g r5 = r5.J0
            r0 = 0
            if (r5 != 0) goto L7
            r5 = r0
            goto L9
        L7:
            ud3 r5 = r5.o
        L9:
            if (r5 == 0) goto L36
            boolean r1 = r5.b
            if (r1 == 0) goto L36
            int[] r1 = r5.o
            r2 = 0
            if (r1 != 0) goto L24
            int[] r1 = r5.Y
            if (r1 != 0) goto L19
            goto L2b
        L19:
            int r3 = r1.length
            if (r2 >= r3) goto L2b
            r3 = r1[r2]
            if (r3 != r6) goto L21
            goto L36
        L21:
            int r2 = r2 + 1
            goto L19
        L24:
            int r3 = r1.length
            if (r2 >= r3) goto L36
            r3 = r1[r2]
            if (r3 != r6) goto L33
        L2b:
            int r4 = r4.n
            int r6 = r5.X
            if (r4 >= r6) goto L32
            return r5
        L32:
            return r0
        L33:
            int r2 = r2 + 1
            goto L24
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a62.b(dzf, com.google.android.gms.common.internal.a, int):ud3");
    }

    public b62 a() {
        if (((List) this.X) == null) {
            this.X = Collections.emptyList();
        }
        return new b62((h62) this.o, this.a, this.b, this.c, (List) this.X);
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j;
        int iElapsedRealtime;
        if (((qa6) this.o).a()) {
            ofc ofcVar = (ofc) nfc.o().b;
            if (ofcVar == null || ofcVar.b) {
                dzf dzfVar = (dzf) ((qa6) this.o).y0.get((zk) this.X);
                if (dzfVar != null) {
                    ok okVar = dzfVar.d;
                    if (okVar instanceof a) {
                        a aVar = (a) okVar;
                        long j2 = 0;
                        boolean z = this.b > 0;
                        int i7 = aVar.E0;
                        if (ofcVar != null) {
                            z &= ofcVar.c;
                            int i8 = ofcVar.o;
                            int i9 = ofcVar.X;
                            i = ofcVar.a;
                            if (aVar.J0 != null && !aVar.c()) {
                                ud3 ud3VarB = b(dzfVar, aVar, this.a);
                                if (ud3VarB == null) {
                                    return;
                                }
                                boolean z2 = ud3VarB.c && this.b > 0;
                                i9 = ud3VarB.X;
                                z = z2;
                            }
                            i3 = i8;
                            i2 = i9;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        qa6 qa6Var = (qa6) this.o;
                        if (task.h()) {
                            i5 = 0;
                            i6 = 0;
                        } else {
                            if (((n6g) task).d) {
                                i5 = 100;
                            } else {
                                Exception excE = task.e();
                                if (excE instanceof ApiException) {
                                    Status status = ((ApiException) excE).a;
                                    i4 = status.a;
                                    nd3 nd3Var = status.o;
                                    if (nd3Var != null) {
                                        i6 = nd3Var.b;
                                        i5 = i4;
                                    }
                                } else {
                                    i4 = HttpStatus.SC_SWITCHING_PROTOCOLS;
                                }
                                i5 = i4;
                            }
                            i6 = -1;
                        }
                        if (z) {
                            long j3 = this.b;
                            long j4 = this.c;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                            j = j3;
                            j2 = jCurrentTimeMillis;
                        } else {
                            j = 0;
                            iElapsedRealtime = -1;
                        }
                        qa6Var.getClass();
                        nzf nzfVar = new nzf(new t39(this.a, i5, i6, j, j2, null, null, i7, iElapsedRealtime), i, i3, i2);
                        z59 z59Var = qa6Var.B0;
                        z59Var.sendMessage(z59Var.obtainMessage(18, nzfVar));
                    }
                }
            }
        }
    }
}
