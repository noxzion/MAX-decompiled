package defpackage;

import android.os.Handler;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnection;

/* loaded from: classes2.dex */
public final /* synthetic */ class gh4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ih4 b;

    public /* synthetic */ gh4(ih4 ih4Var, int i) {
        this.a = i;
        this.b = ih4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ih4 ih4Var = this.b;
                for (zla zlaVar : ih4Var.O0.values()) {
                    ih4Var.Z(zlaVar, zlaVar.C());
                }
                break;
            default:
                ih4 ih4Var2 = this.b;
                if (ih4Var2.I()) {
                    for (Map.Entry entry : ih4Var2.O0.entrySet()) {
                        ge1 ge1Var = (ge1) entry.getKey();
                        if (((zla) entry.getValue()).C() != PeerConnection.IceConnectionState.CONNECTED) {
                            ke1 ke1VarZ = ih4Var2.z(ge1Var);
                            ih4Var2.b = true;
                            d59.d(ih4Var2.X, "DIRECT_CONNECTION_TIMEOUT", ke1VarZ != null ? ke1VarZ.k : null);
                            rl1 rl1Var = ih4Var2.C0;
                            if (rl1Var != null) {
                                gx0 gx0Var = (gx0) rl1Var;
                                if (ih4Var2.H(ane.b)) {
                                    gx0Var.Z0.log("OKRTCCall", "onTopologyUpgradeProposed");
                                    mfd mfdVar = gx0Var.Z;
                                    x66 x66VarD = x87.d(null, "switch-topology");
                                    JSONObject jSONObject = x66VarD.a;
                                    try {
                                        jSONObject.put("topology", "SERVER");
                                        jSONObject.put("force", false);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                    }
                                    mfdVar.i(x66VarD);
                                    Handler handler = gx0Var.w0;
                                    lde ldeVar = gx0Var.N0;
                                    handler.removeCallbacks(ldeVar);
                                    gx0Var.y0.b.getClass();
                                    handler.postDelayed(ldeVar, 30000);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }
}
