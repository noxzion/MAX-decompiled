package defpackage;

import org.apache.http.cookie.ClientCookie;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class bp7 {
    public static final /* synthetic */ int F = 0;
    public final t97 A;
    public final t97 B;
    public final t97 C;
    public final t97 D;
    public final t97 E;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final t97 r;
    public final t97 s;
    public final t97 t;
    public final t97 u;
    public final t97 v;
    public final t97 w;
    public final t97 x;
    public final t97 y;
    public final t97 z;

    public bp7(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17, t97 t97Var18, t97 t97Var19, t97 t97Var20, t97 t97Var21, t97 t97Var22, t97 t97Var23, t97 t97Var24, t97 t97Var25, t97 t97Var26, t97 t97Var27, t97 t97Var28, t97 t97Var29, t97 t97Var30, t97 t97Var31) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        this.g = t97Var7;
        this.h = t97Var8;
        this.i = t97Var9;
        this.j = t97Var10;
        this.k = t97Var11;
        this.l = t97Var12;
        this.m = t97Var13;
        this.n = t97Var14;
        this.o = t97Var15;
        this.p = t97Var16;
        this.q = t97Var17;
        this.r = t97Var18;
        this.s = t97Var19;
        this.t = t97Var20;
        this.u = t97Var21;
        this.v = t97Var22;
        this.w = t97Var23;
        this.x = t97Var24;
        this.y = t97Var25;
        this.z = t97Var26;
        this.A = t97Var27;
        this.B = t97Var28;
        this.C = t97Var29;
        this.D = t97Var30;
        this.E = t97Var31;
    }

    public static final long a(k7c k7cVar) {
        int i = zp4.o;
        long jQ = mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
        long jG = zp4.g(jQ, k7cVar.a);
        k7cVar.a = jQ;
        return jG;
    }

    public final gj b() {
        return (gj) this.D.getValue();
    }

    public final w10 c() {
        return (w10) this.t.getValue();
    }

    public final jq1 d() {
        return (jq1) this.B.getValue();
    }

    public final t52 e() {
        return (t52) this.h.getValue();
    }

    public final rf4 f() {
        return (rf4) this.d.getValue();
    }

    public final l95 g() {
        return (l95) this.x.getValue();
    }

    public final in7 h() {
        return (in7) this.E.getValue();
    }

    public final u98 i() {
        return (u98) this.o.getValue();
    }

    public final r59 j() {
        return (r59) this.z.getValue();
    }

    public final noa k() {
        return (noa) this.r.getValue();
    }

    public final xoa l() {
        return (xoa) this.s.getValue();
    }

    public final g2b m() {
        return (g2b) this.c.getValue();
    }

    public final q2b n() {
        return (q2b) this.k.getValue();
    }

    public final g4b o() {
        return (g4b) this.y.getValue();
    }

    public final luf p() {
        return (luf) this.l.getValue();
    }

    public final void q(jo7 jo7Var, long j) {
        jo7 jo7Var2;
        long jLongValue;
        bp7 bp7Var;
        long j2 = ((j2b) m()).a.g.getLong("app.last.chat.marker", 0L);
        Long lValueOf = Long.valueOf(j2);
        if (j2 == 0) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
            jo7Var2 = jo7Var;
        } else {
            jo7Var2 = jo7Var;
            jLongValue = Long.MAX_VALUE;
        }
        long j3 = jo7Var2.z0;
        Long lValueOf2 = Long.valueOf(j3);
        if (j3 == 0) {
            lValueOf2 = null;
        }
        long jMin = Math.min(jLongValue, lValueOf2 != null ? lValueOf2.longValue() : Long.MAX_VALUE);
        if (jMin == Long.MAX_VALUE || jMin <= 0) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var == null) {
            bp7Var = this;
        } else {
            if (fn6Var.c()) {
                tn7 tn7Var = tn7.X;
                yzc yzcVar = ((j2b) m()).b;
                yzcVar.getClass();
                int iO = (int) yzcVar.o(PmsKey.f21chatspagesize, 50);
                StringBuilder sbK = hr1.k(jMin, "api.chatsList(", ", ");
                sbK.append(j);
                sbK.append(", ");
                sbK.append(iO);
                sbK.append(")");
                fn6Var.d(tn7Var, "bp7", sbK.toString(), null);
            }
            bp7Var = this;
        }
        pk pkVar = (pk) bp7Var.a.getValue();
        yzc yzcVar2 = ((j2b) m()).b;
        yzcVar2.getClass();
        gy9 gy9Var = (gy9) pkVar;
        sce.d(gy9Var.A(), new iq2((int) yzcVar2.o(PmsKey.f21chatspagesize, 50), ((j2b) gy9Var.z()).a.n(), jMin, j), false, 0, 12);
    }

    public final void r() {
        long j;
        i03 i03Var = ((j2b) m()).a;
        long j2 = i03Var.g.getLong("app.reset.at.time", 0L);
        String strF = ((zy9) this.b.getValue()).f();
        long jM = i03Var.m();
        if (j2 > 0 && j2 < jM && strF != null && strF.length() != 0) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                tn7 tn7Var = tn7.X;
                StringBuilder sbK = hr1.k(j2, "Drop cache: resetAt=", ", lastLogin=");
                sbK.append(jM);
                fn6Var.d(tn7Var, "bp7", sbK.toString(), null);
            }
            ((n3a) ((pae) this.A.getValue())).b().mo16dispatch(bw4.a, new eq6(4, this));
            return;
        }
        gy9 gy9Var = (gy9) ((pk) this.a.getValue());
        j2b j2bVar = (j2b) gy9Var.z();
        i03 i03Var2 = j2bVar.a;
        long jO = i03Var2.o();
        long j3 = i03Var2.g.getLong("user.contactsLastSync", 0L);
        long jE = i03Var2.e("user.presenceLastSync", 0L);
        String name = gy9.class.getName();
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            tn7 tn7Var2 = tn7.X;
            String strT = ez3.T(Long.valueOf(jO));
            String strT2 = ez3.T(Long.valueOf(j3));
            String strT3 = ez3.T(Long.valueOf(jE));
            StringBuilder sbJ = c3d.j("LoginTamTask: chatsLastSync = ", strT, ", contactLastSync = ", strT2, ", presenceLastSync = ");
            sbJ.append(strT3);
            fn6Var2.d(tn7Var2, name, sbJ.toString(), null);
        }
        String strV = j2bVar.b.v(uqc.a, null);
        if (j2bVar.b.g.getInt(ClientCookie.VERSION_ATTR, 1) < 6) {
            j2bVar.b.j(6, ClientCookie.VERSION_ATTR);
            strV = null;
            j = 0;
        } else {
            j = jO;
        }
        long jN = ((j2b) gy9Var.z()).a.n();
        String strF2 = ((zy9) gy9Var.d.getValue()).f();
        if (strF2 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        gy9.v(gy9Var, new go7(jN, strF2, j, j3, jE, strV, i03Var2.g.getLong("user.callsLastSync", 0L), i03Var2.g.getLong("app.last.login.time", 0L), i03Var2.g.getLong("user.draftsLastSync", -1L)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0547 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x096e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0978  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a73  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0a75  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0a86  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x036a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r0v39, types: [int] */
    /* JADX WARN: Type inference failed for: r11v49, types: [f03] */
    /* JADX WARN: Type inference failed for: r1v52, types: [int] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(long r35, defpackage.jo7 r37, long r38, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instructions count: 2719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp7.s(long, jo7, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void t(boolean z, vf4 vf4Var, long j) {
        ((bd) this.g.getValue()).e(zp4.e(j), z ? "FIRST_LOGIN_PROCESSING_TIME" : "LOGIN_PROCESSING_TIME", vf4Var.name());
    }

    public final void u(boolean z, vf4 vf4Var, long j) {
        ((bd) this.g.getValue()).e(zp4.e(j), z ? "INTERACTIVE_FIRST_LOGIN_PROCESSING_TIME" : "INTERACTIVE_LOGIN_PROCESSING_TIME", vf4Var.name());
    }

    /* JADX WARN: Path cross not found for [B:109:0x04bf, B:112:0x04d2], limit reached: 124 */
    /* JADX WARN: Path cross not found for [B:112:0x04d2, B:109:0x04bf], limit reached: 124 */
    /* JADX WARN: Path cross not found for [B:48:0x01c6, B:52:0x01d6], limit reached: 124 */
    /* JADX WARN: Path cross not found for [B:52:0x01d6, B:48:0x01c6], limit reached: 124 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0466  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0144 -> B:40:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x03f2 -> B:93:0x03f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0441 -> B:96:0x0464). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0448 -> B:96:0x0464). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(java.util.Map r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 1315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp7.v(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
