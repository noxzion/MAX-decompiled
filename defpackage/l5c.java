package defpackage;

import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.record.internal.RecordManagerImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class l5c implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecordManagerImpl b;
    public final /* synthetic */ u16 c;

    public /* synthetic */ l5c(RecordManagerImpl recordManagerImpl, u16 u16Var, int i) {
        this.a = i;
        this.b = recordManagerImpl;
        this.c = u16Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                RecordManagerImpl.stopRecord$lambda$3(this.b, this.c, jSONObject);
                break;
            default:
                RecordManagerImpl.startRecord$lambda$1(this.b, this.c, jSONObject);
                break;
        }
    }
}
