package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ga1 extends taf {
    public static final /* synthetic */ k77[] F0;
    public static final wia G0;
    public final grd A0;
    public final grd B0;
    public final e3 C0;
    public volatile Long D0;
    public final l05 E0;
    public final fna X;
    public final t97 Y;
    public final t97 Z;
    public final String b;
    public final d4b c;
    public final jrf o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0 = ez3.O(3, new c6(25, this));

    static {
        hc9 hc9Var = new hc9(ga1.class, "requestParticipantsJob", "getRequestParticipantsJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        F0 = new k77[]{hc9Var};
        G0 = new wia(new ub0("", Long.MIN_VALUE), fye.c(phc.S1).toString());
    }

    public ga1(String str, d4b d4bVar, jrf jrfVar, fna fnaVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.b = str;
        this.c = d4bVar;
        this.o = jrfVar;
        this.X = fnaVar;
        this.Y = t97Var;
        this.Z = t97Var4;
        this.w0 = t97Var5;
        this.x0 = t97Var6;
        this.y0 = t97Var3;
        hy7 hy7Var = hy7.a;
        grd grdVarA = hrd.a(new y91(null, hy7Var, hy7Var, true, new lge(""), null, null));
        this.A0 = grdVarA;
        this.B0 = grdVarA;
        this.C0 = hwf.t();
        this.E0 = new l05(0);
        xs7.E(this.a, ((n3a) ((pae) t97Var3.getValue())).b(), null, new w91(this, null), 2);
        ez3.N(new ck5(new uv(new s0c(((jp1) t97Var2.getValue()).a), 19), new x91(this, null), 5), this.a);
        if (this.D0 != null) {
            return;
        }
        xs7.E(this.a, null, null, new z91(this, null), 3);
    }

    public static final mge q(ga1 ga1Var, List list, int i) {
        List listI;
        ii3 ii3Var;
        ga1Var.getClass();
        if (i == 0) {
            return new hge(r1a.V1);
        }
        String strA = null;
        if (i == 1) {
            tf3 tf3Var = (tf3) o23.X(list);
            if (tf3Var != null && (listI = tf3Var.i()) != null && (ii3Var = (ii3) o23.X(listI)) != null) {
                strA = ii3Var.a();
            }
            if (strA == null) {
                strA = "";
            }
            return new lge(strA);
        }
        if (i != 2) {
            return new dge(q1a.b, i);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ii3 ii3Var2 = (ii3) o23.X(((tf3) it.next()).i());
            String str = ii3Var2 != null ? ii3Var2.a : null;
            if (str != null) {
                arrayList.add(str);
            }
        }
        return new lge(o23.c0(arrayList, null, null, null, null, 63));
    }

    public final void r(boolean z) {
        grd grdVar;
        Object value;
        fna fnaVar = this.X;
        qna qnaVarA = fnaVar.a();
        String[] strArr = qna.h;
        if (qnaVarA.b(strArr)) {
            iq1 iq1Var = (iq1) this.Z.getValue();
            iq1Var.getClass();
            iq1.c(iq1Var, "AUDIO_ENABLED", null, null, Integer.valueOf(z ? 1 : 0), null, null, true, 52);
            do {
                grdVar = this.A0;
                value = grdVar.getValue();
            } while (!grdVar.b(value, y91.a((y91) value, null, !fnaVar.a().b(qna.h) ? hy7.X : z ? hy7.b : hy7.a, null, false, null, null, null, 125)));
            return;
        }
        qna qnaVarA2 = fnaVar.a();
        int i = r1a.E;
        qnaVarA2.getClass();
        int i2 = iub.permissions_audio_title;
        int i3 = baa.g;
        jrf jrfVar = this.o;
        if (qna.i(jrfVar, strArr)) {
            jrfVar.c(strArr, 160, i2, i, i3);
        } else {
            qnaVarA2.f(jrfVar, strArr, 160);
        }
    }

    public final void s(boolean z) {
        grd grdVar;
        Object value;
        fna fnaVar = this.X;
        if (!fnaVar.a().b(qna.l)) {
            fnaVar.a().h(this.o);
            return;
        }
        iq1 iq1Var = (iq1) this.Z.getValue();
        iq1Var.getClass();
        iq1.c(iq1Var, "VIDEO_ENABLED", null, null, Integer.valueOf(z ? 1 : 0), null, null, true, 52);
        do {
            grdVar = this.A0;
            value = grdVar.getValue();
        } while (!grdVar.b(value, y91.a((y91) value, null, null, !fnaVar.a().b(qna.l) ? hy7.X : z ? hy7.b : hy7.a, false, null, null, null, 123)));
    }
}
