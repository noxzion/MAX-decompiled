package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class kz0 implements hj1 {
    public final otf a;
    public final ob1 b;

    public kz0(otf otfVar, ob1 ob1Var) {
        this.a = otfVar;
        this.b = ob1Var;
        ob1Var.h.a.add(this);
    }

    @Override // defpackage.hj1
    public final void a(afc afcVar) {
        ob1 ob1Var = this.b;
        v2d v2dVar = (v2d) afcVar.b;
        fz0 fz0Var = (fz0) afcVar.a;
        if (fz0Var == null) {
            ob1Var.m.onAsrRecordStopped(new hz0(v2dVar));
        } else {
            ob1Var.m.onAsrRecordStarted(new gz0(v2dVar, fz0Var));
        }
    }

    public final void b(JSONObject jSONObject) {
        otf otfVar = this.a;
        otfVar.getClass();
        ts tsVar = null;
        try {
            fz0 fz0VarM = otf.M(jSONObject.getJSONObject("asrInfo"));
            if (fz0VarM != null) {
                ((jk9) otfVar.b).getClass();
                tsVar = new ts(jk9.q(jSONObject), fz0VarM);
            }
        } catch (JSONException e) {
            ((xwb) otfVar.a).logException("AsrParser", "Can't parse record start info", e);
        }
        if (tsVar == null) {
            return;
        }
        this.b.m.onAsrRecordStarted(new gz0(tsVar.a, tsVar.b));
    }

    public final void c(JSONObject jSONObject) {
        us usVar;
        otf otfVar = this.a;
        otfVar.getClass();
        try {
            ((jk9) otfVar.b).getClass();
            usVar = new us(jk9.q(jSONObject));
        } catch (JSONException e) {
            ((xwb) otfVar.a).logException("AsrParser", "Can't parse record stop info", e);
            usVar = null;
        }
        if (usVar == null) {
            return;
        }
        this.b.m.onAsrRecordStopped(new hz0(usVar.a));
    }
}
