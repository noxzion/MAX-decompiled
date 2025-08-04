package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class wf1 implements ij1 {
    public final v4b a;
    public final ob1 b;

    public wf1(v4b v4bVar, ob1 ob1Var) {
        this.a = v4bVar;
        this.b = ob1Var;
        ob1Var.g.a.add(this);
    }

    @Override // defpackage.ij1
    public final void a(otf otfVar) {
        ob1 ob1Var = this.b;
        v2d v2dVar = (v2d) otfVar.b;
        bgd bgdVar = (bgd) otfVar.a;
        if (bgdVar == null) {
            ob1Var.i.onRecordStopped(new uf1(null, v2dVar));
        } else {
            ob1Var.i.onRecordStarted(new tf1(v2dVar, urd.M(bgdVar)));
        }
    }

    public final void b(JSONObject jSONObject) {
        s5c s5cVar;
        v4b v4bVar = this.a;
        v4bVar.getClass();
        try {
            bgd bgdVarI = v4b.i(jSONObject.getJSONObject("recordInfo"));
            ((jk9) v4bVar.c).getClass();
            s5cVar = new s5c(bgdVarI, jk9.q(jSONObject), false, 3);
        } catch (JSONException e) {
            ((xwb) v4bVar.b).logException("RecordInfoParser", "Can't parse record start info", e);
            s5cVar = null;
        }
        if (s5cVar == null) {
            return;
        }
        this.b.i.onRecordStarted(new tf1((w2d) s5cVar.c, urd.M((bgd) s5cVar.b)));
    }

    public final void c(JSONObject jSONObject) {
        v4b v4bVar = this.a;
        v4bVar.getClass();
        f2b f2bVar = null;
        try {
            String strX = r1g.x(jSONObject, "participant");
            ge1 ge1VarA = strX != null ? ge1.a(strX) : null;
            if (jSONObject.has("recordMovieId")) {
                jSONObject.optLong("recordMovieId");
            }
            ((jk9) v4bVar.c).getClass();
            f2bVar = new f2b(jk9.q(jSONObject), ge1VarA, false, 6);
        } catch (JSONException e) {
            ((xwb) v4bVar.b).logException("RecordInfoParser", "Can't parse record stop info", e);
        }
        if (f2bVar == null) {
            return;
        }
        this.b.i.onRecordStopped(new uf1((ge1) f2bVar.c, (w2d) f2bVar.b));
    }
}
