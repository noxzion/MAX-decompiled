package defpackage;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class wu0 implements lfd {
    public final /* synthetic */ mfd a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ mfd c;

    public wu0(mfd mfdVar, pzb pzbVar) {
        this.c = mfdVar;
        this.b = pzbVar;
        this.a = mfdVar;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        this.c.c.removeCallbacks(this.b);
        this.a.g();
    }
}
