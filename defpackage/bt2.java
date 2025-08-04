package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class bt2 extends taf implements ms7 {
    public static final /* synthetic */ k77[] U0;
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final grd I0;
    public final t0c J0;
    public final grd K0;
    public final l05 L0;
    public final l05 M0;
    public final String N0;
    public final qj O0;
    public final ju3 P0;
    public qod Q0;
    public qod R0;
    public qod S0;
    public final e3 T0;
    public final bw2 X;
    public final src Y;
    public final pae Z;
    public final i2c b;
    public final oo3 c;
    public final vs7 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(bt2.class, "processSearchResultJob", "getProcessSearchResultJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        U0 = new k77[]{hc9Var};
    }

    public bt2() {
        nqc nqcVar = nqc.a;
        i2c i2cVar = (i2c) nqcVar.getAccessor().c(i2c.class);
        oo3 oo3Var = (oo3) nqcVar.getAccessor().c(oo3.class);
        vs7 vs7Var = (vs7) nqcVar.getAccessor().c(vs7.class);
        tp2 tp2Var = tp2.a;
        bw2 bw2Var = (bw2) tp2Var.getAccessor().c(bw2.class);
        src srcVar = (src) tp2Var.getAccessor().c(src.class);
        pae paeVarS = nqcVar.s();
        t97 t97Var = mqc.r;
        t97 t97Var2 = mqc.w;
        t97 t97Var3 = mqc.b;
        t97 t97Var4 = mqc.e;
        t97 t97Var5 = mqc.c;
        r7e r7eVarD = nqcVar.getAccessor().d(f03.class);
        r7e r7eVarD2 = nqcVar.getAccessor().d(xzc.class);
        t97 t97Var6 = mqc.v;
        r7e r7eVarD3 = tp2Var.getAccessor().d(ch3.class);
        r7e r7eVarD4 = tp2Var.getAccessor().d(xg0.class);
        r7e r7eVarD5 = tp2Var.getAccessor().d(rj3.class);
        r7e r7eVarD6 = tp2Var.getAccessor().d(pv3.class);
        this.b = i2cVar;
        this.c = oo3Var;
        this.o = vs7Var;
        this.X = bw2Var;
        this.Y = srcVar;
        this.Z = paeVarS;
        this.w0 = t97Var2;
        this.x0 = r7eVarD;
        this.y0 = r7eVarD2;
        this.z0 = t97Var3;
        this.A0 = t97Var4;
        this.B0 = t97Var5;
        this.C0 = t97Var;
        this.D0 = t97Var6;
        this.E0 = r7eVarD3;
        this.F0 = r7eVarD4;
        this.G0 = r7eVarD5;
        this.H0 = r7eVarD6;
        grd grdVarA = hrd.a(js2.f);
        this.I0 = grdVarA;
        this.J0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.K0 = grdVarA2;
        this.L0 = new l05(0);
        this.M0 = new l05(0);
        this.N0 = bt2.class.getName();
        this.O0 = new qj(this);
        this.P0 = ((n3a) paeVarS).b().limitedParallelism(1, "ChatsListSearchViewModelDispatcher");
        this.T0 = hwf.t();
        vs7Var.h = this;
        t(true);
        ez3.N(new ck5(ez3.x(new nl5(grdVarA2, 0), 300L), new hp0(2, this, bt2.class, "loadByQuery", "loadByQuery(Ljava/lang/String;)V", 4, 10), 5), this.a);
    }

    public static final void q(bt2 bt2Var, long j, long j2) {
        bv2 bv2VarS = bt2Var.s();
        long jE = zp4.e(j2) + ((lqc) ((f03) bt2Var.x0.getValue())).m();
        t52 t52VarL = ((aw2) bv2VarS).l();
        i22 i22VarB = t52VarL.B(j);
        if (i22VarB != null) {
            t52VarL.l(jE, i22VarB);
            ((gy9) ((pk) t52VarL.p.get())).r(i22VarB.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v7, types: [hw4] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.ArrayList] */
    public static final List r(bt2 bt2Var) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        vqc vqcVar = (vqc) ((xzc) bt2Var.y0.getValue());
        vqcVar.getClass();
        JSONObject jSONObject = null;
        String string = vqcVar.g.getString(PmsKey.f102searchwebappsshowcase.name(), null);
        if (string != null) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
        ?? arrayList = hw4.a;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("items")) != null) {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                long j = jSONObject2.getLong("id");
                String strOptString = jSONObject2.optString("icon");
                String string2 = jSONObject2.getString("title");
                arrayList.add(new t1c(j, string2, strOptString, h0e.y0(2, string2), false, false, true, 176));
            }
        }
        return arrayList;
    }

    @Override // defpackage.ms7
    public final void g(String str, List list) {
        if (!hhd.f(((js2) this.I0.getValue()).b, str)) {
            udd.H(this.N0, "chats search: query changed, skip content", null);
            return;
        }
        qod qodVarD = xs7.D(this.a, ((n3a) this.Z).a().plus(this.O0), ru3.b, new ws2(this, str, list, null));
        this.T0.o1(this, U0[0], qodVarD);
    }

    @Override // defpackage.taf
    public final void p() {
        qod qodVar = this.Q0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        vs7 vs7Var = this.o;
        vs7Var.d();
        qod qodVar2 = this.R0;
        if (qodVar2 != null) {
            qodVar2.cancel((CancellationException) null);
        }
        vs7Var.h = null;
    }

    public final bv2 s() {
        return (bv2) this.z0.getValue();
    }

    public final void t(boolean z) {
        qod qodVar = this.Q0;
        if (qodVar == null || !qodVar.isActive()) {
            this.o.d();
            this.K0.setValue(null);
            qod qodVar2 = this.R0;
            if (qodVar2 != null) {
                qodVar2.cancel((CancellationException) null);
            }
            g37 g37Var = (g37) this.T0.T0(this, U0[0]);
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            this.Q0 = xs7.E(this.a, this.P0.plus(this.O0), null, new ms2(this, z, null), 2);
        }
    }

    public final void u(long j) {
        a34 a34Var;
        i22 i22VarQ = ((aw2) s()).q(j);
        if (i22VarQ != null) {
            a34Var = zu2.c.a2(i22VarQ.a);
        } else {
            zu2.c.getClass();
            a34Var = new a34(":profile?id=" + j + "&type=contact");
        }
        taf.o(this.L0, a34Var);
    }
}
