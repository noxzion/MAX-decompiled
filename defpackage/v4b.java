package defpackage;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class v4b implements jl0, zhd, fod, g1e, ktc, uw9, u1e, hx9 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public /* synthetic */ v4b(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public static bgd i(JSONObject jSONObject) {
        ge1 ge1VarA = ge1.a(jSONObject.getString("initiator"));
        long j = jSONObject.getLong("recordMovieId");
        String string = jSONObject.getString("recordType");
        return new bgd(j, string.equals("STREAM") ? m5c.c : string.equals("RECORD") ? m5c.b : m5c.a, ge1VarA, jSONObject.optLong("recordStartTime", System.currentTimeMillis()), r1g.x(jSONObject, "recordExternalMovieId"), r1g.x(jSONObject, "recordExternalOwnerId"));
    }

    public static u4b m() {
        String string;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/self/stat", "r");
            try {
                StringBuilder sb = new StringBuilder();
                for (String line = randomAccessFile.readLine(); line != null; line = randomAccessFile.readLine()) {
                    sb.append(line);
                }
                string = sb.toString();
                urd.l(randomAccessFile, null);
            } finally {
            }
        } catch (IOException unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        List listQ0 = h0e.q0(string, new String[]{" "}, false, 6);
        if (listQ0.size() <= 22) {
            return null;
        }
        try {
            return new u4b(Long.parseLong((String) listQ0.get(13)), Long.parseLong((String) listQ0.get(14)), Long.parseLong((String) listQ0.get(15)), Long.parseLong((String) listQ0.get(16)), Long.parseLong((String) listQ0.get(21)));
        } catch (NumberFormatException unused2) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    @Override // defpackage.uw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.nsf M(android.view.View r14, defpackage.nsf r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.c
            x3 r0 = (defpackage.x3) r0
            int r1 = r0.a
            java.lang.Object r13 = r13.b
            xp0 r13 = (defpackage.xp0) r13
            r13.getClass()
            lsf r2 = r15.a
            r3 = 7
            qy6 r3 = r2.f(r3)
            r4 = 32
            qy6 r2 = r2.f(r4)
            int r4 = r3.b
            java.lang.Object r5 = r13.b
            com.google.android.material.bottomsheet.BottomSheetBehavior r5 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r5
            r5.w = r4
            boolean r4 = defpackage.gwf.z(r14)
            int r6 = r14.getPaddingBottom()
            int r7 = r14.getPaddingLeft()
            int r8 = r14.getPaddingRight()
            boolean r9 = r5.o
            if (r9 == 0) goto L3f
            int r6 = r15.a()
            r5.v = r6
            int r10 = r0.c
            int r6 = r6 + r10
        L3f:
            int r0 = r0.b
            boolean r10 = r5.p
            int r11 = r3.a
            if (r10 == 0) goto L4d
            if (r4 == 0) goto L4b
            r7 = r0
            goto L4c
        L4b:
            r7 = r1
        L4c:
            int r7 = r7 + r11
        L4d:
            boolean r10 = r5.q
            int r12 = r3.c
            if (r10 == 0) goto L59
            if (r4 == 0) goto L56
            goto L57
        L56:
            r1 = r0
        L57:
            int r8 = r1 + r12
        L59:
            android.view.ViewGroup$LayoutParams r0 = r14.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            boolean r1 = r5.s
            r4 = 1
            if (r1 == 0) goto L6c
            int r1 = r0.leftMargin
            if (r1 == r11) goto L6c
            r0.leftMargin = r11
            r1 = r4
            goto L6d
        L6c:
            r1 = 0
        L6d:
            boolean r10 = r5.t
            if (r10 == 0) goto L78
            int r10 = r0.rightMargin
            if (r10 == r12) goto L78
            r0.rightMargin = r12
            r1 = r4
        L78:
            boolean r10 = r5.u
            if (r10 == 0) goto L85
            int r10 = r0.topMargin
            int r3 = r3.b
            if (r10 == r3) goto L85
            r0.topMargin = r3
            goto L86
        L85:
            r4 = r1
        L86:
            if (r4 == 0) goto L8b
            r14.setLayoutParams(r0)
        L8b:
            int r0 = r14.getPaddingTop()
            r14.setPadding(r7, r0, r8, r6)
            boolean r13 = r13.a
            if (r13 == 0) goto L9a
            int r14 = r2.d
            r5.m = r14
        L9a:
            if (r9 != 0) goto L9e
            if (r13 == 0) goto La1
        L9e:
            r5.R()
        La1:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.M(android.view.View, nsf):nsf");
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x039c, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    @Override // defpackage.u1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q(byte[] r20, int r21, int r22, defpackage.t1e r23, defpackage.nf3 r24) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.Q(byte[], int, int, t1e, nf3):void");
    }

    @Override // defpackage.u1e
    public int R() {
        return 1;
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        zhd zhdVar = (zhd) this.b;
        try {
            ((mhd) this.c).c.accept(obj);
            zhdVar.a(obj);
        } catch (Throwable th) {
            ek8.a0(th);
            zhdVar.onError(th);
        }
    }

    @Override // defpackage.fod
    public long b(long j) {
        uq7 uq7Var = (uq7) this.b;
        Long lValueOf = (Long) uq7Var.c(j);
        if (lValueOf == null) {
            le4 le4Var = (le4) this.c;
            long j2 = le4Var.a;
            le4Var.a = 1 + j2;
            lValueOf = Long.valueOf(j2);
            uq7Var.f(j, lValueOf);
        }
        return lValueOf.longValue();
    }

    @Override // defpackage.jl0
    public void c() {
        byte[] bArr = mze.f;
        yze yzeVar = (yze) this.c;
        yzeVar.getClass();
        yzeVar.F(bArr.length, bArr);
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        ((zhd) this.b).d(xi4Var);
    }

    @Override // defpackage.ktc
    public void e(cke ckeVar, i75 i75Var, pse pseVar) {
    }

    @Override // defpackage.ktc
    public void f(ija ijaVar) {
        mse mseVar;
        if (ijaVar.u() == 0 && (ijaVar.u() & 128) != 0) {
            ijaVar.H(6);
            int iA = ijaVar.a() / 4;
            int i = 0;
            while (true) {
                mseVar = (mse) this.c;
                if (i >= iA) {
                    break;
                }
                wx1 wx1Var = (wx1) this.b;
                ijaVar.e(0, wx1Var.b, 4);
                wx1Var.q(0);
                int i2 = wx1Var.i(16);
                wx1Var.t(3);
                if (i2 == 0) {
                    wx1Var.t(13);
                } else {
                    int i3 = wx1Var.i(13);
                    if (mseVar.w0.get(i3) == null) {
                        mseVar.w0.put(i3, new mtc(new ope(mseVar, i3)));
                        mseVar.C0++;
                    }
                }
                i++;
            }
            if (mseVar.a != 2) {
                mseVar.w0.remove(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[EDGE_INSN: B:64:0x011c->B:50:0x011c BREAK  A[LOOP:1: B:36:0x00e3->B:49:0x010b], SYNTHETIC] */
    @Override // defpackage.jl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.il0 g(defpackage.q74 r17, long r18) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4b.g(q74, long):il0");
    }

    @Override // defpackage.g1e
    public int h(long j) {
        long[] jArr = (long[]) this.c;
        int iB = mze.b(jArr, j, false);
        if (iB < jArr.length) {
            return iB;
        }
        return -1;
    }

    public void j(i75 i75Var, pse pseVar) {
        int i = 0;
        while (true) {
            bpe[] bpeVarArr = (bpe[]) this.c;
            if (i >= bpeVarArr.length) {
                return;
            }
            pseVar.a();
            pseVar.b();
            bpe bpeVarMo130B = i75Var.mo130B(pseVar.e, 3);
            xu5 xu5Var = (xu5) ((List) this.b).get(i);
            String str = xu5Var.n;
            oyb.c("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = xu5Var.a;
            if (str2 == null) {
                pseVar.b();
                str2 = pseVar.f;
            }
            uu5 uu5Var = new uu5();
            uu5Var.a = str2;
            uu5Var.m = c49.l(str);
            uu5Var.e = xu5Var.e;
            uu5Var.d = xu5Var.d;
            uu5Var.F = xu5Var.G;
            uu5Var.p = xu5Var.q;
            bpeVarMo130B.e(new xu5(uu5Var));
            bpeVarArr[i] = bpeVarMo130B;
            i++;
        }
    }

    @Override // defpackage.g1e
    public long k(int i) {
        swb.e(i >= 0);
        long[] jArr = (long[]) this.c;
        swb.e(i < jArr.length);
        return jArr[i];
    }

    @Override // defpackage.hx9
    public void l(Task task) {
        f6g f6gVar = (f6g) this.b;
        vde vdeVar = (vde) this.c;
        synchronized (f6gVar.f) {
            f6gVar.e.remove(vdeVar);
        }
    }

    public synchronized void n(ik7 ik7Var) {
        ((ArrayDeque) this.c).remove(ik7Var);
    }

    public void o(r8f r8fVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new zbe(this, 14, r8fVar));
        }
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        ((zhd) this.b).onError(th);
    }

    @Override // defpackage.g1e
    public List q(long j) {
        tw3 tw3Var;
        int iF = mze.f((long[]) this.c, j, false);
        return (iF == -1 || (tw3Var = ((tw3[]) this.b)[iF]) == tw3.G0) ? Collections.emptyList() : Collections.singletonList(tw3Var);
    }

    public String toString() {
        switch (this.a) {
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                String str = (String) this.b;
                int iE = me4.e(2, str);
                String str2 = (String) this.c;
                StringBuilder sb = new StringBuilder(me4.e(iE, str2));
                sb.append(str);
                sb.append(", ");
                sb.append(str2);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.g1e
    public int u() {
        return ((long[]) this.c).length;
    }

    public v4b(i6g i6gVar, lt4 lt4Var, int i) {
        this.a = 16;
        this.c = i6gVar;
        this.b = lt4Var;
    }

    public v4b(int i) {
        this.a = i;
        switch (i) {
            case 3:
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                this.b = new ija();
                this.c = new fqf();
                break;
            default:
                this.b = new r7e(l8.x0);
                this.c = new r7e(l8.w0);
                break;
        }
    }

    public v4b(Context context) {
        c33 c33Var;
        this.a = 9;
        int i = context.getResources().getConfiguration().uiMode & 48;
        if (i == 16) {
            c33Var = c33.a;
        } else if (i != 32) {
            c33Var = c33.c;
        } else {
            c33Var = c33.b;
        }
        grd grdVarA = hrd.a(c33Var);
        this.b = grdVarA;
        this.c = new t0c(grdVarA);
        context.registerComponentCallbacks(new ga2(2, this));
    }

    public v4b(Executor executor) {
        this.a = 10;
        this.b = executor;
        this.c = new ArrayDeque();
    }

    public v4b(List list) {
        this.a = 4;
        this.b = list;
        this.c = new bpe[list.size()];
    }

    public v4b(mhd mhdVar, zhd zhdVar) {
        this.a = 6;
        this.c = mhdVar;
        this.b = zhdVar;
    }

    public v4b(bke bkeVar) {
        this.a = 1;
        this.b = bkeVar;
        this.c = new yze(3, false);
    }

    public v4b(le4 le4Var) {
        this.a = 7;
        this.c = le4Var;
        this.b = new uq7();
    }

    public v4b(mse mseVar) {
        this.a = 11;
        this.c = mseVar;
        this.b = new wx1(new byte[4], 4, 2, (byte) 0);
    }
}
