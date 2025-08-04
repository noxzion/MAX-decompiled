package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;

/* loaded from: classes.dex */
public final class jb1 extends taf {
    public final we1 X;
    public volatile Long Y;
    public final grd Z;
    public final String b;
    public final nu7 c;
    public final nxc o;
    public final t0c w0;
    public final l05 x0;

    public jb1(boolean z, Long l, String str, String str2, nu7 nu7Var, nxc nxcVar, op1 op1Var, we1 we1Var) {
        this.b = str;
        this.c = nu7Var;
        this.o = nxcVar;
        this.X = we1Var;
        grd grdVarA = hrd.a(za1.j);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        this.x0 = new l05(0);
        ez3.N(new ck5(new s0c(op1Var.a), new hb1(this, null), 5), this.a);
        if (!(true ^ (str == null || str.length() == 0))) {
            r();
        } else {
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            s(z, str, str2, l);
        }
    }

    public final void q(long j) {
        long j2 = i1a.b;
        if (j == j2) {
            r();
            return;
        }
        t0c t0cVar = this.w0;
        CharSequence charSequence = ((za1) t0cVar.a.getValue()).c;
        l05 l05Var = this.x0;
        if (charSequence == null) {
            taf.o(l05Var, new s81(new hge(j1a.m)));
            return;
        }
        if (j == i1a.a) {
            CharSequence charSequence2 = ((za1) t0cVar.a.getValue()).c;
            if (charSequence2 != null) {
                taf.o(l05Var, new p81(charSequence2));
                return;
            }
            return;
        }
        if (j == i1a.c) {
            taf.o(l05Var, new q81(charSequence));
            return;
        }
        if (j == i1a.d) {
            taf.o(l05Var, new r81(charSequence));
            return;
        }
        if (j != i1a.e) {
            if (j == j2) {
                r();
            }
        } else {
            this.X.j(charSequence.toString(), !((za1) t0cVar.a.getValue()).i, false, ((za1) t0cVar.a.getValue()).i, new x2(this, 11, charSequence));
        }
    }

    public final void r() {
        if (((za1) this.w0.a.getValue()).c == null && this.Y == null) {
            xs7.E(this.a, null, null, new ib1(this, null), 3);
            return;
        }
        String name = jb1.class.getName();
        boolean z = ((za1) this.w0.a.getValue()).c != null;
        udd.T(name, "Skip creating call link: callLink=" + z + " createJoinLinkRequestId=" + this.Y, new Object[0]);
    }

    public final void s(boolean z, CharSequence charSequence, String str, Long l) {
        grd grdVar;
        Object value;
        za1 za1Var;
        ub0 ub0Var;
        mge lgeVar;
        String strW;
        SpannableStringBuilder spannableStringBuilder;
        do {
            grdVar = this.Z;
            value = grdVar.getValue();
            za1Var = (za1) value;
            ub0Var = null;
            String str2 = z ^ true ? str : null;
            nu7 nu7Var = this.c;
            nu7Var.getClass();
            Context context = (Context) nu7Var.a;
            if (l != null) {
                long jLongValue = l.longValue();
                if (str2 == null) {
                    str2 = "";
                }
                ub0Var = new ub0(String.valueOf(new lge(str2).a(context)), jLongValue);
            }
            lgeVar = str != null ? new lge(str) : new hge(j1a.k);
            strW = at7.W(charSequence.toString());
            spannableStringBuilder = new SpannableStringBuilder(at7.W(charSequence.toString()));
            spannableStringBuilder.setSpan(new whe(km4.y0.n(context).g(), new v81(nu7Var, 1)), 0, spannableStringBuilder.length(), 17);
        } while (!grdVar.b(value, za1.a(za1Var, ub0Var, strW, new xa1(new lge(spannableStringBuilder)), lgeVar, this.b == null, 225)));
    }
}
