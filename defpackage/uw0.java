package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final /* synthetic */ class uw0 implements lfd {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ uw0(gx0 gx0Var, ge1 ge1Var, lfd lfdVar) {
        this.a = 0;
        this.b = gx0Var;
        this.c = ge1Var;
        this.o = null;
        this.X = lfdVar;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        lfd lfdVar;
        switch (this.a) {
            case 0:
                ge1 ge1Var = (ge1) this.c;
                gx0 gx0Var = (gx0) this.b;
                xwb xwbVar = gx0Var.Z0;
                xwbVar.log("OKRTCCall", "handle response from signaling on add-participant command");
                try {
                    int i = gxf.b[hr1.t(gx0Var.y(ge1Var, jSONObject.optJSONObject("participant")))];
                    if (i == 1) {
                        lfd lfdVar2 = (lfd) this.o;
                        if (lfdVar2 != null) {
                            lfdVar2.k(jSONObject);
                        }
                    } else if (i == 2 && (lfdVar = (lfd) this.X) != null) {
                        lfdVar.k(new JSONObject().put("error", "state.accepted"));
                    }
                    break;
                } catch (JSONException e) {
                    xwbVar.reportException("OKRTCCall", "add.participant.success", e);
                    return;
                }
                break;
            default:
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MultiFileUploader.CHUNK_FILE_NAME_PREFIX);
                agd agdVarS = jSONObjectOptJSONObject != null ? ((mn) ((afc) this.b).a).S(jSONObjectOptJSONObject, (w2d) ((lhd) this.c).b) : null;
                if (agdVarS != null) {
                    ((u16) this.X).invoke(agdVarS);
                    break;
                } else {
                    ((u16) this.o).invoke(new RuntimeException("Can't parse chunk " + jSONObject));
                    break;
                }
        }
    }

    public /* synthetic */ uw0(afc afcVar, lhd lhdVar, h87 h87Var, av3 av3Var) {
        this.a = 1;
        this.b = afcVar;
        this.c = lhdVar;
        this.o = h87Var;
        this.X = av3Var;
    }
}
