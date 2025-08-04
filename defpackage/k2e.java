package defpackage;

import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class k2e implements icf, of3, cr3 {
    public Object a;

    public k2e() {
        this.a = j06.o;
    }

    public static List c(List list, v1b v1bVar) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ep0 ep0Var = (ep0) list.get(i);
            try {
                if (v1bVar.test(ep0Var)) {
                    long j = (ep0Var.a * 31) + i;
                    String str = ep0Var.c;
                    arrayList.add(new e2e(j, 3, str, ep0Var.d, str, null, null, null));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    public static p2e d(String str, int i, n62 n62Var) {
        int i2;
        boolean z = true;
        boolean z2 = !str.isEmpty() && str.charAt(0) == '/';
        n62 n62Var2 = n62.a;
        p2e p2eVar = p2e.c;
        p2e p2eVar2 = p2e.o;
        if (n62Var == n62Var2) {
            if (ehe.d.matcher(str).matches()) {
                return p2eVar2;
            }
            if (z2) {
                return p2eVar;
            }
        }
        if (ehe.b.matcher(str).matches() || ehe.e.matcher(str).matches() || z2) {
            return p2eVar;
        }
        if (ehe.f.matcher(str).matches()) {
            return p2eVar2;
        }
        if (!str.isEmpty() && str.charAt(0) == '@') {
            if (r1g.p(str)) {
                i2 = 0;
            } else {
                i2 = 0;
                for (int i3 = 0; i3 < str.length(); i3++) {
                    if (str.charAt(i3) == '@') {
                        i2++;
                    }
                }
            }
            if (i2 == 1 && !str.contains(" ") && !str.endsWith("\n")) {
                return p2e.a;
            }
        }
        String strH = h(i, str);
        int iE = e(i, str);
        boolean zP = r1g.p(strH);
        p2e p2eVar3 = p2e.X;
        if (zP) {
            return p2eVar3;
        }
        if (iE != 0) {
            char cCharAt = str.charAt(iE - 1);
            if (!(cCharAt == ' ' || cCharAt == '\n')) {
                z = false;
            }
        }
        return (strH.charAt(0) != '@' || !z || strH.endsWith(" ") || strH.endsWith("\n")) ? p2eVar3 : p2e.b;
    }

    public static int e(int i, CharSequence charSequence) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == ' ' || cCharAt == '\n') {
                return -1;
            }
            if (charSequence.charAt(i2) == '@') {
                return i2;
            }
        }
        return 0;
    }

    public static String h(int i, String str) {
        if (r1g.p(str)) {
            return str;
        }
        int iE = e(i, str);
        while (true) {
            if (i >= str.length()) {
                i = str.length();
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == ' ' || cCharAt == '\n') {
                break;
            }
            i++;
        }
        return (iE == i || iE < 0 || i < 0) ? "" : str.substring(iE, i);
    }

    @Override // defpackage.icf
    public zg9 a(int i) {
        List list = (List) ((SparseArray) this.a).get(i);
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException(wn6.h(i, "Cannot find the wrapper for global view type "));
        }
        return (zg9) list.get(0);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        cia ciaVar = (cia) this.a;
        double dAbs = Math.abs(dDoubleValue - ciaVar.i);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        cac cacVar = ciaVar.a;
        boolean z = dAbs > cacVar.a;
        boolean z2 = jElapsedRealtime - ciaVar.j > ((long) cacVar.c);
        u16 u16Var = ciaVar.f;
        if (z || z2) {
            ciaVar.j = jElapsedRealtime;
            u16Var.invoke("submit p2p network status");
            ciaVar.i = dDoubleValue;
            ciaVar.e.invoke(Double.valueOf(dDoubleValue));
            return;
        }
        u16Var.invoke("not valuable network status diff: " + dAbs + ": " + ciaVar.i + " -> " + dDoubleValue);
    }

    @Override // defpackage.icf
    public hcf b(zg9 zg9Var) {
        return new d4b(this, zg9Var, false, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List f(java.lang.String r11, int r12, java.util.List r13, defpackage.j2e r14) {
        /*
            r10 = this;
            java.lang.Object r10 = r10.a
            n62 r10 = (defpackage.n62) r10
            p2e r0 = d(r11, r12, r10)
            int r0 = r0.ordinal()
            r1 = 64
            r2 = 0
            r3 = 1
            if (r0 == 0) goto Lc9
            if (r0 == r3) goto Laf
            r12 = 2
            if (r0 == r12) goto L96
            r14 = 3
            if (r0 == r14) goto L20
            java.util.List r10 = java.util.Collections.emptyList()
            goto Le3
        L20:
            java.lang.String r14 = "\\s"
            java.lang.String[] r14 = r11.split(r14)
            n62 r0 = defpackage.n62.a
            if (r10 != r0) goto L32
            int r12 = r14.length
            if (r12 < r3) goto L30
            r12 = r14[r2]
            goto L3f
        L30:
            r12 = r11
            goto L3f
        L32:
            int r1 = r14.length
            if (r1 < r12) goto L30
            r12 = r14[r2]
            r14 = r14[r3]
            java.lang.String r1 = " "
            java.lang.String r12 = defpackage.me4.i(r12, r1, r14)
        L3f:
            q52 r14 = new q52
            r1 = 8
            r14.<init>(r12, r1)
            java.util.List r12 = c(r13, r14)
            if (r10 != r0) goto L4f
            java.util.regex.Pattern r10 = defpackage.ehe.d
            goto L51
        L4f:
            java.util.regex.Pattern r10 = defpackage.ehe.f
        L51:
            java.util.regex.Matcher r10 = r10.matcher(r11)
            boolean r10 = r10.matches()
            if (r10 == 0) goto L91
            java.util.ArrayList r10 = new java.util.ArrayList
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            int r11 = r12.size()
            r10.<init>(r11)
            java.util.Iterator r11 = r12.iterator()
        L6a:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Le3
            java.lang.Object r12 = r11.next()
            e2e r12 = (defpackage.e2e) r12     // Catch: java.lang.Throwable -> L8a
            e2e r13 = new e2e     // Catch: java.lang.Throwable -> L8a
            long r1 = r12.a     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r12.d     // Catch: java.lang.Throwable -> L8a
            r7 = 0
            r8 = 0
            r3 = 4
            r9 = 0
            r4 = 0
            r0 = r13
            r5 = r6
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8a
            r10.add(r13)     // Catch: java.lang.Throwable -> L8a
            goto L6a
        L8a:
            r10 = move-exception
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            r11.<init>(r10)
            throw r11
        L91:
            java.util.List r10 = java.util.Collections.emptyList()
            goto Le3
        L96:
            q52 r10 = new q52
            r12 = 7
            r10.<init>(r11, r12)
            java.util.List r10 = c(r13, r10)
            r11 = r10
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto Laa
            goto Le3
        Laa:
            java.util.List r10 = java.util.Collections.emptyList()
            goto Le3
        Laf:
            java.lang.String r10 = h(r12, r11)
            int r11 = r10.length()
            if (r11 != r3) goto Lc4
            char r11 = r10.charAt(r2)
            if (r11 != r1) goto Lc4
            java.util.List r10 = r14.c()
            goto Le3
        Lc4:
            java.util.List r10 = r14.g(r10)
            goto Le3
        Lc9:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r12 = r11.length()
            if (r12 != r3) goto Ldc
            char r12 = r11.charAt(r2)
            if (r12 != r1) goto Ldc
            java.util.List r11 = r14.c()
            goto Le0
        Ldc:
            java.util.List r11 = r14.g(r11)
        Le0:
            r10.<init>(r11)
        Le3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2e.f(java.lang.String, int, java.util.List, j2e):java.util.List");
    }

    public Long g() {
        Long l = (Long) this.a;
        Long lValueOf = l == null ? null : Long.valueOf(SystemClock.elapsedRealtime() - l.longValue());
        this.a = Long.valueOf(SystemClock.elapsedRealtime());
        return lValueOf;
    }

    public void i(long j, long j2) {
        kqe kqeVar = (kqe) this.a;
        m55 m55Var = kqeVar.q;
        m55Var.getClass();
        boolean z = true;
        oyb.d(j >= 0 || j == -9223372036854775807L);
        m55Var.b = j;
        if (j2 <= 0 && j2 != -1) {
            z = false;
        }
        oyb.c("Invalid file size = " + j2, z);
        m55Var.c = j2;
        oqe oqeVar = kqeVar.r;
        oqeVar.getClass();
        oqeVar.g();
        oqeVar.j.b(null, 4, 0, 0).b();
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        v2b v2bVar = (v2b) this.a;
        if (!task.h() && !((n6g) task).d) {
            Exception excE = task.e();
            if (excE instanceof ApiException) {
                int i = ((ApiException) excE).a.a;
                if (i == 43001 || i == 43002 || i == 43003 || i == 17) {
                    w4g w4gVar = (w4g) v2bVar.c;
                    w4gVar.getClass();
                    vde vdeVar = new vde();
                    ((ExecutorService) w4gVar.o).execute(new mzf(w4gVar, 2, vdeVar));
                    task = vdeVar.a;
                } else if (i == 43000) {
                    task = gwf.n(new Exception("Failed to get app set ID due to an internal error. Please try again later."));
                } else if (i == 15) {
                    return gwf.n(new Exception("The operation to get app set ID timed out. Please try again later."));
                }
            }
        }
        return task;
    }

    public /* synthetic */ k2e(Object obj) {
        this.a = obj;
    }
}
